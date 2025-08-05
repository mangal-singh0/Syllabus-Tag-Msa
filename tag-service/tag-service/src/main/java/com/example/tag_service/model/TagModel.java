package com.example.tag_service.model;



import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "syllabus_tag_mapping")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TagModel {
    @Id
    private String id;

    private String name;
    private List<String> syllabusIds;
}
