package com.mindteck.datatransferservice.demo_data_in_atlas.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.mindteck.datatransferservice.demo_data_in_atlas.models.PushDataToMongoAtlas;

public interface AtlasRepo extends MongoRepository<PushDataToMongoAtlas, String> {

}
