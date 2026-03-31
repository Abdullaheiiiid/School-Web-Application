package com.bethree.SchoolWebApp.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ContactModel {

    @NotBlank(message = "Please enter your name!")
    @Size(min=3,message = "Name is not valid, Please enter a real name!")
    private String name;

    @NotBlank(message = "Please enter your number!")
    @Pattern(regexp = "^$|[0-9]{10}",message = "Number is not valid, Please enter a valid number!")
    private String mobileNum;

    @NotBlank(message = "Please enter your Email!")
    @Email(message = "Email is not valid, Please enter a valid email")
    private String email;

    @NotBlank(message = "Please enter subject name!")
    @Size(min=5, message = "Subject is not valid, Please enter a valid Subject")
    private String subject;

    @NotBlank(message = "Please enter your message!")
    @Size(min=2, message = "Message is not valid, Please enter a valid Message")
    private String message;

}
