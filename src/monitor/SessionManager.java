package monitor;

import models.User;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SessionManager {
    private static final Map<Integer, SessionInfo> activeSessions = new ConcurrentHashMap<>();
    
    public static class SessionInfo {
        private User user;
        private long loginTime;
        private long lastActivity;
        
        public SessionInfo(User user) {
            this.user = user;
            this.loginTime = System.currentTimeMillis();
            this.lastActivity = System.currentTimeMillis();
        }
        
        public User getUser() {
            return user;
        }
        
        public long getLoginTime() {
            return loginTime;
        }
        
        public long getLastActivity() {
            return lastActivity;
        }
        
        public void updateActivity() {
            this.lastActivity = System.currentTimeMillis();
        }
        
        public String getStatus() {
            long timeSinceActivity = System.currentTimeMillis() - lastActivity;
            if (timeSinceActivity < 5 * 60 * 1000) { // Less than 5 minutes
                return "active";
            } else if (timeSinceActivity < 30 * 60 * 1000) { // Less than 30 minutes
                return "idle";
            } else {
                return "offline";
            }
        }
        
        public String getLastActivityText() {
            long timeSinceActivity = System.currentTimeMillis() - lastActivity;
            long seconds = timeSinceActivity / 1000;
            
            if (seconds < 60) {
                return "Just now";
            } else if (seconds < 3600) {
                long minutes = seconds / 60;
                return minutes + " min ago";
            } else {
                long hours = seconds / 3600;
                return hours + " hour" + (hours > 1 ? "s" : "") + " ago";
            }
        }
    }
    
    public static void addSession(User user) {
        activeSessions.put(user.getId(), new SessionInfo(user));
        System.out.println("✅ Session started for user: " + user.getUsername());
    }
    
    public static void removeSession(int userId) {
        SessionInfo session = activeSessions.remove(userId);
        if (session != null) {
            System.out.println("❌ Session ended for user: " + session.getUser().getUsername());
        }
    }
    
    public static void updateActivity(int userId) {
        SessionInfo session = activeSessions.get(userId);
        if (session != null) {
            session.updateActivity();
        }
    }
    
    public static List<SessionInfo> getActiveSessions() {
        return new ArrayList<>(activeSessions.values());
    }
    
    public static int getActiveUserCount() {
        return activeSessions.size();
    }
    
    public static boolean isUserLoggedIn(int userId) {
        return activeSessions.containsKey(userId);
    }
}
