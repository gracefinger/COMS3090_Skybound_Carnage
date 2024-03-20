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
import onetomany.Stats.Stats;
import onetomany.Stats.StatsRepository;

@SpringBootApplication
class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    // Create 3 accounts with their machines and Players
//    @Bean
//    CommandLineRunner initAccount(AccountRepository accountRepository, SettingsRepository settingsRepository, PlayerRepository PlayerRepository, StatsRepository StatsRepository) {
//        return args -> {
//            Account account1 = new Account("John", "john@somemail.com", "Bomb123");
//            Account account2 = new Account("Jane", "jane@somemail.com", "Passwrd");
//            Account account3 = new Account("Justin", "justin@somemail.com", "MaryAnn");
//            Settings settings1 = new Settings( 2.5, true, 8.3, false, 30.1, true);
//            Settings settings2 = new Settings( 4.1, false, 16.0, true, 11.7, true);
//            Settings settings3 = new Settings( 10.0, false, 15.4, false, 15.3, false);
//            for(int i=6; i<13; i++){
//                PlayerRepository.save(new Player(3, 100.0, 37.0, 2, 3, 4+i, true, 0+i));
//                StatsRepository.save(new Stats(30.00, 3+i, 53.2+i, i, 11+i,1+i,4+i));
//                PlayerRepository.findById(i-5).setStats(StatsRepository.findById(i-5));}
//            account1.setSettings(settings1);
//            account2.setSettings(settings2);
//            account3.setSettings(settings3);
//            account1.addPlayers(PlayerRepository.findById(1));
//            account1.addPlayers(PlayerRepository.findById(2));
//            account1.addPlayers(PlayerRepository.findById(6));
//            account2.addPlayers(PlayerRepository.findById(3));
//            account2.addPlayers(PlayerRepository.findById(4));
//            account3.addPlayers(PlayerRepository.findById(5));
//            account3.addPlayers(PlayerRepository.findById(7));
//            accountRepository.save(account1);
//            accountRepository.save(account2);
//            accountRepository.save(account3);
//        };
//    }

}