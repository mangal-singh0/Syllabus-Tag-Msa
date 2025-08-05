package com.example.tag_service.controller;

import com.example.tag_service.model.TagMaster;
import com.example.tag_service.model.TagModel;
import com.example.tag_service.services.TagServices;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tags")
@Slf4j
public class TagController {

    @Autowired
    private TagServices tagService;



    @PostMapping
    public ResponseEntity<?> createTag(@RequestBody TagModel tag) {
        try {
            TagModel created = tagService.createTag(tag);
            return ResponseEntity.ok(created);
        } catch (Exception e) {
            log.error("Error creating tag", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating tag");
        }
    }

    @PostMapping("/master")
    public ResponseEntity<?> createTagMaster(@RequestBody TagMaster tag) {
        try {
            TagMaster created = tagService.createTagMaster(tag);
            return ResponseEntity.ok(created);
        } catch (Exception e) {
            log.error("Error creating tag", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating tag");
        }
    }


    @GetMapping
    public ResponseEntity<?> getAllTags() {
        try {
            List<TagModel> tags = tagService.getAllTags();
            return ResponseEntity.ok(tags);
        } catch (Exception e) {
            log.error("Error fetching all tags", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching tags");
        }
    }

    @GetMapping("/master")
    public ResponseEntity<?> getAllTagMasters() {
        try {
            List<TagMaster> tags = tagService.getAllTagMasters();
            return ResponseEntity.ok(tags);
        } catch (Exception e) {
            log.error("Error fetching all tag masters", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching tag masters");
        }
    }


    @GetMapping("/syllabus/{id}")
    public ResponseEntity<?> getTagsBySyllabus(@PathVariable String id) {
        try {
            List<TagModel> tags = tagService.findTagsBySyllabusId(id);
            return ResponseEntity.ok(tags);
        } catch (Exception e) {
            log.error("Error fetching tags for syllabus", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching tags for syllabus");
        }
    }


    @PutMapping("/{tagId}/add-syllabus/{syllabusId}")
    public ResponseEntity<?> addSyllabusToTag(@PathVariable String tagId, @PathVariable String syllabusId) {
        try {
            Optional<TagModel> updated = tagService.addSyllabusToTag(tagId, syllabusId);
            if (updated.isPresent()) {
                return ResponseEntity.ok(updated.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tag not found");
            }
        } catch (Exception e) {
            log.error("Error adding syllabus to tag", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error adding syllabus to tag");
        }
    }



    @PutMapping("/{tagId}/remove-syllabus/{syllabusId}")
    public ResponseEntity<?> removeSyllabusFromTag(@PathVariable String tagId, @PathVariable String syllabusId) {
        try {
            Optional<TagModel> updated = tagService.removeSyllabusFromTag(tagId, syllabusId);
            if (updated.isPresent()) {
                return ResponseEntity.ok(updated.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tag not found");
            }
        } catch (Exception e) {
            log.error("Error removing syllabus from tag", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error removing syllabus from tag");
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTag(@PathVariable String id) {
        try {
            boolean deleted = tagService.deleteTag(id);
            if (deleted) {
                return ResponseEntity.ok("Tag deleted successfully");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tag not found");
            }
        } catch (Exception e) {
            log.error("Error deleting tag", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting tag");
        }
    }

    @DeleteMapping("/syllabus/{syllabusId}")
    public ResponseEntity<?> deleteTagsBySyllabus(@PathVariable String syllabusId) {
        try {
            List<TagModel> tags = tagService.findTagsBySyllabusId(syllabusId);
            for (TagModel tag : tags) {
                tagService.deleteTag(tag.getId());
            }
            return ResponseEntity.ok("Tags deleted for syllabus " + syllabusId);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting tags for syllabus");
        }
    }
}
