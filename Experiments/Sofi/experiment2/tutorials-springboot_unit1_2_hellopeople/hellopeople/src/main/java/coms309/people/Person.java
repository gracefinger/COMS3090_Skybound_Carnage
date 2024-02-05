package coms309.people;


/**
 * Provides the Definition/Structure for the people row
 *
 * @author Vivek Bengre
 */

public class Person {

    private String userName;

    private String preferedName;

    private String lastName;

    private String playerNumber;

    public Person(){
        
    }

    public Person(String userName, String preferedName, String lastName, String playerNumber){
        this.userName = userName;
        this.preferedName = preferedName;
        this.lastName = lastName;
        this.playerNumber = playerNumber;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getPreferedNameName() {
        return this.preferedName;
    }

    public void setPreferedName(String lastName) {
        this.preferedName = preferedName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String address) {
        this.lastName = lastName;
    }

    public String getPlayerNumber() {
        return this.playerNumber;
    }

    public void setPlayerNumber(String playerNumber) {
        this.playerNumber = playerNumber;
    }

    @Override
    public String toString() {
        return userName + " "
               + preferedName + " "
               + lastName + " "
               + playerNumber;
    }
}
