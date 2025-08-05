package com.example.tag_service.repository;


import com.example.tag_service.model.TagMaster;
import com.example.tag_service.model.TagModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TagMasterRepository extends MongoRepository<TagMaster, String> {
   // List<TagMaster> findBySyllabusIdsContaining(String syllabusId);
}
