package com.bethree.SchoolWebApp.controller;

import com.bethree.SchoolWebApp.model.ContactModel;
import com.bethree.SchoolWebApp.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import static org.springframework.web.bind.annotation.RequestMethod.POST;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ContactController {


    private final ContactService service;

    @RequestMapping("/contact")
    public String displayContactPage(Model model) {
        model.addAttribute("contact", new ContactModel());
        return "contact.html";
    }



//    @RequestMapping(value = "/saveMsg",method = POST)
//    public ModelAndView saveMessage(@RequestParam String name,
//                                    @RequestParam String mobileNum,
//                                    @RequestParam String email,
//                                    @RequestParam String subject,
//                                    @RequestParam String message){
//        log.info("Name: "+name);
//        log.info("Mobile Number: "+mobileNum);
//        log.info("Email: "+email);
//        log.info("Subject: "+subject);
//        log.info("Message: "+message);
//
//        return new ModelAndView("redirect:/contact");
//    }
//

    @RequestMapping(value = "/saveMsg",method = POST)
    public String saveMessage(@Valid @ModelAttribute("contact") ContactModel contact, Errors errors){
        if (errors.hasErrors()){
         log.error("Contact page failed due to validation cause which is :"+service.toString());
         return "contact";
        }
        service.saveMessageDetails(contact);
        service.setCounter(service.getCounter()+1);
        log.info("the counter of service call is : "+service.getCounter());
        return "redirect:/contact";
    }
}
