package com.example.tag_service.repository;




import com.example.tag_service.model.TagModel;
import com.mongodb.Tag;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface TagRepository extends MongoRepository<TagModel, String> {
    List<TagModel> findBySyllabusIdsContaining(String syllabusId);
}
