package pdp.uz.service;

import pdp.uz.custom.InvalidEmailException;
import pdp.uz.entity.User;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private List<User> users = new ArrayList<>();
    //Email validation +Exception
    public void addUser(String name,String email) throws InvalidEmailException {
        if(!email.contains("@")){
            throw new InvalidEmailException("Invalid Email");
        }
        users.add(new User(name,email));
    }
    public  User findUser(String email) throws InvalidEmailException.UserNotFoundException {
        return users.stream().filter(user -> user.getEmail().equals(email)).findFirst().orElseThrow(()->new InvalidEmailException.UserNotFoundException("User not found"));
    }
}
