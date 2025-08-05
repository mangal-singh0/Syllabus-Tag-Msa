package com.service.syllabus_service.controller;

import com.service.syllabus_service.model.Syllabus;
import com.service.syllabus_service.model.TagModel;
import com.service.syllabus_service.repository.SyllabusRepository;
import com.service.syllabus_service.services.SyllabusServices;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

import com.service.syllabus_service.feign.TagClient;

@RestController
@RequestMapping("/api/syllabus")
@Slf4j
public class SyllabusController {

    @Autowired
    private SyllabusServices syllabusService;

    @Autowired
    private SyllabusRepository syllabusRepository;

    @Autowired
    private TagClient tagClient;

    @PostMapping
    public ResponseEntity<?> addSyllabus(@RequestBody Syllabus syllabus) {
        try {
            log.info("add syllabus is called...................................................");
            Syllabus saved = syllabusService.addSyllabus(syllabus);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            log.error("Error adding syllabus: ", e);
            return ResponseEntity.status(500).body("Something went wrong while adding syllabus");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateSyllabus(@PathVariable String id, @RequestBody Syllabus updatedSyllabus) {
        try {
            Optional<Syllabus> optional = syllabusService.updateSyllabus(id, updatedSyllabus);
            if (optional.isPresent()) {
                return ResponseEntity.ok(optional.get());
            } else {
                return ResponseEntity.status(404).body("Syllabus not found with ID: " + id);
            }
        } catch (Exception e) {
            log.error("Error updating syllabus: ", e);
            return ResponseEntity.status(500).body("Something went wrong while updating syllabus");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSyllabus(@PathVariable String id) {
        try {
            boolean deleted = syllabusService.deleteSyllabus(id);
            if (deleted) {
                log.info("delete syllabus is called...................................................");
                return ResponseEntity.ok("Syllabus deleted successfully");
            } else {
                return ResponseEntity.status(404).body("Syllabus not found with ID: " + id);
            }
        } catch (Exception e) {
            log.error("Error deleting syllabus: ", e);
            return ResponseEntity.status(500).body("Something went wrong while deleting syllabus");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSyllabus(@PathVariable String id) {
        try {
            Optional<Syllabus> syllabus = syllabusRepository.findById(id);
            if (syllabus.isPresent()) {
                return ResponseEntity.ok(syllabus.get());
            } else {
                return ResponseEntity.status(404).body("Syllabus not found with ID: " + id);
            }
        } catch (Exception e) {
            log.error("Error fetching syllabus: ", e);
            return ResponseEntity.status(500).body("Something went wrong while fetching syllabus");
        }
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        try {
            List<Syllabus> list = syllabusRepository.findAll();
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            log.error("Error fetching all syllabi: ", e);
            return ResponseEntity.status(500).body("Something went wrong while fetching all syllabi");
        }
    }

    @GetMapping("/{id}/tags")
    public ResponseEntity<?> getTagsForSyllabus(@PathVariable String id) {
        try {
            List<TagModel> tags = syllabusService.getTags(id);
            return ResponseEntity.ok(tags);
        } catch (Exception e) {
            log.error("Error fetching tags for syllabus: ", e);
            return ResponseEntity.status(500).body("Something went wrong while fetching tags");
        }
    }

    @PostMapping("/tags/master")
    public ResponseEntity<?> addTagMaster(@RequestBody Map<String, String> payload) {
        try {
            String tagName = payload.get("name");
            Map<String, Object> tagMaster = new HashMap<>();
            tagMaster.put("name", tagName);
            Object created = tagClient.createTagMaster(tagMaster);
            return ResponseEntity.ok(created);
        } catch (Exception e) {
            log.error("Error adding tag master: ", e);
            return ResponseEntity.status(500).body("Something went wrong while adding tag master");
        }
    }

    @GetMapping("/tags/master")
    public ResponseEntity<?> getAllTagMasters() {
        try {
            List<com.service.syllabus_service.model.TagMaster> tags = tagClient.getAllTagMasters();
            return ResponseEntity.ok(tags);
        } catch (Exception e) {
            log.error("Error fetching tag masters: ", e);
            return ResponseEntity.status(500).body("Something went wrong while fetching tag masters");
        }
    }
}
