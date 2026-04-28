package com.mindteck.datatransferservice.demo_data_in_atlas.repository.service;

import org.springframework.stereotype.Service;

import com.mindteck.datatransferservice.demo_data_in_atlas.models.MetaData;
import com.mindteck.datatransferservice.demo_data_in_atlas.models.PushDataToMongoAtlas;
import com.mindteck.datatransferservice.demo_data_in_atlas.repository.AtlasRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsertDataService {

    private final AtlasRepo atlasRepo;

    public void insertSample() {

        PushDataToMongoAtlas data = new PushDataToMongoAtlas();

        MetaData meta = new MetaData();
        meta.setPatientId("P001");

        data.setMetaData(meta);
        data.setRa(0.13);
        data.setLl(0.22);
        data.setV1(-0.04);

        data.setLead2(data.getLl() - data.getRa());
        data.setOverall_voltage(0.67);

        atlasRepo.save(data);

        System.out.println("Inserted Successfully!");
    }
}
