import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;
import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import onetomany.Accounts.Account;
import onetomany.Accounts.AccountController;
import onetomany.Accounts.AccountRepository;
import onetomany.AccSettings.SettingsRepository;

@RunWith(SpringRunner.class)
public class TestingAccounts {
    @TestConfiguration
    static class AccountContextConfiguration {
        @Bean
        public AccountController accountController() {
            return new AccountController();
        }

        @Bean
        AccountRepository getAccountRepository() {
            return mock(AccountRepository.class);
        }

        @Bean
        SettingsRepository getSettingsRepository() {
            return mock(SettingsRepository.class);
        }
    }

    @Autowired
    private AccountController accountController;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private SettingsRepository settingsRepository;

    @Test
    public void testGetAllAccounts() {
        List<Account> accounts = new ArrayList<>();
        // Mock the findAll method to return a fixed list of accounts
        when(accountRepository.findAll()).thenReturn(accounts);

        // Mock the save() method to save argument to the list
        when(accountRepository.save((Account)any(Account.class)))
                .thenAnswer(x -> {
                    Account r = x.getArgument(0);
                    accounts.add(r);
                    return null;
                });

        // Print the result of the getAllAccounts method
        System.out.println(accountController.getAllAccounts());
    }
}

