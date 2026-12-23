package com.factory;

import com.service.BookService;
import com.service.impl.BookServiceImpl;

public class bookFactory {
    public static BookService getBookService(){
        System.out.println("factory setup ...");
        return new BookServiceImpl();
    }
}
