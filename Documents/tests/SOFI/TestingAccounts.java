import onetomany.AccSettings.Settings;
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
    @Test
    public void testCreateAccount() {
        // Mock the AccountRepository to return null when checking for an existing account
        when(accountRepository.findByUsername(anyString())).thenReturn(null);
        when(accountRepository.findByEmailId(anyString())).thenReturn(null);

        // Mock the SettingsRepository to return a new Settings object
        Settings settings = new Settings();
        when(settingsRepository.save(any(Settings.class))).thenReturn(settings);

        // Create a new Account object
        Account newAccount = new Account();
        newAccount.setUsername("testUser");
        newAccount.setEmailId("test@example.com");
        // Set other necessary fields as needed

        // Call the createAccount method
        String result = accountController.createAccount(newAccount);

        // Verify that the result is not null (indicating a successful creation)
        assertNotNull(result);
        // Optionally, verify other aspects of the created account
    }
    @Test
    public void testUpdateAccount() {
        // Mock the AccountRepository to return an existing account
        Account existingAccount = new Account();
        existingAccount.setId(1);
        existingAccount.setUsername("oldUsername");
        // Set other necessary fields as needed
        when(accountRepository.findById(anyInt())).thenReturn(existingAccount);

        // Create a new Account object with updated fields
        Account updatedAccount = new Account();
        updatedAccount.setUsername("newUsername");
        // Set other necessary fields as needed

        // Call the updateAccount method
        Account result = accountController.updateAccount(1, updatedAccount);

        // Verify that the result is not null and the username has been updated
        assertNotNull(result);
        assertEquals("newUsername", result.getUsername());
        // Optionally, verify other aspects of the updated account
    }
    @Test
    public void testGetAccountByUser() {
        // Mock the AccountRepository to return a specific account when searching by username and password
        Account expectedAccount = new Account();
        expectedAccount.setId(1);
        expectedAccount.setUsername("testUser");
        expectedAccount.setPassword("testPassword");
        expectedAccount.setIfActive(true);
        when(accountRepository.findByUsername(eq("testUser"))).thenReturn(expectedAccount);
        when(accountRepository.findByPassword(eq("testPassword"))).thenReturn(expectedAccount);

        // Call the getAccountByUser method with the test username and password
        String result = accountController.getAccountByUser("testUser", "testPassword");

        // Verify that the result is the expected JSON message indicating success
        assertEquals("{\"message\":\"1\"}", result);
    }
}

