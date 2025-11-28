package com.reelongo.api.controller;

import com.reelongo.api.model.Creator;
import com.reelongo.api.service.CreatorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/creator")
@CrossOrigin(origins = "*")
public class CreatorController {

    private final CreatorService service;

    public CreatorController(CreatorService service) {
        this.service = service;
    }

    @PostMapping("/apply")
    public String submitCreator(@RequestBody Creator creator) {

        creator.setCreatedAt(java.time.Instant.now().toString());

        String result = service.saveCreator(creator);

        if (result != null) {
            return "Creator application saved at: " + result;
        }
        return "Failed to save application";
    }
}
