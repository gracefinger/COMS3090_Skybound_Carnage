package onetomany.Rooms;

import javax.persistence.*;
import java.awt.*;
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


    public Room(int x, int y, int xLen, int yLen, boolean isRoom){
        this.x = x;
        this.y = y;
        this.xLen = xLen;
        this.yLen = yLen;
        this.isRoom = isRoom;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public Point getCenter() {
        int centerX = this.x + this.xLen / 2;
        int centerY = this.y + this.yLen / 2;
        return new Point(centerX, centerY);
    }
}
