package com.hamza.transaction.backend.account;

import ch.qos.logback.classic.util.StatusViaSLF4JLoggerFactory;
import com.hamza.transaction.backend.ExceptionHandling.DuplicateAccountException;
import com.hamza.transaction.backend.ExceptionHandling.InvalidRequestException;
import com.hamza.transaction.backend.parsers.AccountFileReader;
import com.hamza.transaction.backend.parsers.ReaderFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class AccountService {

    private final AccountRepository accountRepository;

    @Autowired

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<Account> getAccounts() {
        return accountRepository.findAll();
    }

    public void addNewAccount(Account account){
        Optional<Account> newAccount = accountRepository.getAccountByAccountNumber(account.getAccountNumber());
        if(newAccount.isPresent()){
            log.error("accountNumber already exists");
            throw new DuplicateAccountException("accountNumber already exists");
        }
        accountRepository.save(account);
        log.info("Accounts: {} ", accountRepository.findAll().toString());

    }


    public void deleteAccount(Long accountNumber) {
        boolean exists = accountRepository.existsById(accountNumber);

        if(!exists) {
            throw new IllegalStateException("account with number: "+ accountNumber + "not found");
        }

        accountRepository.deleteById(accountNumber);
    }

    public void updateAccountByNumber(Long number, Integer amount) {
        boolean exists = accountRepository.existsById(number);
        if(!exists) {
            throw new InvalidRequestException("account with number: "+ number + "not found");
        }

        if(amount <= 0) {
            throw new InvalidRequestException("amount must be greater than 0");
        }

        Optional<Account> account = accountRepository.findById(number);

        account.get().setAmount(amount);
    }

    public void extractFile(InputStream in, String filename) {
        if (in == null) {
            System.out.println("No data stream provided");
        }
        // infer type from filename extension
        String fileType = inferType(filename);
        if (fileType == null) {
            System.out.println("Incorrect file.");
        }

        retrieve(fileType, in);
    }

    private String inferType(String filename) {
        if (filename == null) return null;
        int dot = filename.lastIndexOf('.');
        if (dot < 0) return null;
        String ext = filename.substring(dot + 1).toLowerCase();
        return (ext.equals("csv") || ext.equals("xml")) ? ext : null;
    }

    public void retrieve(String fileType, InputStream in) {
        AccountFileReader reader = ReaderFactory.getReader(fileType);
        if (reader == null) {
            System.out.println("Invalid fileType");
        }
        try {
            AccountTransactionList list =reader.read(in);
            for (Account a : list.getAccounts()) {
                addNewAccount(a);
            }
        } catch (Exception e) {
            System.out.println("Error reading file " + e.getMessage());
        }
    }


}
