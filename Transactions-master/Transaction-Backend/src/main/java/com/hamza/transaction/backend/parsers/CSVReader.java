package com.hamza.transaction.backend.parsers;

import com.hamza.transaction.backend.account.Account;
import com.hamza.transaction.backend.account.AccountTransactionList;
import com.hamza.transaction.backend.account.Currency;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class CSVReader implements AccountFileReader{

    public AccountTransactionList read(InputStream in) throws Exception {
        AccountTransactionList listObject = new AccountTransactionList();

        try(BufferedReader lineReader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))){
            String line;
            while( (line = lineReader.readLine()) != null) {

                try {
                    String[] elements = line.split(",");
                    String accountNumber = elements[0];
                    double amount = Double.parseDouble(elements[1]);
                    Currency currency = Currency.valueOf(elements[2]);
                    String transactionDate = elements[3];
                    listObject.getAccounts().add(new Account(accountNumber, amount, currency, transactionDate));
                } catch (RuntimeException e){
                    System.out.println("Error extracting elements");
                }
            }
        }
        catch (IOException e) {
            System.out.println("Cannot find file");
        }

        return listObject;
    }
}