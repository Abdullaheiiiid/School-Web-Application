package com.bethree.SchoolWebApp.service;

import com.bethree.SchoolWebApp.model.HolidayModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HolidayService {


    public List<HolidayModel> getHolidays(HolidayModel.Type type){
        ArrayList<HolidayModel> holidays = new ArrayList<>();
        holidays.add(new HolidayModel(" Jan 1 ","New Year's Day", HolidayModel.Type.FESTIVAL));
        holidays.add(new HolidayModel(" Oct 31 ","Halloween", HolidayModel.Type.FESTIVAL));
        holidays.add(new HolidayModel(" Nov 24 ","Thanksgiving Day", HolidayModel.Type.FESTIVAL));
        holidays.add(new HolidayModel(" Dec 25 ","Christmas", HolidayModel.Type.FESTIVAL));
        holidays.add(new HolidayModel(" Jan 17 ","Martin Luther King Jr. Day", HolidayModel.Type.FEDERAL));
        holidays.add(new HolidayModel(" July 4 ","Independence Day", HolidayModel.Type.FEDERAL));
        holidays.add(new HolidayModel(" Sep 5 ","Labor Day", HolidayModel.Type.FEDERAL));
        holidays.add(new HolidayModel(" Nov 11 ","Veterans Day", HolidayModel.Type.FEDERAL));
        return holidays.stream().filter(holiday->holiday.getType().equals(type)).collect(Collectors.toList());
    }
}
