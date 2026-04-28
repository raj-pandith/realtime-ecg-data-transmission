package com.mindteck.datatransferservice.service;

import java.security.Key;
import java.util.List;

import org.bson.Document;
import org.bson.conversions.Bson;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.mindteck.datatransferservice.model.RawEcgDataModel;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Filters;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EcgChangeStreamService {

    private final MongoTemplate mongoTemplate;

    @PostConstruct
    public void listenToChanges() {

        MongoCollection<Document> collection = mongoTemplate.getDb().getCollection("ecg_signals");

        new Thread(() -> {

            List<Bson> pipeline = List.of(
                    Aggregates.match(
                            Filters.eq("operationType", "insert")));

            collection.watch(pipeline).forEach(event -> {
                Document ecg_signal = event.getFullDocument();
                System.out.println(ecg_signal);

                Document meta = ecg_signal.get("metaData", Document.class);
                String patientId = meta.getString("patientId");

                Double v1 = ecg_signal.getDouble("V1");
                Double ra = ecg_signal.getDouble("RA");
                Double ll = ecg_signal.getDouble("LL");

                Double overall_voltage = ecg_signal.getDouble("overall_voltage");
                Double lead2 = ecg_signal.getDouble("lead2");
                Double sample_time = ecg_signal.getDouble("sample_time");

                RawEcgDataModel rawDataFromMongoAtlas = new RawEcgDataModel();

                if (patientId != null) {
                    rawDataFromMongoAtlas.setPatientId(patientId);
                }

                if (v1 != null) {
                    rawDataFromMongoAtlas.setV1(v1);

                }
                if (ra != null) {
                    rawDataFromMongoAtlas.setRa(ra);
                }
                if (ll != null) {
                    rawDataFromMongoAtlas.setLl(ll);
                }
                if (overall_voltage != null) {
                    rawDataFromMongoAtlas.setOverall_voltage(overall_voltage);
                }

                if (lead2 != null) {
                    rawDataFromMongoAtlas.setLead2(lead2);
                }
                if (sample_time != null) {
                    rawDataFromMongoAtlas.setSample_time(sample_time);
                }

                // System.out.println("v1 : " + v1 + ", RA : " + ra + ", LL : " + ll);

                System.out.println(rawDataFromMongoAtlas);

            });

        }).start();
    }
}