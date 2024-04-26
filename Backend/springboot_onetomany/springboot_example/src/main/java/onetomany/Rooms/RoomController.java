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

        // Set amount of rooms on this floor between 7 and 15
        Room[] floor = new Room[7 + rand.nextInt(8)];

        //Room 0 should always be in the same to hold the exit
        floor[0] = new Room(-2, -2, 4, 4, true, 0, false,true);


        for(int i = 1; i <= floor.length - 1; i++){
            floor[i] = new Room (rand.nextInt(380) - 200, rand.nextInt(380) - 200, (rand.nextInt(20) + 10), (rand.nextInt(20) + 10), true, 0, false, false);
            for(int j = i - 1; j >= 0; j--){
                // Coordinate stats of new room
                int xStart1 = floor[i].getX();
                int xEnd1 = floor[i].getX() + floor[i].getxLen();
                int yStart1 = floor[i].getY();
                int yEnd1 = floor[i].getY() + floor[i].getyLen();

                // Coordinate stats of existing room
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
        int startRoomIndex = rand.nextInt(floor.length-1 )+1 ;
        floor[startRoomIndex].setStart(true);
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
                    Room hall = new Room( hallX, 0, hallXLen, 0, false, 0, false, false);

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
                    // Check if hall is not null before adding
                    if (hall != null) {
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
                    Room hall = new Room( 0, hallY, 0, hallYLen, false, 0, false,false);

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
        // "Complex" Hallways
        // Rooms that don't overlap on the x-axis or y-axis with another room still need a corridor,
        // This is done by finding one of the nearest rooms and then drawing 2 hallways one on each axis
        // to overlap with each other effectively forming one hallway that turns at a 90-degree angle
        for(int i = 0; i <= floor.length - 1; i++){
            double shortestDist = 500;
            Room HallEnd = floor[0];
            int HallEndId = 0;
            //Look for rooms with no halls
            if(floor[i].getHallCount() == 0){
                for(int j = 0; j <= floor.length - 1; j++){
                    //Make sure the room doesn't look at itself
                    if(i == j){break;}
                    //Find the center point of our disconnected room
                    double Center1X = (floor[i].getX() + floor[i].getxLen()) - (floor[i].getxLen() / 2.0);
                    double Center1Y = (floor[i].getY() + floor[i].getyLen()) - (floor[i].getyLen() / 2.0);

                    //Find the center point of our j room
                    double Center2X = (floor[j].getX() + floor[j].getxLen()) - (floor[j].getxLen() / 2.0);
                    double Center2Y = (floor[j].getY() + floor[j].getyLen()) - (floor[j].getyLen() / 2.0);

                    //Using Pythagorean's Theorem we can find the distance between our room centers
                    double distBetween = Math.sqrt((Math.pow(Math.abs(Center1X - Center2X) ,2)) + Math.pow(Math.abs(Center1Y - Center2Y) ,2));
                    if(distBetween < shortestDist) {
                        HallEnd = floor[j];
                        HallEndId = j;
                        shortestDist = distBetween;
                    }
                }

                //We now break hallway creation into four sections, each one accounting
                //for a different quadrant using our first room as a relative zero
                //Priming Variables
                int HallXx, HallXxLen, HallXy, HallXyLen;
                int HallYx, HallYxLen, HallYy, HallYyLen;
                Room HallX = null, HallY = null;

                //Quadrant 1 where the second room is +x and +y from initial room
                if(floor[i].getX() < HallEnd.getX() && floor[i].getY() < HallEnd.getY()){

                    //Generate the hall on the x-axis
                    HallXx = floor[i].getX() + floor[i].getxLen();
                    HallXxLen = (HallEnd.getX() + HallEnd.getxLen() - 1) - HallXx;

                    HallXy = floor[i].getY() + 1;
                    HallXyLen = floor[i].getyLen() - 2;

                    HallX = new Room(HallXx, HallXxLen, HallXy, HallXyLen, false, 0, false, false);

                    //Generate the hall on the y-axis
                    HallYx = HallEnd.getX() + 1;
                    HallYxLen = HallEnd.getxLen() - 2;

                    HallYy = floor[i].getY() + 1;
                    HallYyLen = HallEnd.getY() - HallYy;

                    HallY = new Room(HallYx, HallYxLen, HallYy, HallYyLen, false, 0, false, false);
                }

                //Quadrant 2 where the second room is -x and +y from initial room
                if(floor[i].getX() > HallEnd.getX() && floor[i].getY() < HallEnd.getY()){

                    //Generate the hall on the x-axis
                    HallXx = HallEnd.getX() + 1;
                    HallXxLen = floor[i].getX() - HallXx;

                    HallXy = floor[i].getY() + 1;
                    HallXyLen = floor[i].getyLen() - 2;

                    HallX = new Room(HallXx, HallXxLen, HallXy, HallXyLen, false, 0, false, false);

                    //Generate the hall on the y-axis
                    HallYx = HallEnd.getX() + 1;
                    HallYxLen = HallEnd.getxLen() - 2;

                    HallYy = floor[i].getY() + 1;
                    HallYyLen = HallEnd.getY() - HallYy;

                    HallY = new Room(HallYx, HallYxLen, HallYy, HallYyLen, false, 0,false, false);
                }

                //Quadrant 3 where the second room is -x and -y from initial room
                if(floor[i].getX() > HallEnd.getX() && floor[i].getY() > HallEnd.getY()){

                    //Generate the hall on the x-axis
                    HallXx = HallEnd.getX() + HallEnd.getxLen();
                    HallXxLen = floor[i].getX() - HallXx;

                    HallXy = HallEnd.getY() + 1;
                    HallXyLen = floor[i].getyLen() - 2;

                    HallX = new Room(HallXx, HallXxLen, HallXy, HallXyLen, false, 0,false, false);

                    //Generate the hall on the y-axis
                    HallYx = floor[i].getX() + 1;
                    HallYxLen = floor[i].getxLen() - 2;

                    HallYy = HallEnd.getY() + 1;
                    HallYyLen = floor[i].getY() - HallYy;

                    HallY = new Room(HallYx, HallYxLen, HallYy, HallYyLen, false, 0, false, false);
                }

                //Quadrant 4 where the second room is +x and -y from initial room
                if(floor[i].getX() < HallEnd.getX() && floor[i].getY() > HallEnd.getY()){

                    //Generate the hall on the x-axis
                    HallXx = floor[i].getX() + 1;
                    HallXxLen = HallXx - HallEnd.getX();

                    HallXy = HallEnd.getY() + 1;
                    HallXyLen = floor[i].getyLen() - 2;

                    HallX = new Room(HallXx, HallXxLen, HallXy, HallXyLen, false, 0,false,false);

                    //Generate the hall on the y-axis
                    HallYx = floor[i].getX() + 1;
                    HallYxLen = floor[i].getxLen() - 2;

                    HallYy = HallEnd.getY() + 1;
                    HallYyLen = floor[i].getY() - HallYy;

                    HallY = new Room(HallYx, HallYxLen, HallYy, HallYyLen, false, 0,false, false);
                }
                //Add halls and increment Hall Counts
                floorHalls.add(HallX);
                floorHalls.add(HallY);
                floor[i].setHallCount(floor[i].getHallCount() + 1);
                floor[HallEndId].setHallCount(floor[HallEndId].getHallCount() + 1);
            }
        }

        for(int i = 0; i <= floor.length - 1; i++){
            floorHalls.add(floor[i]);
        }

        return floorHalls;
    }
    public boolean isExitConnectedWithStart(ArrayList<Room> roomsAndHalls) {
        Room startRoom = null;
        Room exitRoom = null;

        // Find the start and exit rooms
        for (Room room : roomsAndHalls) {
            if (room.isStart()) {
                startRoom = room;
            }
            if (room.isExit()) {
                exitRoom = room;
            }
        }

        // If either the start or exit room is not found, return false
        if (startRoom == null || exitRoom == null) {
            return false;
        }

        // Check for direct or indirect connection
        for (Room room : roomsAndHalls) {
            if (room.isRoom() && room != startRoom && room != exitRoom) {
                // Check if the room is connected to the start room
                if (room.isConnectedTo(startRoom, roomsAndHalls)) {
                    // Check if the room is connected to the exit room
                    if (room.isConnectedTo(exitRoom, roomsAndHalls)) {
                        return true; // Indirect connection found
                    }
                }
            }
        }
        // If no path is found, return false
        return false;
    }
}