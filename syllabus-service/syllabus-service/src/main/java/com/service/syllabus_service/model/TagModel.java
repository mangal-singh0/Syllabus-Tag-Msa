package com.service.syllabus_service.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TagModel {
    private String id;
    private String name;
    private List<String> syllabusIds;
}