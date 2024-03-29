package onetomany.Rooms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import onetomany.Rooms.Room;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Random;

@RestController
public class RoomController {

    @Autowired
    RoomRepository RoomRepository;
    @GetMapping(path = "/floor/generate")
    public Room[] floorGen() {
        Random rand = new Random();

        // Set amount of rooms on this floor between 7 and 15
        Room[] floor = new Room[7 + rand.nextInt(8)];

        // Room 0 should always be in the same to hold the exit
        floor[0] = new Room(-2, -2, 4, 4, true);

        for(int i = 1; i <= floor.length - 1; i++){
            floor[i] = new Room(rand.nextInt(380) - 200, rand.nextInt(380) - 200, rand.nextInt(20), rand.nextInt(20), true);
            for(int j = i - 1; j >= 0; j--){
                // coordinate stats of new room
                int xStart1 = floor[i].getX();
                int xEnd1 = floor[i].getX() + floor[i].getxLen();
                int yStart1 = floor[i].getY();
                int yEnd1 = floor[i].getY() + floor[i].getyLen();

                // coordinate stats of existing room
                int xStart2 = floor[j].getX();
                int xEnd2 = floor[j].getX() + floor[j].getxLen();
                int yStart2 = floor[j].getY();
                int yEnd2 = floor[j].getY() + floor[j].getyLen();

                // Checking for overlap using the start and endpoints of each line that makes up the edges of rooms
                if(((xStart1 <= xStart2 && xStart2 <= xEnd1) || (xStart1 <= xEnd2 && xEnd2 <= xEnd1)) && ((yStart1 <= yStart2 && yStart2 <= yEnd1) || (yStart1 <= yEnd2 && yEnd2 <= yEnd1))){
                    floor[i] = null;
                    i--;
                    break;
                }
            }
        }
        return floor;
    }
//    @GetMapping(path = "/floor/generate")
//    Room[] floorGen() {
//        Random rand = new Random();
//
//        //Set amount of rooms on this floor between 7 and 15
//        Room[] floor = new Room[7 + rand.nextInt(8)];
//
//        //Room 0 should always be in the same to hold the exit
//        floor[0] = new Room(-2, -2, 4, 4, true);
//
//        for(int i = 1; i <= floor.length - 1; i++){
//            floor[i] = new Room (rand.nextInt(380) - 200, rand.nextInt(380) - 200, rand.nextInt(20), rand.nextInt(20), true);
//            for(int j = i - 1; j >= 0; j--){
//                //coordinate stats of new room
//                int xStart1 = floor[i].getX();
//                int xEnd1 = floor[i].getX() + floor[i].getxLen();
//                int yStart1 = floor[i].getY();
//                int yEnd1 = floor[i].getY() + floor[i].getyLen();
//
//                //coordinate stats of existing room
//                int xStart2 = floor[j].getX();
//                int xEnd2 = floor[j].getX() + floor[j].getxLen();
//                int yStart2 = floor[j].getY();
//                int yEnd2 = floor[j].getY() + floor[j].getyLen();
//
//                //Checking for overlap using the start and endpoints of each line that makes up the edges of rooms
//                if(((xStart1 <= xStart2 && xStart2 <= xEnd1) || (xStart1 <= xEnd2 && xEnd2 <= xEnd1)) && ((yStart1 <= yStart2 && yStart2 <= yEnd1) || (yStart1 <= yEnd2 && yEnd2 <= yEnd1))){
//                    floor[i] = null;
//                    i--;
//                    break;
//                }
//
//            }
//
//        }
//        return floor;
//    }
}
