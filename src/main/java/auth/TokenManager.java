package auth;

import enums.UserRole;
import java.util.HashMap;
import java.util.Map;

public class TokenManager {

    private static Map<UserRole, String> cache = new HashMap<>();

    public static String getToken(UserRole role) {

        if (cache.containsKey(role)) {
            return cache.get(role);
        }

        AuthStrategy strategy = getStrategy(role);
        String token = strategy.login(getMobile(role));

        getPostHandler(role).handle(token);

        cache.put(role, token);
        return token;
    }

    private static AuthStrategy getStrategy(UserRole role) {
        switch (role) {
            case ADMIN:
            case HOST:
                return new ClientAuthStrategy();

            case SUPERVISOR:
            case JANITOR:
                return new UserAuthStrategy();

            default:
                throw new RuntimeException("Invalid role");
        }
    }

    private static PostLoginHandler getPostHandler(UserRole role) {
        if (role == UserRole.HOST) {
            return new HostPostLoginHandler();
        }
        return new DefaultPostLoginHandler();
    }

    private static String getMobile(UserRole role) {
        switch (role) {
            case ADMIN: return "1111110220";
            case HOST: return "2222220440";
            case SUPERVISOR: return "1111110221";
            case JANITOR: return "1111110222";
            default: throw new RuntimeException("No mobile mapping");
        }
    }
}