package com.example.androidexample;


import static com.example.androidexample.CharacterCustomization.userClassGlobal;
import static com.example.androidexample.CharacterCustomization.userColorGlobal;
import static com.example.androidexample.PlayerSelection.globalPlayerId;
import static com.example.androidexample.gameobject.Attack.MAX_SPEED;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.example.androidexample.gameobject.Ally;
import com.example.androidexample.gameobject.Attack;
//import com.example.androidexample.gameobject.BigEnemy;
import com.example.androidexample.gameobject.Circle;
import com.example.androidexample.gameobject.Enemy;
import com.example.androidexample.gameobject.NormalEnemy;
import com.example.androidexample.gameobject.Player;
import com.example.androidexample.gameobject.Room;
import com.example.androidexample.gameobject.SmallEnemy;
import com.example.androidexample.gamepanel.ExitButton;
import com.example.androidexample.gamepanel.GameOver;
import com.example.androidexample.gamepanel.Joystick;
import com.example.androidexample.gamepanel.Pause;
import com.example.androidexample.gamepanel.PauseButton;
import com.example.androidexample.gamepanel.Performance;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

// Game manages all objects in the game and is responsible for updating states and screen

public class Game extends SurfaceView implements SurfaceHolder.Callback {
    private final Player player;
    //private final Ally ally;

    private static final double LIFESPAN_SECONDS = 2; // lifespan of 2 seconds
    private double lifespan;

    private int groupID = 1;
    private int groupIDToRemove = 0;

    private int classTimeToShoot = 0;

    long attackCreationTime = System.currentTimeMillis();

    public static ArrayList<Ally> allyArrayList = new ArrayList<>();

    Random random = new Random();

    private final Joystick joystick;
    private final Performance performance;
    private boolean gameIsPaused = false;
    private GameLoop gameLoop;
    private List<Enemy> enemyList = new ArrayList<Enemy>();
    private List<NormalEnemy> normalEnemyList = new ArrayList<NormalEnemy>();
    //private List<BigEnemy> bigEnemyList = new ArrayList<BigEnemy>();
    private List<SmallEnemy> smallEnemyList = new ArrayList<SmallEnemy>();
    private List<Attack> attackList = new ArrayList<Attack>();
    private Context context;
    private int joystickPointerId = 0;
    private int numberOfAttacksToCheck = 0;
    private GameOver gameOver;
    private Pause pause;
    private String statsUrl = "http://coms-309-020.class.las.iastate.edu:8080/Stats/Player/";
    private PauseButton pauseButton;
    private GameDisplay gameDisplay;
    private ExitButton exitButton;
    public static boolean isPaused = false;

    private int killCounter = 0;
    private int levelCounter = 0;
    private int floorCounter = 0;

    private int userFloor = 0;
    private double userHealth = 0.0;
    private int userItems = 0;
    private int userKills = 0;
    private int userLevel = 0;
    private double userTimeLeft = 0;
    private double userxp = 0;
    private int gameUserId = 0; //Might not need

    private JSONObject JObject = new JSONObject();

    private ArrayList<Room> rooms = new ArrayList<Room>();

    int offsetRoomX;
    int offsetRoomY;

    public Game(Context context) {
        super(context);

        //Get surfaceHolder and add callback
        SurfaceHolder surfaceHolder = getHolder();
        surfaceHolder.addCallback(this);

        this.context = context;
        gameLoop = new GameLoop(this, surfaceHolder);

        // Initialize game panels
        performance = new Performance(getContext(), gameLoop);
        gameOver = new GameOver(getContext());
        pause = new Pause(getContext());
        pauseButton = new PauseButton(getContext());
        exitButton = new ExitButton(getContext());
        joystick = new Joystick(275, 700, 70, 40);

        // Initialize player
        //player = new Player(1000, 500, 30, getContext(), joystick, userColorGlobal);
        player = new Player(1000, 500, 30, getContext(), joystick, userColorGlobal, userClassGlobal);
        //WebSocketManager.getInstance().sendMessage(String.valueOf(userColorGlobal));
        // Initialize enemy
        setFocusable(true);
        // Initialize Allies
        //ally = new Ally(1000, 500, 30, getContext(), joystick, )
        // Here we need to call to wherever the Lobby id was given and connect to /Multi/{id}/{session} or lobbyid

        // We then send a single message with OUR COLOR SETTING

        // We then take every response and add the usernames into an array and for each element in the array non-null
        // We draw another Ally to the screen and bind them someone, whether we add the username to the constructor or whatever
        /*for (int i = 0; i < messageResponseCounter; i++) {
            allyArrayList.add(new Ally(1000, 500, getContext(), 30));
        }*/
        //ally = new Ally(1000, 500, 30, getContext(), joystick, )

        // Initialize game display to follow player
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        gameDisplay = new GameDisplay(displayMetrics.widthPixels, displayMetrics.heightPixels, player);

        userClassGlobal = 3;
        //Setting milliseconds as 1500
        userClassGlobal = 2;
        if (userClassGlobal == 1) { //ranged
            classTimeToShoot = 1500;
        } else if (userClassGlobal == 2) { //magic
            classTimeToShoot = 400;
        } else if (userClassGlobal == 3) { //melee
            classTimeToShoot = 250;
        }

        //GENERATE ROOMS
        //generateRoomsRequest(); //not working yet - backend stuff

        //TEST 1
//        rooms.add(new Room(210, 100, 90, 50, false, 0, false, false, context, player)); //hall
//        rooms.add(new Room(300, 75, 100, 100, true, 1, false, true, context, player)); // exit
//        rooms.add(new Room(10, 10, 200, 200, true, 1, true, false, context, player)); //start

        //TEST 2
        rooms.add(new Room(200, 550, 200, 500, false, 0, false, false, context, player));//hall 1
        rooms.add(new Room(550, 200, 500, 200, false, 0, false, false, context, player));//hall 2
        rooms.add(new Room(1050, 100, 400, 400, true, 1, false, true, context, player));//exit
        rooms.add(new Room(50, 50, 500, 500, true, 2, false, false, context, player));//room
        rooms.add(new Room(50, 1050, 500, 500, true, 1, true, false, context, player));//start

        //if room is start, set offsets and set it as player current room
        for(Room room:rooms){
            if(room.isStart()){
                player.setCurrRoom(room);

                int centerX = room.getX() + (room.getxLen() / 2);
                int centerY = room.getY() + (room.getyLen() / 2);

                offsetRoomX = 1000 - centerX;
                offsetRoomY = 500 - centerY;
            }
        }
        //offset every room in array to move to center of player
        for(Room room:rooms){
            room.setX(offsetRoomX);
            room.setY(offsetRoomY);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        //Handle Touch Event Actions
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                if (PauseButton.contains((int) event.getX(), (int) event.getY())) {
                    // The text was clicked, perform an action
                    if (!isPaused) {
                        isPaused = true;
                        gameIsPaused = true;
                    } else {
                        isPaused = false;
                        gameIsPaused = false;
                    }
                }

                if (isPaused && ExitButton.contains((int) event.getX(), (int) event.getY())) {
                    exitGameGetRequest();
                    //exitGamePutRequest();
                    Intent intent = new Intent(Game.this.getContext(), Home.class);
                    getContext().startActivity(intent);
                }
            case MotionEvent.ACTION_POINTER_DOWN:
                if (joystick.getIsPressed()) {
                    // Joystick was pressed before this event --> attack
                    numberOfAttacksToCheck++;
                } else if (joystick.isPressed((double) event.getX(), (double) event.getY())) {
                    // Joystick is pressed in this event --> setispressed(true)
                    joystickPointerId = event.getPointerId(event.getActionIndex());
                    joystick.setIsPressed(true);
                } else {
                    // Joystick was not pressed before and isn't pressed --> attack
                    numberOfAttacksToCheck++;
                }
                return true;
            case MotionEvent.ACTION_MOVE:
                if (joystick.getIsPressed()) {
                    joystick.setActuator((double) event.getX(), (double) event.getY());
                }
                return true;

            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_POINTER_UP:
                if (joystickPointerId == event.getPointerId(event.getActionIndex())) {
                    //joystick was let go of --> pressed false and reset actuator
                    joystick.setIsPressed(false);
                    joystick.resetActuator();
                }


                return true;
        }

        return super.onTouchEvent(event);
    }

    @Override
    public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
        gameLoop.startLoop();
    }

    @Override
    public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i, int i1, int i2) {

    }

    @Override
    public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {

    }

    @Override
    public void draw(Canvas canvas) {
        super.draw(canvas);

        //draw each room in the list
        for (Room room : rooms){
            room.draw(canvas, gameDisplay);
        }

        joystick.draw(canvas);
        pauseButton.draw(canvas);
        player.draw(canvas, gameDisplay);

        if (isPaused) {
            Pause.draw(canvas);
            exitButton.draw(canvas);
        }

        /*for (NormalEnemy enemy : normalEnemyList) {
            enemy.draw(canvas, gameDisplay);
        }

        for (SmallEnemy enemy : smallEnemyList) {
            enemy.draw(canvas, gameDisplay);
        }

        for (BigEnemy enemy : bigEnemyList) {
            enemy.draw(canvas, gameDisplay);
        }*/

        for (Enemy enemy : enemyList) {
            enemy.draw(canvas, gameDisplay);
        }

        for (Attack attack : attackList) {
            attack.draw(canvas, gameDisplay);
        }

        /*for (Attack attack : attackList) {
            if (attackUpdateCounter != 3) {
                attack.draw(canvas, gameDisplay);
            } else {
                attackUpdateCounter = 0;
                attack.draw(canvas, gameDisplay);
            }
        }*/
        for (Ally ally : allyArrayList) {
            ally.draw(canvas, gameDisplay);
        }
        // Draw Game over if the player dies
        if (player.getHealthPoints() <= 0) {
            gameOver.draw(canvas);
        }
    }


    public void update() {
        /*long timeSinceAttackCreation = currentTime - attackCreationTime;

        if (timeSinceAttackCreation > 500) {
            attackCreationTime = currentTime;
        }*/

        if (!gameIsPaused) {
            //If player dead, stop updating
            if (player.getHealthPoints() <= 0) {
                return;
            }

            joystick.update();

            if (inBounds(player)) {
                player.update();
            } else {
                scooch(player);
            }

            for (Ally ally : allyArrayList) {
                ally.update();
            }

            while ((enemyList.size()) < 10) {
                int enemyType = random.nextInt(3);
                switch (enemyType) {
                    case 0:
                        enemyList.add(new Enemy(1000, 0, getContext(), player, ContextCompat.getColor(context, R.color.orange), 100));
                        break;
                    case 1:
                        enemyList.add(new Enemy(1000, 0, getContext(), player, ContextCompat.getColor(context, R.color.green), 30));
                        break;
                    case 2:
                        enemyList.add(new Enemy(1000, 0, getContext(), player, ContextCompat.getColor(context, R.color.yellow), 20));
                        break;
                }
            }
            /*if (Enemy.readyToSpawn()) {
                normalEnemyList.add(new NormalEnemy(getContext(), player));
                bigEnemyList.add(new BigEnemy(getContext(), player));
                smallEnemyList.add(new SmallEnemy(getContext(), player));
            }*/

            while (numberOfAttacksToCheck > 0) {
                double directionX = player.getDirectionX() * MAX_SPEED;
                double directionY = player.getDirectionY() * MAX_SPEED;

                //ranged
                if (userClassGlobal == 1) {
                    attackList.add(new Attack(getContext(), player, directionX, directionY, groupID));
                    attackCreationTime = System.currentTimeMillis();
                    groupIDToRemove = groupID;
                    groupID++;
                    numberOfAttacksToCheck--;
                    //magic
                } else if (userClassGlobal == 2) {
                    double directionAngle = Math.atan2(directionY, directionX);
                    double offsetAngle = Math.PI / 12; // Offset angle for the attacks, adjust as needed

                    for (int i = -1; i <= 1; i++) {
                        double attackAngle = directionAngle + i * offsetAngle;
                        double attackDirectionX = Math.cos(attackAngle);
                        double attackDirectionY = Math.sin(attackAngle);

                        attackList.add(new Attack(getContext(), player, attackDirectionX, attackDirectionY, groupID));
                    }

                    attackCreationTime = System.currentTimeMillis();
                    groupIDToRemove = groupID;
                    groupID++;
                    numberOfAttacksToCheck--;
                    //Melee
                } else if (userClassGlobal == 3) {
                    double directionAngle = Math.atan2(directionY, directionX);
                    double offsetAngle = Math.PI / 12; // Offset angle for the attacks, adjust as needed

                    for (int i = -2; i <= 2; i++) {
                        double attackAngle = directionAngle + i * offsetAngle;
                        double attackDirectionX = Math.cos(attackAngle);
                        double attackDirectionY = Math.sin(attackAngle);

                        attackList.add(new Attack(getContext(), player, attackDirectionX, attackDirectionY, groupID));
                    }


                    attackCreationTime = System.currentTimeMillis();
                    groupIDToRemove = groupID;
                    groupID++;
                    numberOfAttacksToCheck--;
                }


            }
            for (Enemy enemy : enemyList) {
                enemy.update();
            }

            /*for (NormalEnemy enemy : normalEnemyList) {
                enemy.update();
            }

            for (BigEnemy enemy : bigEnemyList) {
                enemy.update();
            }

            for (SmallEnemy enemy : smallEnemyList) {
                enemy.update();
            }*/

            for (Attack attack : attackList) {
                attack.update();
            }

            Log.d("attacks", attackList.toString());
            //Log.d("enemies", enemyList.toString());
            //Log.d("counter", String.valueOf(attackUpdateCounter));
            //Log.d("attacks creation", String.valueOf(timeSinceAttackCreation));

            Iterator<Enemy> iteratorEnemy = enemyList.iterator();
            while (iteratorEnemy.hasNext()) {
                Circle enemy = iteratorEnemy.next();
                if (Circle.isColliding(enemy, player)) {
                    iteratorEnemy.remove();
                    player.setHealthPoints(player.getHealthPoints() - 1);
                    continue;
                }

                if (attackList.size() > 12) {
                    attackList.clear();
                }

                Iterator<Attack> iteratorAttack = attackList.iterator();
                while (iteratorAttack.hasNext()) {
                    Attack attack = iteratorAttack.next();
                    long currentTime = System.currentTimeMillis();
                    long timeSinceAttackCreation = currentTime - attackCreationTime;

                    // remove
                    if (Circle.isColliding(attack, enemy)) {
                        iteratorAttack.remove();
                        iteratorEnemy.remove();
                        killCounter++;
                        break;
                    } else if ((attack.getGroupId() == groupIDToRemove) && (timeSinceAttackCreation > classTimeToShoot)) {
                        iteratorAttack.remove();
                    }
                }

                /*Iterator<NormalEnemy> iteratorNormalEnemy = normalEnemyList.iterator();
                while (iteratorNormalEnemy.hasNext()) {
                    Circle normalEnemy = iteratorNormalEnemy.next();
                    if (Circle.isColliding(normalEnemy, player)) {
                        iteratorNormalEnemy.remove();
                        player.setHealthPoints(player.getHealthPoints() - 1);
                        continue;
                    }

                    if (attackList.size() > 12) {
                        attackList.clear();
                    }

                    Iterator<Attack> iteratorNormalAttack = attackList.iterator();
                    while (iteratorNormalAttack.hasNext()) {
                        Attack attack = iteratorNormalAttack.next();
                        long currentTime = System.currentTimeMillis();
                        long timeSinceAttackCreation = currentTime - attackCreationTime;

                        // remove
                        if (Circle.isColliding(attack, normalEnemy)) {
                            iteratorNormalAttack.remove();
                            iteratorNormalEnemy.remove();
                            killCounter++;
                            break;
                        } else if ((attack.getGroupId() == groupIDToRemove) && (timeSinceAttackCreation > classTimeToShoot)) {
                            iteratorNormalAttack.remove();
                        }
                    }






                Iterator<SmallEnemy> iteratorSmallEnemy = smallEnemyList.iterator();
                while (iteratorSmallEnemy.hasNext()) {
                    Circle smallEnemy = iteratorSmallEnemy.next();
                    if (Circle.isColliding(smallEnemy, player)) {
                        iteratorSmallEnemy.remove();
                        player.setHealthPoints(player.getHealthPoints() - 1);
                        continue;
                    }

                    if (attackList.size() > 12) {
                        attackList.clear();
                    }

                    Iterator<Attack> iteratorSmallAttack = attackList.iterator();
                    while (iteratorSmallAttack.hasNext()) {
                        Attack attack = iteratorSmallAttack.next();
                        long currentTime = System.currentTimeMillis();
                        long timeSinceAttackCreation = currentTime - attackCreationTime;

                        // remove
                        if (Circle.isColliding(attack, smallEnemy)) {
                            iteratorSmallAttack.remove();
                            iteratorSmallEnemy.remove();
                            killCounter++;
                            break;
                        } else if ((attack.getGroupId() == groupIDToRemove) && (timeSinceAttackCreation > classTimeToShoot)) {
                            iteratorSmallAttack.remove();
                        }
                    }
                }






                    Iterator<BigEnemy> iteratorBigEnemy = bigEnemyList.iterator();
                    while (iteratorBigEnemy.hasNext()) {
                        Circle BigEnemy = iteratorBigEnemy.next();
                        if (Circle.isColliding(BigEnemy, player)) {
                            iteratorBigEnemy.remove();
                            player.setHealthPoints(player.getHealthPoints() - 1);
                            continue;
                        }

                        if (attackList.size() > 12) {
                            attackList.clear();
                        }

                        Iterator<Attack> iteratorBigAttack = attackList.iterator();
                        while (iteratorBigAttack.hasNext()) {
                            Attack attack = iteratorBigAttack.next();
                            long currentTime = System.currentTimeMillis();
                            long timeSinceAttackCreation = currentTime - attackCreationTime;

                            // remove
                            if (Circle.isColliding(attack, BigEnemy)) {
                                iteratorBigAttack.remove();
                                iteratorBigEnemy.remove();
                                killCounter++;
                                break;
                            } else if ((attack.getGroupId() == groupIDToRemove) && (timeSinceAttackCreation > classTimeToShoot)) {
                                iteratorBigAttack.remove();
                            }
                        }
                    }*/

                gameDisplay.update();
            }
        }
    }

        public void pause () {
            gameLoop.stopLoop();
        }

    //this method determines if the player is inside the boundaries of the map
    private boolean inBounds(Player player){
        int xPos = (int)player.getPositionX();
        int yPos = (int)player.getPositionY();
        for(Room room:rooms){
            if(xPos >= room.getLeft() && xPos <= room.getRight() &&
                yPos >= room.getTop() && yPos <= room.getBottom()){
                player.setCurrRoom(room);
                return true;
            }
        }
        return false;
    }

    private void generateRoomsRequest() {
        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                "http://coms-309-020.class.las.iastate.edu:8080/floor/generate",
                null, //GET request has no request body
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("JSONArray response", response.toString());
                        try {
                            // Parse each JSON object in the array
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject jsonObject = response.getJSONObject(i);
                                Log.d("JSON Object", jsonObject.toString());
                                /*Extract values from JSON and create Room object*/
                                int id = jsonObject.getInt("id");
                                int x = 20 * jsonObject.getInt("x");
                                int y = 20 * jsonObject.getInt("y");
                                int xLen = 20 * jsonObject.getInt("xLen");
                                int yLen = 20 * jsonObject.getInt("yLen");
                                int hallCount = jsonObject.getInt("hallCount");
                                boolean isStart = jsonObject.getBoolean("start");
                                boolean isRoom = jsonObject.getBoolean("room");
                                boolean isExit = jsonObject.getBoolean("exit");
                                Room room = new Room(x, y, xLen, yLen, isRoom, hallCount, isStart, isExit, context, player);
                                rooms.add(room);
                                Log.d("parsed in x value data", String.valueOf((int)rooms.get(i).getPositionX()));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Generate Rooms onError", error.toString());
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                params.put("param1", "value1");
                params.put("param2", "value2");
                return params;
            }
        };
        VolleySingleton.getInstance(context).addToRequestQueue(request);
    }

    //this method will scooch the player back into its room boundaries so they can keep playing and not get stuck
    private void scooch(Player player){
        if(player.getPositionX() <= player.getCurrRoom().getLeft()){ //player hit left barrier
            player.scoochX(5);
        }else if(player.getPositionX() >= player.getCurrRoom().getRight()){ //player hit right barrier
            player.scoochX(-5);
        }
        if(player.getPositionY() <= player.getCurrRoom().getBottom()){ //player hit bottom barrier
            player.scoochY(5);
        }else if(player.getPositionY() >= player.getCurrRoom().getTop()){ //player hit top barrier
            player.scoochY(-5);
        }
    }



        private void exitGameGetRequest() {
            Log.d("USERID", String.valueOf(User.id));
            Log.d("GLOBALPLAYERID", String.valueOf(globalPlayerId));
            StringRequest request = new StringRequest(
                    Request.Method.GET,
                    statsUrl + globalPlayerId,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            JSONObject JObject;
                            //firstKillsText.setText(response);
                            try {
                                JObject = new JSONObject(response);

                                gameUserId = JObject.getInt("id");
                                userFloor = JObject.getInt("floor");
                                userHealth = JObject.getDouble("health");
                                userItems = JObject.getInt("items");
                                userKills = JObject.getInt("kills");
                                userLevel = JObject.getInt("level");
                                userTimeLeft = JObject.getDouble("timeLeft");
                                userxp = JObject.getDouble("xp");

                                Log.d("GETRESPONSE", response);

                                exitGamePutRequest();
                                Log.d("USERID", String.valueOf(User.id));
                                Log.d("JSONOBJECT", JObject.toString());
                                //Log.d("USERID", String.valueOf(User.id));
                            } catch (JSONException e) {
                                throw new RuntimeException(e);
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Log.d("VolleyDelete", error.toString());
                        }
                    }
            ) {
                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {
                    HashMap<String, String> headers = new HashMap<String, String>();
                    //                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                    //                headers.put("Content-Type", "application/json");
                    return headers;
                }

                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<String, String>();
                    //                params.put("param1", "value1");
                    //                params.put("param2", "value2");
                    return params;
                }
            };

            // Adding request to request queue
            VolleySingleton.getInstance(context).addToRequestQueue(request);
        }

    private void exitGamePutRequest() {

        //firstKillsText.setText(response);
        try {
            //firstKillsText.setText(response);
            JObject.put("floor", userFloor);
            JObject.put("health", userHealth);
            JObject.put("items", userItems);
            JObject.put("kills", userKills + killCounter); //The kills are what we are changing
            JObject.put("level", userLevel);
            JObject.put("timeLeft", userTimeLeft);
            JObject.put("xp", userxp);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.PUT,
                statsUrl + globalPlayerId,
                JObject,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("PutJSon", JObject.toString());

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("VolleyDelete", error.toString());
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                //                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                //                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                //                params.put("param1", "value1");
                //                params.put("param2", "value2");
                return params;
            }
        };

        // Adding request to request queue
        VolleySingleton.getInstance(context).addToRequestQueue(request);
    }
    }

