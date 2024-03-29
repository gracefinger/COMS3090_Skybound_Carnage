package onetomany.Rooms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
public class RoomController {

    @Autowired
    RoomRepository RoomRepository;
    @GetMapping(path = "/floor/generate")
    public Object[] floorGen() {
        Random rand = new Random();

        // Set amount of rooms on this floor between 7 and 15
        Room[] rooms = new Room[7 + rand.nextInt(8)];
        List<Room> hallways = new ArrayList<>();

        // Room 0 should always be in the same to hold the exit
        rooms[0] = new Room(-2, -2, 4, 4, true);

        for(int i = 1; i <= rooms.length - 1; i++){
            rooms[i] = new Room(rand.nextInt(380) - 200, rand.nextInt(380) - 200, rand.nextInt(20), rand.nextInt(20), true);
            for(int j = i - 1; j >= 0; j--){
                // coordinate stats of new room
                int xStart1 = rooms[i].getX();
                int xEnd1 = rooms[i].getX() + rooms[i].getxLen();
                int yStart1 = rooms[i].getY();
                int yEnd1 = rooms[i].getY() + rooms[i].getyLen();

                // coordinate stats of existing room
                int xStart2 = rooms[j].getX();
                int xEnd2 = rooms[j].getX() + rooms[j].getxLen();
                int yStart2 = rooms[j].getY();
                int yEnd2 = rooms[j].getY() + rooms[j].getyLen();

                // Checking for overlap using the start and endpoints of each line that makes up the edges of rooms
                if(((xStart1 <= xStart2 && xStart2 <= xEnd1) || (xStart1 <= xEnd2 && xEnd2 <= xEnd1)) && ((yStart1 <= yStart2 && yStart2 <= yEnd1) || (yStart1 <= yEnd2 && yEnd2 <= yEnd1))){
                    rooms[i] = null;
                    i--;
                    break;
                }
            }

            // Create a hallway connecting this room to the previous one
            if (i > 0 && rooms[i] != null && rooms[i - 1] != null) {
                int hallwayX = Math.min(rooms[i].getX(), rooms[i - 1].getX());
                int hallwayY = Math.min(rooms[i].getY(), rooms[i - 1].getY());
                int hallwayLenX = Math.abs(rooms[i].getX() - rooms[i - 1].getX()) + Math.max(rooms[i].getxLen(), rooms[i - 1].getxLen());
                int hallwayLenY = Math.abs(rooms[i].getY() - rooms[i - 1].getY()) + Math.max(rooms[i].getyLen(), rooms[i - 1].getyLen());
                hallways.add(new Room(hallwayX, hallwayY, hallwayLenX, hallwayLenY, false));
            }
        }

        // Combine rooms and hallways `into a single array
        Object[] floor = new Object[rooms.length + hallways.size()];
        System.arraycopy(rooms, 0, floor, 0, rooms.length);
        System.arraycopy(hallways.toArray(), 0, floor, rooms.length, hallways.size());

        return floor;
    }
}
