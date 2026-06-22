package com.example.demo.model;

import com.example.demo.enums.SampleEnum;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class SampleEntity {
    @Id
    private Long id;
    private SampleEnum sampleEnum;
}
