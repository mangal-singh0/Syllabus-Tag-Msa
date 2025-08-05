package com.service.syllabus_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "syllabus")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Syllabus {
    @Id
    private String syllabus_id;
    private String subject;
    private String description;
    private List<String> topics;
    private String duration;
    private List<String> tags;
}
