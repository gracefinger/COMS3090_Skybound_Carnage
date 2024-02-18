package onetoone;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import onetoone.Laptops.Laptop;
import onetoone.Laptops.LaptopRepository;
import onetoone.Users.User;
import onetoone.Users.UserRepository;
import onetoone.Players.Player;
import onetoone.Players.PlayerRepository;
import onetoone.Items.Item;
import onetoone.Items.ItemRepository;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

@SpringBootApplication
class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    // Create 3 users with their machines
    /**
     * 
     * @param userRepository repository for the User entity
     * @param laptopRepository repository for the Laptop entity
     * Creates a commandLine runner to enter dummy data into the database
     * As mentioned in User.java just associating the Laptop object with the User will save it into the database because of the CascadeType
     */
    @Bean
    CommandLineRunner initUser(UserRepository userRepository, LaptopRepository laptopRepository) {
        return args -> {
            User user1 = new User("John", "john@somemail.com");
            User user2 = new User("Jane", "jane@somemail.com");
            User user3 = new User("Justin", "justin@somemail.com");
            Laptop laptop1 = new Laptop( 2.5, 4, 8, "Lenovo", 300);
            Laptop laptop2 = new Laptop( 4.1, 8, 16, "Hp", 800);
            Laptop laptop3 = new Laptop( 3.5, 32, 32, "Dell", 2300);  
            user1.setLaptop(laptop1);
            user2.setLaptop(laptop2);
            user3.setLaptop(laptop3);            
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);



        };
    }

    @Bean
    CommandLineRunner initPlayer(PlayerRepository playerRepository, ItemRepository itemRepository) {
        return args -> {
            Player player1 = new Player("Bradford", "Ten");
            Player player2 = new Player("Grace", "Eleven");
            Player player3 = new Player("Lync", "Twelve");
            Item item1 = new Item( 1, 4, 8, "Axe", 300);
            Item item2 = new Item( 3, 6, 13, "Bow", 250);
            Item item3 = new Item( 2, 7, 14, "Spear", 400);
            player1.setItem(item1);
            player2.setItem(item2);
            player3.setItem(item3);
            playerRepository.save(player1);
            playerRepository.save(player2);
            playerRepository.save(player3);



        };
    }

}
