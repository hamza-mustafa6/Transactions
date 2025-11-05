package com.hamza.transaction.backend.parsers;

import java.util.HashMap;
import java.util.Map;

public class ReaderFactory {

    private static final Map<String, AccountFileReader> readers = new HashMap<>();

    static {
        readers.put("csv", new CSVReader());
        readers.put("xml", new XMLReader());
    }


    public static AccountFileReader getReader(String type){
        return readers.get(type);
    }



}