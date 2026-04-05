package pdp.uz;

import pdp.uz.custom.InvalidEmailException;
import pdp.uz.entity.User;
import pdp.uz.service.UserService;

public class Main {
    public static void main(String[] args) {
   UserService userService =  new UserService();

   try {
       userService.addUser("admin","admin");//xato email
   }catch(InvalidEmailException e){
       System.out.println("Xato"+e.getMessage());
   }
   try{
      userService.addUser("admin2","admin2@gmail.com"); //to'g'ri
      User user = userService.findUser("test@gmail.com");
       System.out.println(user);
   }catch (InvalidEmailException | InvalidEmailException.UserNotFoundException exception){
       System.out.println("Xato"+exception.getMessage());
   }

    }
}