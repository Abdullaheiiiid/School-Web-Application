package com.bethree.SchoolWebApp.model;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HolidayModel {
    public enum Type{
        FESTIVAL,FEDERAL
    }

    private String day;
    private String reason;
    private Type type;

}
