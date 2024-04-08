package onetomany.Chat;

import java.io.IOException;
import java.util.Hashtable;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.websocket.OnClose;
import javax.websocket.OnError;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;

import onetomany.Players.Player;
import onetomany.Players.PlayerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import onetomany.Accounts.*;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@ServerEndpoint("/chat/{id}/{lobbyCode}")
@Component
public class PrivateLobby {
    // Repositories for account and message data
    private static AccountRepository AccRepo;
    private static MessageRepository msgRepo;
    private static LobbyRepository lobbyRepository;
//    private static PlayerRepository playerRepository;
    // Maps to store sessions and usernames
    private static Map<Session, String> sessionUsernameMap = new Hashtable<>();
    private static Map<String, Session> usernameSessionMap = new Hashtable<>();

    // Map to store lobbies and their associated sessions
    private static Map<String, Set<Session>> lobbySessionMap = new Hashtable<>();

    // Random number generator
    private static Random random = new Random();

    // Logger for logging events
    private final Logger logger = LoggerFactory.getLogger(PrivateLobby.class);

    // Autowired setters for repositories
    @Autowired
    public void setAccountRepository(AccountRepository repo) {
        AccRepo = repo;
    }

    @Autowired
    public void setMessageRepository(MessageRepository repo) {
        msgRepo = repo;
    }
    @Autowired
    public void setLobbyRepository(LobbyRepository repo) {
        lobbyRepository = repo;
    }

    @GetMapping("/getLobby")
    public String getLobbyCode(@PathParam("lobbyCode") String lobbyCode) {
        // Retrieve the Lobby object from the repository
        Lobby lobby = lobbyRepository.findByLobbyCode(lobbyCode);
        if (lobby == null) {
            return "Lobby not found";
        }
        // Return the lobby code from the Lobby object
        return "Lobby Code: " + lobby.getLobbyCode();
    }
//    @Autowired
//    public void setPlayerRepository (PlayerRepository repo){
//        playerRepository =repo;
//    }
//    // Method to add a player to a lobby
//    public void addPlayerToLobby(Player player, Lobby lobby) {
//        // Ensure the Lobby is persisted
//        if (lobby.getId() == null) {
//            lobbyRepository.save(lobby);
//        }
//
//        // Set the Lobby for the Player
//        player.setLobby(lobby);
//
//        // Save the Player
//        playerRepository.save(player);
//    }
    // Method called when a new WebSocket connection is opened
    @OnOpen
    public void onOpen(Session session, @PathParam("id") int id, @PathParam("lobbyCode") String lobbyCode) throws IOException {
        String username = AccRepo.findById(id).getUsername();
        logger.info("[onOpen] " + username);

        if (usernameSessionMap.containsKey(username)) {
            session.getBasicRemote().sendText("Username already exists");
            session.close();
        } else {
            sessionUsernameMap.put(session, username);
            usernameSessionMap.put(username, session);

            Lobby lobby = lobbyRepository.findByLobbyCode(lobbyCode);
            if (lobby != null) {
                // Add the session to the lobby
                lobbySessionMap.computeIfAbsent(lobbyCode, k -> ConcurrentHashMap.newKeySet()).add(session);
                session.getBasicRemote().sendText("Joined Lobby Code: " + lobbyCode);
            } else {
                session.getBasicRemote().sendText("Invalid lobby code");
                session.close();
                return;
            }

            sendMessageToPArticularUser(username, getChatHistory());
            broadcast("User: " + username + " has Joined the Chat", lobbyCode);
        }
    }

    // Method called when a message is received from a client
    @OnMessage
    public void onMessage(Session session, String message, @PathParam("lobbyCode") String lobbyCode) throws IOException {
        // Get the username associated with the session
        String username = sessionUsernameMap.get(session);
        logger.info("[onMessage] " + username + ": " + message);

        // Check if the message is a direct message
        if (message.startsWith("@")) {
            // Split the message into words
            String[] split_msg = message.split("\\s+");
            StringBuilder actualMessageBuilder = new StringBuilder();
            for (int i = 1; i < split_msg.length; i++) {
                actualMessageBuilder.append(split_msg[i]).append(" ");
            }

            // Get the destination username and the actual message
            String destUserName = split_msg[0].substring(1);
            String actualMessage = actualMessageBuilder.toString();

            // Send the direct message to the destination user and the sender
            sendMessageToPArticularUser(destUserName, "[DM from " + username + "]: " + actualMessage);
            sendMessageToPArticularUser(username, "[DM from " + username + "]: " + actualMessage);
        } else {
            // Broadcast the message to all users in the same lobby
            broadcast(username + ": " + message, lobbyCode);
        }
        // Save the message to the repository
        msgRepo.save(new Message(username, message));
//        // Broadcast the disconnection message to all users in the lobby
//        if (lobbyCode != null) {
//            broadcast(username + " disconnected", lobbyCode);
//        }
    }

    // Method called when a WebSocket connection is closed
    @OnClose
    public void onClose(Session session, @PathParam("lobbyCode") String lobbyCode) throws IOException {
        // Get the username associated with the session
        String username = sessionUsernameMap.get(session);
        if (username != null) {
            logger.info("[onClose] " + username);

            // Remove the session and username from the maps
            sessionUsernameMap.remove(session);
            usernameSessionMap.remove(username);

            // Check if the lobby code is valid before trying to remove the session
            if (lobbyCode != null && lobbyCode.length() == 3 && lobbyCode.matches("\\d{3}")) {
                Set<Session> sessions = lobbySessionMap.get(lobbyCode);
                if (sessions != null) {
                    sessions.remove(session);
                    if (sessions.isEmpty()) {
                        lobbySessionMap.remove(lobbyCode);
                    }
                }
            }
            broadcast(username + " disconnected", lobbyCode);
        } else {
            logger.error("[onClose] Session not found in sessionUsernameMap");
        }
    }

    // Method called when an error occurs
    @OnError
    public void onError(Session session, Throwable throwable) {
        // Get the username associated with the session
        String username = sessionUsernameMap.get(session);
        logger.info("[onError]" + username + ": " + throwable.getMessage());
    }

    // Method to send a message to a particular user
    private void sendMessageToPArticularUser(String username, String message) {
        try {
            usernameSessionMap.get(username).getBasicRemote().sendText(message);
        } catch (IOException e) {
            logger.info("[DM Exception] " + e.getMessage());
        }
    }

    // Method to broadcast a message to all users in a lobby
    private void broadcast(String message, String lobbyCode) {
        if (lobbySessionMap.containsKey(lobbyCode)) {
            lobbySessionMap.get(lobbyCode).forEach(session -> {
                try {
                    session.getBasicRemote().sendText(message);
                } catch (IOException e) {
                    logger.info("[Broadcast Exception] " + e.getMessage());
                }
            });
        }
    }

    // Method to get the chat history
    private String getChatHistory() {
        List<Message> messages = msgRepo.findAll();
        StringBuilder sb = new StringBuilder();
        if (messages != null && messages.size() != 0) {
            for (Message message : messages) {
                sb.append(message.getUsername() + ": " + message.getContent() + "\n");
            }
        }
        return sb.toString();
    }
    public String generateLobbyCode() {
        return String.format("%03d", random.nextInt(1000));
    }

}

