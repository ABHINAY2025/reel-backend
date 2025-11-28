package com.reelongo.api.service.impl;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import com.reelongo.api.model.ScheduleBooking;
import com.reelongo.api.service.ScheduleBookingService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ScheduleBookingServiceImpl implements ScheduleBookingService {

    private static final String COLLECTION_NAME = "scheduled_bookings";

    private Firestore getDB() {
        return FirestoreClient.getFirestore();
    }

    @Override
    public ScheduleBooking createScheduledBooking(ScheduleBooking booking) throws Exception {
        Firestore db = getDB();

        ApiFuture<WriteResult> future =
                db.collection(COLLECTION_NAME)
                        .document(booking.getBookingId())
                        .set(booking);

        future.get(); // wait for save to complete
        return booking;
    }

    @Override
    public ScheduleBooking getScheduledBooking(String bookingId) throws Exception {
        Firestore db = getDB();

        DocumentSnapshot doc =
                db.collection(COLLECTION_NAME)
                        .document(bookingId)
                        .get()
                        .get();

        if (!doc.exists()) return null;

        return doc.toObject(ScheduleBooking.class);
    }

    @Override
    public List<ScheduleBooking> getBookingsByUser(String userId) throws Exception {
        Firestore db = getDB();

        QuerySnapshot snapshot =
                db.collection(COLLECTION_NAME)
                        .whereEqualTo("userId", userId)
                        .get()
                        .get();

        List<ScheduleBooking> list = new ArrayList<>();

        for (DocumentSnapshot doc : snapshot.getDocuments()) {
            list.add(doc.toObject(ScheduleBooking.class));
        }

        return list;
    }

    @Override
    public List<ScheduleBooking> getAllScheduledBookings() throws Exception {
        Firestore db = getDB();

        QuerySnapshot snapshot =
                db.collection(COLLECTION_NAME)
                        .get()
                        .get();

        List<ScheduleBooking> list = new ArrayList<>();

        for (DocumentSnapshot doc : snapshot.getDocuments()) {
            list.add(doc.toObject(ScheduleBooking.class));
        }

        return list;
    }
}
