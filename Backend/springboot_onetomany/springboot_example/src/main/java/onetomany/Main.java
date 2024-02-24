package onetomany;

import java.util.Date;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import onetomany.AccSettings.Settings;
import onetomany.AccSettings.SettingsRepository;
import onetomany.Players.Player;
import onetomany.Players.PlayerRepository;
import onetomany.Accounts.Account;
import onetomany.Accounts.AccountRepository;

@SpringBootApplication
class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    // Create 3 accounts with their machines and Players
    @Bean
    CommandLineRunner initAccount(AccountRepository accountRepository, SettingsRepository settingsRepository, PlayerRepository PlayerRepository) {
        return args -> {
            Account account1 = new Account("John", "john@somemail.com", new Date());
            Account account2 = new Account("Jane", "jane@somemail.com", new Date());
            Account account3 = new Account("Justin", "justin@somemail.com", new Date());
            Settings settings1 = new Settings( 2.5, 4, 8, "Lenovo", 300);
            Settings settings2 = new Settings( 4.1, 8, 16, "Hp", 800);
            Settings settings3 = new Settings( 3.5, 32, 32, "Dell", 2300); 
            for(int i=6; i<13; i++)
                PlayerRepository.save(new Player("Apple", (int)Math.pow(1.3, i), Math.pow(1.1, i)*1000, "iPlayer "+i, (int)Math.pow(1.3, i)*100));
            account1.setSettings(settings1);
            account2.setSettings(settings2);
            account3.setSettings(settings3);
            account1.addPlayers(PlayerRepository.findById(1));
            account1.addPlayers(PlayerRepository.findById(2));            
            account1.addPlayers(PlayerRepository.findById(6));
            account2.addPlayers(PlayerRepository.findById(3));
            account2.addPlayers(PlayerRepository.findById(4)); 
            account3.addPlayers(PlayerRepository.findById(5));
            account3.addPlayers(PlayerRepository.findById(7));
            accountRepository.save(account1);
            accountRepository.save(account2);
            accountRepository.save(account3);
        };
    }

}