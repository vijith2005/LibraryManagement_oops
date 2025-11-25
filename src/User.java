public class User {
    private String username ;
    private String usermail;
   private  int  userId  ;

    public User(String username, String usermail,int userId) {
        this.userId = userId;
        this.username = username;
        this.usermail = usermail;
    }

    public User() {
        this.username = "vijith";
        this.usermail = "vijithselavarj@gmail.com";
        this.userId = 0;
    }
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public String getUsermail() {
        return usermail;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setUsermail(String usermail) {
        this.usermail = usermail;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", usermail='" + usermail + '\'' +
                '}';
    }
}
