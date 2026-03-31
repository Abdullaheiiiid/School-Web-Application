package com.bethree.SchoolWebApp.service;

import com.bethree.SchoolWebApp.model.ContactModel;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.RequestScope;

@Slf4j
@Service
@RequestScope
public class ContactService {

    private int counter = 0;

    public ContactService(){
        System.out.println("ContactService Bean is initialized");
    }

    public boolean saveMessageDetails(ContactModel contact){
        boolean isSaved = true;
        log.info(contact.toString());
        return true;
    }

    public int getCounter() {
        return counter;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }
}
