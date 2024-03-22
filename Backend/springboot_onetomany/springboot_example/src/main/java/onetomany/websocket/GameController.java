package onetomany.websocket;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Map;

import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@ServerEndpoint("/chat/{username}")
@Component
public class GameController {

    // Logger for this class
    private static final Logger logger = LoggerFactory.getLogger(GameController.class);
    // Map to store WebSocket sessions
    private static Map<String, Session> sessions = new Hashtable<>();

    // Count of players
    private int playerCount = 0;
    // Count of ready players
    private int readyCount = 0;

    // Method to handle new WebSocket connections
    @OnOpen
    public void onOpen(Session session, @PathParam("username") String username) {
        // Add new session to the map
        sessions.put(username, session);
        logger.info("Session opened, ID: " + session.getId());
    }

    // Method to handle closing WebSocket connections
    @OnClose
    public void onClose(Session session, @PathParam("username") String username) {
        // Remove session from the map
        sessions.remove(username);
        logger.info("Session closed, ID: " + session.getId());
    }

    // Method to handle errors during WebSocket communication
    @OnError
    public void onError(Session session, Throwable throwable) {
        logger.error("Error, ID: " + session.getId(), throwable);
    }

    // Method to handle incoming WebSocket messages
    @OnMessage
    public void onMessage(String message, @PathParam("username") String username) {
        // Increment player count
        playerCount++;
        // Parse readiness status from message
        boolean ready = Boolean.parseBoolean(message);
        if (ready) {
            // Increment ready count if player is ready
            readyCount++;
        }
        // Broadcast readiness status to all connected clients
        broadcast(readyCount == playerCount);
    }

    // Method to broadcast a message to all connected clients
    private void broadcast(boolean ready) {
        // Iterate over all sessions
        sessions.values().forEach(session -> {
            try {
                // Send readiness status to each client
                session.getBasicRemote().sendText(String.valueOf(ready));
            } catch (IOException e) {
                // Log any error that occurs during broadcast
                logger.error("Broadcast error", e);
            }
        });
    }
}

