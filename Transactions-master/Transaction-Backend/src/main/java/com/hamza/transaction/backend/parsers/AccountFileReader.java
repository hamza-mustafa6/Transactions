package com.hamza.transaction.backend.parsers;

import com.hamza.transaction.backend.account.AccountTransactionList;

import java.io.InputStream;

    public interface AccountFileReader {
        AccountTransactionList read(InputStream in) throws Exception;
    }

