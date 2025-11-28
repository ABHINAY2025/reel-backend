package com.reelongo.api.service;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.WriteResult;
import com.reelongo.api.model.Creator;
import com.reelongo.api.repository.FirestoreRepository;
import org.springframework.stereotype.Service;

@Service
public class CreatorService {

    private final FirestoreRepository repo;

    public CreatorService(FirestoreRepository repo) {
        this.repo = repo;
    }

    public String saveCreator(Creator creator) {

        try {
            ApiFuture<WriteResult> future =
                    repo.saveCreator(creator.getEmail(), creator);

            return future.get().getUpdateTime().toString();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

