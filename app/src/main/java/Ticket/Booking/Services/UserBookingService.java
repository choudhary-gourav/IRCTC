package Ticket.Booking.Services;

import Ticket.Booking.Entities.User;
import Ticket.Booking.Util.UserServiceUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class UserBookingService {
    private User user;

    private List<User> userList;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static final String USERS_PATH = "C:\\Users\\Acer\\Desktop\\IRCTC\\app\\src\\main\\java\\Ticket\\Booking\\LocalDB\\User.json";

    public UserBookingService(User user1) throws IOException {
        this.user = user1;
        File user = new File(USERS_PATH);
        userList = objectMapper.readValue(user, new TypeReference<List<User>>() {
        });
    }

    public boolean loginUser() {
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(User.getPassword(), user1.getHashPassword());
        }).findFirst();
        return foundUser.isPresent();
    }

    public Boolean signUp(User user1) {
        try {
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        } catch (IOException ex) {
            return Boolean.FALSE;

        }
    }

    private void saveUserListToFile() throws IOException {
        File usersFile = new File(USERS_PATH);
        objectMapper.writeValue(usersFile, userList);
    }

    public void fetchBooking() {
        Optional<User>userFetched = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(User.getPassword(),user1.getHashPassword())
        }).findFirst();
        if(userFetched.isPresent()){
            userFetched.get().printTickets();
        }
    }

    public Boolean cancelTicket(String ticketId) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the ticketId to cancel");
        ticketId = s.next();

        if(ticketId == null || ticketId.isEmpty()){
            System.out.println("Ticket ID cannot be null of empty");
            return Boolean.FALSE;

        }
        String finalticketId = ticketId;
        boolean removed= user.getTicketBooked().removeIf(ticket->ticket.getTicketId().equals(finalticketId));
        if(removed){
            System.out.println("Your ticket with "+ticketId+" is cancelled");
            return true;
        }
        else {
            System.out.println("Your ticket with "+ ticketId +" is not cancelled");
            return false;
        }

    }
}
