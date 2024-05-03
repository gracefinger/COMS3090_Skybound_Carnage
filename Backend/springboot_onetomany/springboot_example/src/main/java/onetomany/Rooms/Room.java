package onetomany.Rooms;

import onetomany.Saves.Save;

import javax.persistence.*;

@Entity
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name = "save_id")
    private Save save;
    private int x;
    private int y;
    private int xLen;
    private int yLen;
    private boolean isRoom;
    private int hallCount;
    private boolean isStart;
    private boolean isExit;
    private int numRoom;
    private int r1;
    private int r2;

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
        return Math.abs(yLen);
    }

    public void setyLen(int yLen) {
        this.yLen = Math.abs(yLen);
    }

    public int getxLen() {
        return Math.abs(xLen);
    }

    public void setxLen(int xLen) {
        this.xLen = Math.abs(xLen);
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

    public int getR1() {
        return r1;
    }
    public int getR2() {
        return r2;
    }

    public void addR1(int numRoom) {
        this.r1 = numRoom;
    }
    public void addR2(int numRoom) {
        this.r2 = numRoom;
    }
}