package com.hamza.transaction.backend.account;

import com.hamza.transaction.backend.ExceptionHandling.DuplicateAccountException;
import com.hamza.transaction.backend.ExceptionHandling.EmptyFileException;
import com.hamza.transaction.backend.ExceptionHandling.InvalidRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/account")
public class AccountController {
    private final AccountService accountService;

    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<Account> getAccounts(){
        return accountService.getAccounts();
    }

    @PostMapping( consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public void importAccounts(
            @RequestPart("file") MultipartFile file) throws IOException {
        //check if multipart file is empty
        if(file.isEmpty()){
            throw new EmptyFileException("Uploaded file is empty");
        }
        if(!file.isEmpty()) {
             accountService.extractFile(
                    file.getInputStream(),
                    file.getOriginalFilename()
            );
        }
    }

    @PostMapping
    public void registerNewAccount(@RequestBody Account account){

        accountService.addNewAccount(account);

    }

    @DeleteMapping(path = "{accountNumber}")
    public void deleteAccount(@PathVariable("accountNumber") Long accountNumber){
        accountService.deleteAccount(accountNumber);
    }

    @PutMapping(path = "{accountNumber}")
    public void updateAccount(
            @PathVariable("accountNumber") Long accountNumber,
            @RequestParam(required = false) Integer amount){
        accountService.updateAccountByNumber(accountNumber, amount);
    }

}

