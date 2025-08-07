package gestion;
import java.time.LocalDate;
import java.utils;


public class NormalUser {
    private  String UserName;
    public int UserId;
    private String email;
    private final class LocalDate date;


    public NormalUser(String UserName, int UserId, String email, LocalDate date){
        this.UserName = username;
        this.UserId = userId;
        this.email = email;
        this.date = date;
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return username;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getEmail() {
        return email;
    }

    public String CreerPublication(){
            return "new publication"+userId+ username + email + date;
    }

    public String Commentaire(){
            return "commentaire"+UserId+UserName+email+date;

    }

}