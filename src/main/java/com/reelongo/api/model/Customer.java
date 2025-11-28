package com.reelongo.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    private String firstName;
    private String lastName;
    private String email;   // used as document ID
    private String dob;
    private String gender;
    private String phone;

    private Date createdAt;   // <-- stores timestamp
}
