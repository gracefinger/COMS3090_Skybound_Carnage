package onetomany.Chat;

import onetomany.Accounts.AccountRepository;
import onetomany.Chat.Message;
import onetomany.Chat.MessageRepository;
import onetomany.Chat.Lobby;
import onetomany.Chat.LobbyRepository;
import onetomany.Players.Player;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;


@ServerEndpoint("/chat/{id}")
@Component
public class ChatSocket {

    private static AccountRepository AccRepo;
    private static MessageRepository msgRepo;
    private static LobbyRepository lobbyRepository;
    private static Map<Session, String> sessionUsernameMap = new ConcurrentHashMap<>();
    private static Map<String, Session> usernameSessionMap = new ConcurrentHashMap<>();
    private static Map<String, Set<Session>> lobbySessionMap = new ConcurrentHashMap<>();
    private static Map<Session, String> sessionLobbyCodeMap = new ConcurrentHashMap<>();
    private static Random random = new Random();
    private final Logger logger = Logger.getLogger(ChatSocket.class.getName());

    @Autowired
    public void setAccountRepository(AccountRepository repo) {
        AccRepo = repo;
    }

    @Autowired
    public void setMessageRepository(MessageRepository repo) {
        msgRepo = repo;
    }

    @Autowired
    public void setLobbyRepository (LobbyRepository repo){
        lobbyRepository =repo;
    }

    @GetMapping("/getLobby")
    public String getLobbyCode(@PathParam("lobbyCode") String lobbyCode) {
        // Retrieve the Lobby object from the repository
        Lobby lobby = lobbyRepository.findByLobbyCode(lobbyCode);
        if (lobby == null) {
            return "Lobby not found";
        }
        // Return the lobby code from the Lobby object
        return lobby.getLobbyCode();
    }


    @OnOpen
    public void onOpen(Session session, @PathParam("id") int id) throws IOException {
        String username = AccRepo.findById(id).getUsername();
        logger.log(Level.INFO, "[onOpen] {0}", username);

        if (usernameSessionMap.containsKey(username)) {
            session.getBasicRemote().sendText("Username already exists");
            session.close();
        } else {
            sessionUsernameMap.put(session, username);
            usernameSessionMap.put(username, session);

            // Generate a new lobby code
            String lobbyCode = generateLobbyCode();
            // Create a new lobby and save it to the database
            Lobby lobby = new Lobby();
            lobby.setLobbyCode(lobbyCode);
            lobbyRepository.save(lobby);
            // Add the session to the lobby
            lobbySessionMap.computeIfAbsent(lobbyCode, k -> ConcurrentHashMap.newKeySet()).add(session);
            sessionLobbyCodeMap.put(session, lobbyCode);

            // Send the lobby code back to the client and redirect them to the lobby's WebSocket URL
           // String lobbyUrl = "ws://localhost:8080/chat/" + id + "/" + lobbyCode;
            session.getBasicRemote().sendText("Created Lobby Code: " + lobbyCode); //+ ". Join URL: " + lobbyUrl);

            logger.log(Level.INFO, "Lobby Code: {0} created for user: {1}", new Object[]{lobbyCode, username});

            // Send the chat history to the user and broadcast their join message
            sendMessageToPArticularUser(username, getChatHistory());
            broadcast("User: " + username + " has Joined the Chat", lobbyCode);
        }
    }



    @OnMessage
    public void onMessage(Session session, String message, @PathParam("lobbyCode") String lobbyCode) throws IOException {
        String username = sessionUsernameMap.get(session);
        logger.log(Level.INFO, "[onMessage] {0}: {1}", new Object[]{username, message});

        if (message.startsWith("@")) {
            // Handle direct messages
            String[] split_msg = message.split("\\s+");
            StringBuilder actualMessageBuilder = new StringBuilder();
            for (int i = 1; i < split_msg.length; i++) {
                actualMessageBuilder.append(split_msg[i]).append(" ");
            }
            String destUserName = split_msg[0].substring(1);
            String actualMessage = actualMessageBuilder.toString();
            sendMessageToPArticularUser(destUserName, "[DM from " + username + "]: " + actualMessage);
            sendMessageToPArticularUser(username, "[DM from " + username + "]: " + actualMessage);
        } else {
            // Broadcast the message to all users in the lobby
            broadcast(username + ": " + message, lobbyCode);
        }
        msgRepo.save(new Message(username, message));
    }


    @OnClose
    public void onClose(Session session) throws IOException {
        String username = sessionUsernameMap.get(session);
        logger.log(Level.INFO, "[onClose] {0}", username);

        sessionUsernameMap.remove(session);
        usernameSessionMap.remove(username);
        String lobbyCode = sessionLobbyCodeMap.get(session);
        if (lobbyCode != null) {
            Set<Session> sessions = lobbySessionMap.get(lobbyCode);
            if (sessions != null) {
                sessions.remove(session);
                if (sessions.isEmpty()) {
                    lobbySessionMap.remove(lobbyCode);
                }
            }
        }
        // Broadcast the disconnection message to all users in the lobby
         lobbyCode = sessionLobbyCodeMap.get(session);
        if (lobbyCode != null) {
            broadcast(username + " disconnected", lobbyCode);
        }
    }


    @OnError
    public void onError(Session session, Throwable throwable) {
        String username = sessionUsernameMap.get(session);
        logger.log(Level.INFO, "[onError] {0}: {1}", new Object[]{username, throwable.getMessage()});
    }

    private void sendMessageToPArticularUser(String username, String message) {
        try {
            usernameSessionMap.get(username).getBasicRemote().sendText(message);
        } catch (IOException e) {
            logger.log(Level.INFO, "[DM Exception] {0}", e.getMessage());
        }
    }

    private void broadcast(String message, String lobbyCode) {
        Set<Session> sessions = lobbySessionMap.get(lobbyCode);
        if (sessions != null) {
            sessions.forEach(session -> {
                try {
                    session.getBasicRemote().sendText(message);
                } catch (IOException e) {
                    logger.log(Level.INFO, "[Broadcast Exception] {0}", e.getMessage());
                }
            });
        }
    }


    private String getChatHistory() {
        List<Message> messages = msgRepo.findAll();
        StringBuilder sb = new StringBuilder();
        if (messages != null && !messages.isEmpty()) {
            for (Message message : messages) {
                sb.append(message.getUsername()).append(": ").append(message.getContent()).append("\\n");
            }
        }
        return sb.toString();
    }
    public String generateLobbyCode() {
        return String.format("%03d", random.nextInt(1000));
    }
}
