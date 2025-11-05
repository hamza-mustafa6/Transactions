package com.hamza.transaction.backend.account;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import java.util.ArrayList;
import java.util.List;

public class AccountTransactionList {

    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "AccountTransaction")
    public List<Account> transactions = new ArrayList<Account>();


    public List<Account> getAccounts() {
        return transactions;
    }
}