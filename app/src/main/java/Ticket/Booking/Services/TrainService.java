package Ticket.Booking.Services;

import Ticket.Booking.Entities.Train;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TrainService {
private List<Train> trainList;
private ObjectMapper objectMapper = new ObjectMapper();
private final static String TRAIN_BD_PATH = "C:\\Users\\Acer\\Desktop\\IRCTC\\app\\src\\main\\java\\Ticket\\Booking\\LocalDB\\Trains.json";

public TrainService() throws IOException {
    File trains = new File(TRAIN_BD_PATH);
    trainList = objectMapper.readValue(trains, new TypeReference<List<Train>>() {});
}
public List<Train> seachTrains (String source,String destination){
    return trainList.stream().filter(train -> validTrain(train,source,destination)).collect(Collectors.toList());
}
public void addTrain(Train newtrain){
    Optional<Train> existingTrain = trainList.stream().filter( train -> train.getTrainId().equalsIgnoreCase(newtrain.getTrainId())).findFirst();
    if (existingTrain.isPresent()){
        updateTrain(newtrain);
    }else {
        trainList.add(newtrain);
        savetrainListtofile();
    }
}
public void updateTrain(Train updatetrain){
    OptionalInt index = IntStream.range(0, trainList.size())
            .filter(i -> trainList.get(i).getTrainId().equalsIgnoreCase(updatetrain.getTrainId()))
            .findFirst();
    if (index.isPresent()){
        trainList.set(index.getAsInt(), updatetrain);
        savetrainListtofile();

    }else {
        addTrain(updatetrain);
    }

}
public void savetrainListtofile(){
    try{
        objectMapper.writeValue(new File(TRAIN_BD_PATH), trainList);

    } catch (IOException e) {
        e.printStackTrace();
    }
}
private boolean validTrain(Train train, String source, String destination){
List<String> stationOrder = train.getStations();
int sourceindex = stationOrder.indexOf(source.toLowerCase());
int destinationindex = stationOrder.indexOf(destination.toLowerCase());
return sourceindex != -1 && destinationindex != -1 && sourceindex< destinationindex;
}

}
