package com.example.demo.repository;

import com.example.demo.enums.SampleEnum;
import com.example.demo.model.SampleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SampleRepository extends JpaRepository<SampleEntity, Long> {
    List<SampleEntity> findBySampleEnumIn(List<SampleEnum> enums);
}
