package onetomany.Rooms;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int x;
    private int y;
    private int xLen;
    private int yLen;
    private boolean isRoom;
    private int hallCount;
    private boolean isStart;
    private boolean isExit;
    private int numRoom;

    @ElementCollection
    private List<Integer> connectedRooms = new ArrayList<>();

    public Room(int x, int y, int xLen, int yLen, boolean isRoom, int hallCount, boolean isStart, boolean isExit){
        this.x = x;
        this.y = y;
        this.xLen = xLen;
        this.yLen = yLen;
        this.isRoom = isRoom;
        this.hallCount = hallCount;
        this.isStart = isStart;
        this.isExit = isExit;
        this.numRoom= numRoom;
        this.connectedRooms = connectedRooms;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getnumRoom() {
        return numRoom;
    }

    public void setnumRoom(int numRoom) {
        this.numRoom= numRoom;
    }

    public boolean isRoom() {
        return isRoom;
    }

    public void setRoom(boolean room) {
        isRoom = room;
    }

    public int getyLen() {
        return yLen;
    }

    public void setyLen(int yLen) {
        this.yLen = yLen;
    }

    public int getxLen() {
        return xLen;
    }

    public void setxLen(int xLen) {
        this.xLen = xLen;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getHallCount() {
        return hallCount;
    }

    public void setHallCount(int hallCount) {
        this.hallCount = hallCount;
    }

    public boolean isStart() {
        return isStart;
    }
    public void setStart(boolean start) {
        isStart = start;
    }
    public boolean isExit() {
        return isExit;
    }

    public List<Integer> getConnectedRooms() {
        return connectedRooms;
    }

    public void addConnectedRoom(int numRoom) {
        this.connectedRooms.add(numRoom);
    }

    public void removeConnectedRoom(int numRoom) {
        this.connectedRooms.remove(Integer.valueOf(numRoom));
    }
}