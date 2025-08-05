package com.service.syllabus_service.feign;


import com.service.syllabus_service.model.TagModel;
import com.service.syllabus_service.model.TagMaster;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name="tag-service", url="http://localhost:8082")
public interface TagClient {
    @GetMapping("/api/tags/syllabus/{id}")
    List<TagModel> getTagsBySyllabus(@PathVariable String id);

    @PostMapping("/api/tags")
    TagModel createTag(@RequestBody TagModel tagModel);

    @PostMapping("/api/tags/master")
    Object createTagMaster(@RequestBody Object tagMaster);

    @DeleteMapping("/api/tags/syllabus/{syllabusId}")
    void deleteTagsBySyllabus(@PathVariable("syllabusId") String syllabusId);

    @GetMapping("/api/tags/master")
    List<TagMaster> getAllTagMasters();
}
