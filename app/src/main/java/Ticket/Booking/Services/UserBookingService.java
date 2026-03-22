package Ticket.Booking.Services;

import Ticket.Booking.Entities.User;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class UserBookingService {
    private User user;

    private List<User> userList;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static final String USERS_PATH = "C:\\Users\\Acer\\Desktop\\IRCTC\\app\\src\\main\\java\\Ticket\\Booking\\LocalDB\\User.json";

    public UserBookingService(User user1) throws IOException {
        this.user=user1;
        File user = new File(USERS_PATH);
        userList = objectMapper.readValue(user, new TypeReference<List<User>>(){});
    }
    public boolean loginUser(){
        Optional<User>foundUser = userList.stream().filter(user1 -> {
            return user1.getname().equal(user.getname()) && UserServiceUtil.checkPassword(User.getPassword(), user1.getHashedPassword());
        }).findFirst();
        return foundUser.isPresent();

        public Boolean signUp(User user1){
            try{
                userList.add(user1);
                saveUserListToFile();
                return Boolean.TRUE;
            }catch (IOException ex){
                return Boolean.FALSE;
            }
        }
    }
}
