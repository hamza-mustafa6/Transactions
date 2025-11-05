package com.hamza.transaction.backend.parsers;


import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.hamza.transaction.backend.account.AccountTransactionList;

import java.io.File;
import java.io.InputStream;

public class XMLReader implements AccountFileReader {


    public AccountTransactionList read(InputStream in) throws Exception {
        var mapper = new XmlMapper();
        return mapper.readValue(in, AccountTransactionList.class);
    }

}