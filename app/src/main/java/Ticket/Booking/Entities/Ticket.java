package Ticket.Booking.Entities;

import java.util.Date;

public class Ticket {
    private String ticketId;
    private String UserId;
    private String source;
    private String destination;
    private String dateoftravel;
    private Train train;
    public Ticket(String ticketId,String userId,String source,String destination,String dateoftravel,Train train){
        this.dateoftravel=dateoftravel;
        this.UserId=userId;
        this.ticketId=ticketId;
        this.source=source;
        this.destination=destination;
        this.train=train;
    }
    public Ticket(){}
    public String getTicketInfo(){
        return String.format("Ticket ID: %s belongs to User %s from %s to %s on %s",ticketId, UserId, source, destination, dateoftravel);
    }

    public String getUserId() {
        return UserId;
    }

    public void setUserId(String userId) {
        UserId = userId;
    }

    public String getDateoftravel() {
        return dateoftravel;
    }

    public void setDateoftravel(String dateoftravel) {
        this.dateoftravel = dateoftravel;
    }

    public String getDestination() {
        return destination;
    }
    public void setDestination(){
        this.destination=destination;

    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }
}
