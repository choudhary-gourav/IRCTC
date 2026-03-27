package Ticket.Booking.Entities;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@JsonIgnoreProperties(ignoreUnknown = true)


public class User {
    private String name;
    private String Password;
    private String HashPassword;
    private String UserId;
    private List<Ticket> TicketBooked;


    public User(String name, String Password, String HashPassword, List<Ticket> TicketBooked, String UserId) {
        this.name = name;
        this.Password = Password;
        this.HashPassword = HashPassword;
        this.UserId = UserId;
        this.TicketBooked = TicketBooked;
    }

    public User(){
    }

    public String getName() {
        return name;
    }
    public String getPassword(){
        return Password;
    }

    public String getHashPassword() {
        return HashPassword;
    }

    public String getUserId() {
        return UserId;
    }
    public List<Ticket> getTicketBooked(){
        return TicketBooked;
    }
    public void printTickets(){
        for (int i = 0; i<TicketBooked.size(); i++){
            System.out.println(TicketBooked.get(i).getTicketInfo());
        }
    }
    public void setName(String name){
        this.name=name;
    }
    public void setHashPassword(String HashPassword){
        this.HashPassword=HashPassword;
    }

    public void setUserId(String userId) {
        this.UserId = userId;
    }

    public void setTicketBooked(List<Ticket> ticketBooked) {
        this.TicketBooked = ticketBooked;
    }
}