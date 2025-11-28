package com.reelongo.api.service;

import com.reelongo.api.model.ScheduleBooking;
import java.util.List;

public interface ScheduleBookingService {

    ScheduleBooking createScheduledBooking(ScheduleBooking booking) throws Exception;

    ScheduleBooking getScheduledBooking(String bookingId) throws Exception;

    List<ScheduleBooking> getBookingsByUser(String userId) throws Exception;

    List<ScheduleBooking> getAllScheduledBookings() throws Exception;
}
