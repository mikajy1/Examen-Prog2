package gestion;
 import java.time.LocalDate;

 public class Admin extends Moderateurs{
       public Admin(localDate date,String username,String email,int userId){
          super(localDate,username,userId,email);
     }

     public boolean DeleteUser(String UserName,String email, localDate date){}
}