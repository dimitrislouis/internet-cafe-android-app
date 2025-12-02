package gr.softeng.team14.domain;

public class User {



    public User(String username, String password, String email, String full_name){
        this.username = username;
        this.email = email;
        this.full_name = full_name;
        this.password = password;
    }

    private String username;
    private String password;



    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        User user = (User) object;
        return java.util.Objects.equals(username, user.username) && java.util.Objects.equals(password, user.password) && java.util.Objects.equals(email, user.email) && java.util.Objects.equals(full_name, user.full_name);
    }


    private String email;
    private String full_name;

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFull_name() {
        return this.full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
