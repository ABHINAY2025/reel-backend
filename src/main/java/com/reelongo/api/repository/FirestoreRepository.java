package com.reelongo.api.repository;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import com.reelongo.api.model.Booking;
import com.reelongo.api.model.Creator;
import com.reelongo.api.model.Customer;
import com.reelongo.api.model.ScheduleBooking;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@Repository
public class FirestoreRepository {

    private final Firestore firestore;

    public FirestoreRepository(Firestore firestore) {
        this.firestore = firestore;
    }

    // ---------- GENERIC SAVE ----------
    public void save(String collection, String documentId, Object data)
            throws ExecutionException, InterruptedException {

        ApiFuture<WriteResult> future = firestore
                .collection(collection)
                .document(documentId)
                .set(data);

        future.get();
    }

    // ---------- GET SINGLE DOCUMENT ----------
    public DocumentSnapshot get(String collection, String documentId)
            throws ExecutionException, InterruptedException {

        ApiFuture<DocumentSnapshot> future =
                firestore.collection(collection).document(documentId).get();

        return future.get();
    }

    // ---------- GET ALL ----------
    public QuerySnapshot getAll(String collection)
            throws ExecutionException, InterruptedException {

        ApiFuture<QuerySnapshot> future = firestore.collection(collection).get();
        return future.get();
    }

    // ---------- QUERY ----------
    public QuerySnapshot query(String collection, String field, String value)
            throws ExecutionException, InterruptedException {

        ApiFuture<QuerySnapshot> future = firestore.collection(collection)
                .whereEqualTo(field, value)
                .get();

        return future.get();
    }

    // ---------- UPDATE ----------
    public void update(String collection, String documentId, Map<String, Object> fields)
            throws ExecutionException, InterruptedException {

        ApiFuture<WriteResult> future = firestore
                .collection(collection)
                .document(documentId)
                .update(fields);

        future.get();
    }

    // ---------- SAVE CUSTOMER ----------
    public ApiFuture<WriteResult> saveCustomer(String email, Customer customer) {
        return firestore.collection("customers").document(email).set(customer);
    }

    // ---------- SAVE CREATOR ----------
    public ApiFuture<WriteResult> saveCreator(String email, Creator creator) {
        return firestore
                .collection("creator_applications")
                .document(email)
                .set(creator);
    }

    // ---------- SAVE NORMAL BOOKING ----------
    public ApiFuture<WriteResult> saveBooking(String bookingId, Booking booking) {
        Firestore db = FirestoreClient.getFirestore();
        return db.collection("bookings")
                .document(bookingId)
                .set(booking);
    }

    // ---------- GET BOOKINGS BY USER ----------
    public List<Booking> getBookingsByUser(String userId) {
        List<Booking> bookings = new ArrayList<>();

        try {
            ApiFuture<QuerySnapshot> future = firestore.collection("bookings")
                    .whereEqualTo("userId", userId)
                    .orderBy("createdAt", Query.Direction.DESCENDING)
                    .get();

            List<QueryDocumentSnapshot> docs = future.get().getDocuments();
            for (QueryDocumentSnapshot doc : docs) {
                bookings.add(doc.toObject(Booking.class));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bookings;
    }

    // ================================================================
    // 🔥 NEW: SCHEDULED BOOKINGS
    // ================================================================

    // ---------- SAVE SCHEDULED BOOKING ----------
    public ApiFuture<WriteResult> saveScheduledBooking(String bookingId, ScheduleBooking booking) {
        return firestore.collection("scheduled_bookings")
                .document(bookingId)
                .set(booking);
    }

    // ---------- GET SINGLE SCHEDULED BOOKING ----------
    public ScheduleBooking getScheduledBooking(String bookingId) {
        try {
            DocumentSnapshot doc = firestore
                    .collection("scheduled_bookings")
                    .document(bookingId)
                    .get()
                    .get();

            return doc.exists() ? doc.toObject(ScheduleBooking.class) : null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ---------- GET ALL SCHEDULED BOOKINGS ----------
    public List<ScheduleBooking> getAllScheduledBookings() {
        List<ScheduleBooking> list = new ArrayList<>();

        try {
            ApiFuture<QuerySnapshot> future =
                    firestore.collection("scheduled_bookings")
                            .orderBy("scheduledTimestamp", Query.Direction.ASCENDING)
                            .get();

            List<QueryDocumentSnapshot> docs = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : docs) {
                list.add(doc.toObject(ScheduleBooking.class));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ---------- GET USER'S SCHEDULED BOOKINGS ----------
    public List<ScheduleBooking> getScheduledBookingsByUser(String userId) {
        List<ScheduleBooking> list = new ArrayList<>();

        try {
            ApiFuture<QuerySnapshot> future = firestore
                    .collection("scheduled_bookings")
                    .whereEqualTo("userId", userId)
                    .orderBy("scheduledTimestamp", Query.Direction.ASCENDING)
                    .get();

            List<QueryDocumentSnapshot> docs = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : docs) {
                list.add(doc.toObject(ScheduleBooking.class));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
