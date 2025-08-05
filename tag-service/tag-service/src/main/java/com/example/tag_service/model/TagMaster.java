package com.example.tag_service.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "tag-master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TagMaster {
    @Id
    private String id;
    private String name;

}
