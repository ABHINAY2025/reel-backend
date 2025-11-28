package com.reelongo.api.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleBooking {

    private String bookingId;
    private String userId;

    private String userName;
    private String userGender;

    private Object plan;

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
    private Object address;

    private Object location;

    // NEW FIELDS FOR SCHEDULE
    private String scheduledDate;        // e.g. "2025-10-12T00:00:00.000Z"
    private String scheduledTime;        // e.g. "10:00 AM"
    private String scheduledTimestamp;   // Combined date+time ISO

    private String createdAt;
    private String status;               // always "scheduled"
}
