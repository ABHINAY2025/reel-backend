package com.reelongo.api.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Creator {

    private String email;
    private String fullName;
    private String phone;
    private String instagram;
    private String portfolio;
    private String gender;
    private String availability;
    private String occupation;
    private String otherRole;     // only if selected
    private String location;

    private java.util.List<String> skills; // checkbox selections

    private String createdAt; // timestamp
}
