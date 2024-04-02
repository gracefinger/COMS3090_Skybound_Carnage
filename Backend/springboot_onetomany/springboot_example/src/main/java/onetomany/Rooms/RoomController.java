package onetomany.Rooms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Random;

@RestController
public class RoomController {

    @Autowired
    RoomRepository RoomRepository;


    @GetMapping(path = "/floor/generate")
    ArrayList<Room> floorGen() {
        Random rand = new Random();

        //Set amount of rooms on this floor between 7 and 15
        Room[] floor = new Room[7 + rand.nextInt(8)];

        //Room 0 should always be in the same to hold the exit
        floor[0] = new Room(-2, -2, 4, 4, true, 0);

        for(int i = 1; i <= floor.length - 1; i++){
            floor[i] = new Room (rand.nextInt(380) - 200, rand.nextInt(380) - 200, (rand.nextInt(20) + 10), (rand.nextInt(20) + 10), true, 0);
            for(int j = i - 1; j >= 0; j--){
                //coordinate stats of new room
                int xStart1 = floor[i].getX();
                int xEnd1 = floor[i].getX() + floor[i].getxLen();
                int yStart1 = floor[i].getY();
                int yEnd1 = floor[i].getY() + floor[i].getyLen();

                //coordinate stats of existing room
                int xStart2 = floor[j].getX();
                int xEnd2 = floor[j].getX() + floor[j].getxLen();
                int yStart2 = floor[j].getY();
                int yEnd2 = floor[j].getY() + floor[j].getyLen();

                //Checking for overlap using the start and endpoints of each line that makes up the edges of rooms
                if(((xStart1 <= xStart2 && xStart2 <= xEnd1) || (xStart1 <= xEnd2 && xEnd2 <= xEnd1)) && ((yStart1 <= yStart2 && yStart2 <= yEnd1) || (yStart1 <= yEnd2 && yEnd2 <= yEnd1))){
                    floor[i] = null;
                    i--;
                    break;
                }

            }

        }

        //Rooms are generated, time to make the hallways
        ArrayList<Room> floorHalls = new ArrayList<>();

        //"Simple" hallways (Straight Lines)
        //Go through the floors and check for x and y variable neighbors
        for(int i = 0; i <= floor.length - 1; i++){
            for(int j = 0; j <= floor.length - 1; j++){
                //Ensure a room isn't looking at itself
                if(i == j){break;}

                //coordinate stats of room 1
                int xStart1 = floor[i].getX();
                int xEnd1 = floor[i].getX() + floor[i].getxLen();
                int yStart1 = floor[i].getY();
                int yEnd1 = floor[i].getY() + floor[i].getyLen();

                //coordinate stats of room 2
                int xStart2 = floor[j].getX();
                int xEnd2 = floor[j].getX() + floor[j].getxLen();
                int yStart2 = floor[j].getY();
                int yEnd2 = floor[j].getY() + floor[j].getyLen();

                //Check for overlapping X
            if((xStart1 <= xStart2 && xStart2 <= xEnd1) || (xStart1 <= xEnd2 && xEnd2 <= xEnd1)) {
               Room start;
               Room stop;

               int hallX = Math.max(xStart1, xStart2) + 1;
               int hallXLen = Math.min(xEnd1, xEnd2) - 1 - hallX;


               //Start with the smaller of the two rooms on the X axis
               if((xEnd1 - xStart1) < (xEnd2 - xStart2)){ start = floor[i]; stop = floor[j];}
               else{start = floor[j]; stop = floor[i];}

               //Prime the X values
               Room hall = new Room( hallX, 0, hallXLen, 0, false, 0);

               int y = 0;
               int yLen = 0;
               if(start.getY() < stop.getY()){
                   y = start.getY() + start.getyLen();
                   yLen = stop.getY() - start.getY() - start.getyLen();
               }
               if(start.getY() > stop.getY()){
                    y = stop.getY() + stop.getyLen();
                    yLen = start.getY() - stop.getY() - stop.getyLen();
               }

               hall.setY(y);
               hall.setyLen(yLen);



               //Stop us from making very slim hallways
               if(hallXLen >= 3) {
                   floorHalls.add(hall);
                   floor[i].setHallCount(floor[i].getHallCount() + 1);
                   floor[j].setHallCount(floor[j].getHallCount() + 1);
               }
                }

                //Check for overlapping Y
                if((yStart1 <= yStart2 && yStart2 <= yEnd1) || (yStart1 <= yEnd2 && yEnd2 <= yEnd1)) {
                    Room start;
                    Room stop;

                    int hallY = Math.max(yStart1, yStart2) + 1;
                    int hallYLen = Math.min(yEnd1, yEnd2) - 1 - hallY;


                    //Start with the smaller of the two rooms on the Y axis
                    if((yEnd1 - yStart1) < (yEnd2 - yStart2)){ start = floor[i]; stop = floor[j];}
                    else{start = floor[j]; stop = floor[i];}

                    //Prime the Y values
                    Room hall = new Room( 0, hallY, 0, hallYLen, false, 0);

                    int x = 0;
                    int xLen = 0;
                    if(start.getX() < stop.getX()){
                        x = start.getX() + start.getxLen();
                        xLen = stop.getX() - start.getX() - start.getxLen();
                    }
                    if(start.getX() > stop.getX()){
                        x = stop.getX() + stop.getxLen();
                        xLen = start.getX() - stop.getX() - stop.getxLen();
                    }

                    hall.setX(x);
                    hall.setxLen(xLen);



                    //Stop us from making very slim hallways
                    if(hallYLen >= 3) {
                        floorHalls.add(hall);
                        floor[i].setHallCount(floor[i].getHallCount() + 1);
                        floor[j].setHallCount(floor[j].getHallCount() + 1);
                    }
                }
            }


        }

        for(int i = 0; i <= floor.length - 1; i++){
            floorHalls.add(floor[i]);
        }

        return floorHalls;
    }
}
