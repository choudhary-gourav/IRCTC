package Ticket.Booking.Entities;

import java.sql.Time;
import java.util.List;
import java.util.Map;

public class Train {
    private String trainId;
    private String trainNo;
    private List<List<Integer>> seats;
    private Map<String, String> stationsTimes;
    private List<String> stations;
    public Train(String trainId,String trainNo, List<List<Integer>>seats,Map<String,String>stationsTimes,List<String>stations){
    this.trainId=trainId;
    this.trainNo=trainNo;
    this.seats=seats;
    this.stationsTimes=stationsTimes;
    this.stations=stations;
    }
    public Train(){}

    public String getTrainId() {
        return trainId;
    }
    public String getTrainNo(){
        return trainNo;
    }

    public List<List<Integer>> getSeats() {
        return seats;
    }

    public List<String> getStations() {
        return stations;
    }

    public Map<String, String> getStationsTimes() {
        return stationsTimes;
    }

    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }

    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public void setTrainNo(String trainNo) {
        this.trainNo = trainNo;
    }

    public void setStationsTimes(Map<String, String> stationsTimes) {
        this.stationsTimes = stationsTimes;
    }
    public String getTrainInfo(){
        return String.format("Train ID is %s Train NO is %s",trainId,trainNo);
    }

}

