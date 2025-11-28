package com.reelongo.api.model;

import lombok.Data;
import java.util.Date;
import java.util.List;

@Data
public class Application {

    private String name;
    private String email;
    private String phone;

    private String instagram;
    private String portfolio;

    private List<String> skills;
    private String availability;
    private String occupation;

    private String status; // pending | approved | rejected
    private Date createdAt;
}
