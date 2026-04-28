package com.mindteck.datatransferservice.demo_data_in_atlas.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mindteck.datatransferservice.demo_data_in_atlas.repository.service.InsertDataService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/atlas")
public class InsertController {
    private final InsertDataService insertDataService;

    @PostMapping("/insert")
    public ResponseEntity<String> insertData(@RequestParam int times) {
        for (int i = 0; i < times; i++) {
            insertDataService.insertSample();
        }
        return new ResponseEntity<String>("Inserted " + times + " records successfully", HttpStatus.ACCEPTED);
    }
}
