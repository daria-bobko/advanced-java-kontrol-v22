package domain;

public class Email {

    private final String email;

    public Email(String email) {
        if (!email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("invalid email");
        }
        this.email = email;
    }

    public String value() {
        return email;
    }
}