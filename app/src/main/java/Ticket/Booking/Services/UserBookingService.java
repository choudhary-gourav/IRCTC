package Ticket.Booking.Services;

import Ticket.Booking.Entities.Train;
import Ticket.Booking.Entities.User;
import Ticket.Booking.Util.UserServiceUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class UserBookingService {
    private User user;

    private List<User> userList;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static final String USERS_PATH = "C:\\Users\\Acer\\Desktop\\IRCTC\\app\\src\\main\\java\\Ticket\\Booking\\LocalDB\\User.json";

    public UserBookingService(User user) throws IOException{
        this.user=user;
        loaduserfromthelist();
    };

    public UserBookingService() throws IOException {
      loaduserfromthelist();
    }
    private void loaduserfromthelist() throws IOException{
        File file = new File(USERS_PATH);
        userList = objectMapper.readValue(file, new TypeReference<List<User>>() {});
    }

    public boolean loginUser() {
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashPassword());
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
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(),user1.getHashPassword());
        }).findFirst();
        userFetched.ifPresent(User::printTickets);
    }

    public Boolean cancelTicket(String ticketId) {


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
    public List<Train> getTrain(String source ,String destinatin){
        try{
            TrainService trainService = new TrainService();
            return trainService.seachTrains(source, destinatin);

        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
    public List<List<Integer>> fetchSeats(Train train){
        return train.getSeats();
    }
    public Boolean bookTrainSeat(Train train, int row, int seat) {
        try{
            TrainService trainService = new TrainService();
            List<List<Integer>> seats = train.getSeats();
            if (row >= 0 && row < seats.size() && seat >= 0 && seat < seats.get(row).size()) {
                if (seats.get(row).get(seat) == 0) {
                    seats.get(row).set(seat, 1);
                    train.setSeats(seats);
                    trainService.addTrain(train);
                    return true; // Booking successful
                } else {
                    return false; // Seat is already booked
                }
            } else {
                return false; // Invalid row or seat index
            }
        }catch (IOException ex){
            return Boolean.FALSE;
        }
    }
}
