package com.bethree.SchoolWebApp.controller;

import com.bethree.SchoolWebApp.model.HolidayModel;
import com.bethree.SchoolWebApp.service.HolidayService;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class HolidayController {

    public final HolidayService service;

    @RequestMapping(value = "/holidays/{display}")
    public String displayHolidaysPage(@PathVariable String display, Model model){
        if(display != null && display.equals("all")){
            model.addAttribute("federal",true);
            model.addAttribute("festival",true);
        } else if (display != null && display.equals("federal")) {
            model.addAttribute("federal",true);
        } else if (display != null && display.equals("festival")) {
            model.addAttribute("festival",true);
        }

        HolidayModel.Type[] types = HolidayModel.Type.values();
        for (HolidayModel.Type type:types){
            model.addAttribute(type.toString(),service.getHolidays(type));
        }
        return "holidays.html";
    }
}
