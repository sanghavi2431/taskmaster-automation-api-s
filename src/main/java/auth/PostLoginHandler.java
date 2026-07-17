package auth;

public interface PostLoginHandler {
    void handle(String token);
}