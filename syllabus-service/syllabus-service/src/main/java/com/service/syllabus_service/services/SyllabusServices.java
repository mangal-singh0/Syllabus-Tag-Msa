package com.service.syllabus_service.services;



import com.service.syllabus_service.feign.TagClient;
import com.service.syllabus_service.model.Syllabus;
import com.service.syllabus_service.model.TagModel;
import com.service.syllabus_service.repository.SyllabusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;



import java.util.List;
import java.util.Optional;

@Service
public class SyllabusServices {


    @Autowired
    private SyllabusRepository syllabusRepository;



    @Autowired
    private TagClient tagClient;


    public Syllabus addSyllabus(Syllabus syllabus) {
        Syllabus saved = syllabusRepository.save(syllabus);
        if (syllabus.getTags() != null) {
            for (String tagName : syllabus.getTags()) {
                TagModel tagModel = new TagModel(null, tagName, List.of(saved.getSyllabus_id()));
                tagClient.createTag(tagModel);
            }
        }
        return saved;
    }


    public Optional<Syllabus> updateSyllabus(String id, Syllabus newData) {
        return syllabusRepository.findById(id).map(existing -> {
            existing.setSubject(newData.getSubject());
            existing.setDescription(newData.getDescription());
            existing.setTopics(newData.getTopics());
            existing.setDuration(newData.getDuration());
            existing.setTags(newData.getTags()); // <-- Add this line

            // Sync tags in tag-service
            tagClient.deleteTagsBySyllabus(id); // Remove old tags
            if (newData.getTags() != null) {
                for (String tagName : newData.getTags()) {
                    TagModel tagModel = new TagModel(null, tagName, List.of(id));
                    tagClient.createTag(tagModel);
                }
            }
            return syllabusRepository.save(existing);
        });
    }


    public boolean deleteSyllabus(String id) {
        if (syllabusRepository.existsById(id)) {
            // Delete all tags for this syllabus
            tagClient.deleteTagsBySyllabus(id);
            syllabusRepository.deleteById(id);
            return true;
        }
        return false;
    }


    @Cacheable(value = "syllabus", key = "#id")
    public Optional<Syllabus> getSyllabus(String id) {
        return syllabusRepository.findById(id);
    }


    public List<Syllabus> getAllSyllabi() {
        return syllabusRepository.findAll();
    }

    // Get tags for a syllabus via Feign call
    public List<TagModel> getTags(String syllabusId) {
        return tagClient.getTagsBySyllabus(syllabusId);
    }
}