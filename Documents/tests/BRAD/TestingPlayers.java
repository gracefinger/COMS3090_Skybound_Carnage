
import onetomany.Accounts.Account;
import onetomany.Accounts.*;
import onetomany.Chat.*;
import onetomany.Stats.*;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import onetomany.Players.*;

@RunWith(SpringRunner.class)
public class TestingPlayers {
    @TestConfiguration
    static class PlayerContextConfiguration {
        @Bean
        public PlayerController playerController() {
            return new PlayerController();
        }

        @Bean
        PlayerRepository getPlayerRepository() {
            return mock(PlayerRepository.class);
        }

        @Bean
        AccountRepository getAccountRepository() {
            return mock(AccountRepository.class);
        }

        @Bean
        LobbyRepository getLobbyRepository() {
            return mock(LobbyRepository.class);
        }

        @Bean
        StatsRepository getStatsRepository() {
            return mock(StatsRepository.class);
        }

        @Bean
        public StatsController statsController(){ return new StatsController(); }
    }

    @Autowired
    private PlayerController playerController;

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private StatsRepository statsRepository;

    @Autowired
    private StatsController statsController;

    @Test
    public void testGetAllPlayers() {
        List<Player> players = new ArrayList<>();
        // Mock the findAll method to return a fixed list of accounts
        when(playerRepository.findAll()).thenReturn(players);

        // Mock the save() method to save argument to the list
        when(playerRepository.save((Player)any(Player.class)))
                .thenAnswer(x -> {
                    Player r = x.getArgument(0);
                    players.add(r);
                    return null;
                });

        // Print the result of the getAllPlayers method
        System.out.println(playerController.getAllPlayers());
    }
    @Test
    public void testCreatePlayer() {

        // Mock the StatsRepository to return a new Stats object
        Stats stats = new Stats();
        when(statsRepository.save(any(Stats.class))).thenReturn(stats);

        // Create a new Account object
        Player newPlayer = new Player();
        newPlayer.setColor(2);
        newPlayer.setShape(3);
        newPlayer.setHealth(100.0);
        newPlayer.setXp(35.0);
        newPlayer.setDifficulty(1);
        newPlayer.setLevel(3);
        newPlayer.setActive(true);
        newPlayer.setIsSingleplayer(true);
        newPlayer.setSaveId(75);

        // Call the createAccount method
        String result = playerController.createPlayer(newPlayer);

        // Verify that the result is not null (indicating a successful creation)
        assertNotNull(result);
        // Optionally, verify other aspects of the created account
    }
    @Test
    public void testUpdatePlayer() {
        // Mock the AccountRepository to return an existing account
        Player existingPlayer = new Player();
        existingPlayer.setHealth(100.0);
        // Set other necessary fields as needed
        when(playerRepository.findById(anyInt())).thenReturn(existingPlayer);

        // Create a new Account object with updated fields
        Player updatedPlayer = new Player();
        updatedPlayer.setHealth(75.34);
        // Set other necessary fields as needed

        // Call the updateAccount method
        Player result = playerController.updatePlayer(1, updatedPlayer);

        // Verify that the result is not null and the username has been updated
        assertNotNull(result);
        assertEquals(75.34, result.getHealth(), 0.1);
        // Optionally, verify other aspects of the updated account
    }
    @Test
    public void testGetStatsByPlayer() {
        // Mock the AccountRepository to return a specific account when searching by username and password
        Player expectedPlayer = new Player();
        Stats testStats = new Stats();
        Account testaccount = new Account();
        Lobby testlobby = new Lobby();
        
        testStats.setId(1);
        
        expectedPlayer.setId(1);
        expectedPlayer.setColor(2);
        expectedPlayer.setShape(3);
        expectedPlayer.setHealth(100.0);
        expectedPlayer.setXp(35.0);
        expectedPlayer.setDifficulty(1);
        expectedPlayer.setLevel(3);
        expectedPlayer.setActive(true);
        expectedPlayer.setIsSingleplayer(true);
        expectedPlayer.setSaveId(75);
        expectedPlayer.setStats(testStats);
        expectedPlayer.setAccount(testaccount);
        expectedPlayer.setLobby(testlobby);
        testStats.setPlayer(expectedPlayer);


        statsRepository.save(testStats);
        playerRepository.save(expectedPlayer);

        // Call the getAccountByUser method with the test username and password
        Stats resultStats = statsController.getStatsByPlayer(1);

        // Verify that the result is the expected JSON message indicating success
        assertEquals(resultStats, testStats);
    }
}

