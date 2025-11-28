package com.reelongo.api.service;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.WriteResult;
import com.reelongo.api.model.Booking;
import com.reelongo.api.repository.FirestoreRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class BookingService {

    private final FirestoreRepository firestoreRepo;

    public BookingService(FirestoreRepository firestoreRepo) {
        this.firestoreRepo = firestoreRepo;
    }

    public String createBooking(Booking booking) {
        try {
            booking.setCreatedAt(new Date());

            String documentId = booking.getBookingId();

            ApiFuture<WriteResult> future =
                    firestoreRepo.saveBooking(documentId, booking);

            return future.get().getUpdateTime().toString();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public List<Booking> getBookingsByUser(String userId) {
        return firestoreRepo.getBookingsByUser(userId);
    }

}
