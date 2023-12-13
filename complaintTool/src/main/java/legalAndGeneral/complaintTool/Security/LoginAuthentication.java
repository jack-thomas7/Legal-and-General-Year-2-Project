package legalAndGeneral.complaintTool.Security;

import com.structurizr.annotation.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;

@Component
public class LoginAuthentication {

        private final String username;
        private int attempts;
        private long lastAttemptTime;
        private boolean locked;

        public LoginAuthentication(String username) {
            this.username = username;
            this.attempts = 0;
            this.lastAttemptTime = System.currentTimeMillis();
            this.locked = false;
        }

        public int getAttempts() {
            return attempts;
        }

        public void incrementAttempts() {
            attempts++;
            lastAttemptTime = System.currentTimeMillis();
        }

        public static void resetAttempts() {
            attempts = 0;
            lastAttemptTime = System.currentTimeMillis();
        }

        public long getLastAttemptTime() {
            return lastAttemptTime;
        }

        public boolean isLocked() {
            return locked;
        }

        public void setLocked(boolean locked) {
            this.locked = locked;
        }


}
