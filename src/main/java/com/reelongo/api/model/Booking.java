package com.reelongo.api.model;

import lombok.Data;
import java.util.Map;

@Data
public class Booking {

    private String bookingId;
    private String userId;           // phone number
    private String userName;
    private String userGender;

    private Map<String, Object> plan;
    private int extraHours;

    private String preferredSong;
    private String shootMode;
    private String shootRequirements;

    private boolean addonExtraReel;
    private boolean addonCustomizedEdit;
    private boolean addonHandLight;

    private double subtotal;
    private double tax;
    private double total;

    private boolean marketingConsent;

    private String detectedAddress;
    private Map<String, Object> address;

    private Map<String, Object> location;

    private String status;
    private Object createdAt;
}
