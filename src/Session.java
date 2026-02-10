import java.sql.Date;

public class Session {
    private User user;
    private Date loginTime;
    private long expirationTimeInMillis;
    private String token;

    public Session(User user, long expirationTimeInMillis, String token) {
        this.user = user;
        this.token = token;
        this.expirationTimeInMillis = expirationTimeInMillis;
        this.loginTime = new Date(System.currentTimeMillis());
    }

    public User getUser() {
        return user;
    }

    public long getExpirationTimeInMillis() {
        return expirationTimeInMillis;
    }

    public Date getLoginTime() {
        return loginTime;
    }

    public String getToken() {
        return token;
    }
}
