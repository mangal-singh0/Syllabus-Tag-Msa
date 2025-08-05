package com.example.tag_service.services;

import com.example.tag_service.model.TagMaster;
import com.example.tag_service.model.TagModel;
import com.example.tag_service.repository.TagMasterRepository;
import com.example.tag_service.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class TagServices {

    @Autowired
    private TagRepository tagRepo;
    @Autowired
    private TagMasterRepository tagMasterRepository;


    public TagModel createTag(TagModel tag) {
        try {
            return tagRepo.save(tag);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create tag", e);
        }
    }

    public TagMaster createTagMaster(TagMaster tag) {
        try {
            return tagMasterRepository.save(tag);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create tag", e);
        }
    }

    public List<TagModel> getAllTags() {
        try {
            return tagRepo.findAll();
        } catch (Exception e) {

            return Collections.emptyList();
        }
    }

    public Optional<TagModel> addSyllabusToTag(String tagId, String syllabusId) {
        try {
            return tagRepo.findById(tagId).map(tag -> {
                if (!tag.getSyllabusIds().contains(syllabusId)) {
                    tag.getSyllabusIds().add(syllabusId);
                    tagRepo.save(tag);
                }
                return tag;
            });
        } catch (Exception e) {
            throw new RuntimeException("Failed to add syllabus to tag", e);
        }
    }

    public Optional<TagModel> removeSyllabusFromTag(String tagId, String syllabusId) {
        try {
            return tagRepo.findById(tagId).map(tag -> {
                tag.getSyllabusIds().remove(syllabusId);
                return tagRepo.save(tag);
            });
        } catch (Exception e) {
            throw new RuntimeException("Failed to remove syllabus from tag", e);
        }
    }

    public List<TagModel> findTagsBySyllabusId(String syllabusId) {
        try {
            return tagRepo.findBySyllabusIdsContaining(syllabusId);
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public boolean deleteTag(String id) {
        try {
            Optional<TagModel> tag = tagRepo.findById(id);
            if (tag.isPresent()) {
                tagRepo.deleteById(id);
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to delete tag", e);
        }
    }

    public List<TagMaster> getAllTagMasters() {
        try {
            return tagMasterRepository.findAll();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}
