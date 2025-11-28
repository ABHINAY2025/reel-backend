package com.reelongo.api.service;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.WriteResult;
import com.reelongo.api.model.Customer;
import com.reelongo.api.repository.FirestoreRepository;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class CustomerService {

    private final FirestoreRepository firestoreRepo;

    public CustomerService(FirestoreRepository firestoreRepo) {
        this.firestoreRepo = firestoreRepo;
    }

    public String saveCustomer(Customer customer) {
        try {
            // 💡 Add timestamp before saving
            customer.setCreatedAt(new Date());

            ApiFuture<WriteResult> future =
                    firestoreRepo.saveCustomer(customer.getEmail(), customer);

            return future.get().getUpdateTime().toString();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
