package general;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class SessionIntegrityValidator {

    public static void main(String[] args) {
        var inputLogs = Arrays.asList(
                "John D LOGIN",
                "Jane S LOGIN",
                "John D LOGOUT",
                "External Admin LOGOUT",  // Invalid: logout without login
                "Jane S LOGIN",           // Invalid: already logged in
                "Admin User A LOGIN",
                "admin User A LOGIN"      // Different user (lowercase 'a')
        );
        SessionIntegrityValidator validator = new SessionIntegrityValidator();
        var invalidUsers = validator.findTheInvalidUsers(inputLogs);
        System.out.println("Invalid users found: " + invalidUsers);
    }

    private Set<String> findTheInvalidUsers(List<String> userLogs) {
        String LOGIN = "LOGIN";
        String LOGOUT = "LOGOUT";

        // Track who is currently logged in
        Set<String> currentlyLoggedIn = new HashSet<>();

        // Track invalid users
        Set<String> invalidUsers = new HashSet<>();

        for (var log : userLogs) {
            // Extract user name by removing LOGIN/LOGOUT from the log
            String userName = extractUserName(log, LOGIN, LOGOUT);

            if (log.endsWith(LOGIN)) {
                // User is trying to LOGIN
                if (currentlyLoggedIn.contains(userName)) {
                    // Already logged in - this is INVALID (double login)
                    invalidUsers.add(userName);
                } else {
                    // Normal login
                    currentlyLoggedIn.add(userName);
                }
            } else if (log.endsWith(LOGOUT)) {
                // User is trying to LOGOUT
                if (!currentlyLoggedIn.contains(userName)) {
                    // Not logged in but trying to logout - this is INVALID
                    invalidUsers.add(userName);
                } else {
                    // Normal logout
                    currentlyLoggedIn.remove(userName);
                }
            }
        }

        // Rule 3: Users who are still logged in at the end (never logged out) are invalid
        invalidUsers.addAll(currentlyLoggedIn);

        // Return sorted invalid users
        return invalidUsers.stream()
                .sorted()
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    // Helper method to extract user name from log entry
    private String extractUserName(String log, String login, String logout) {
        return log.replace(" " + login, "")
                  .replace(" " + logout, "")
                  .trim();
    }
}
