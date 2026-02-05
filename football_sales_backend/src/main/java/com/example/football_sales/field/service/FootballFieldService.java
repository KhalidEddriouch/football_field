package com.example.football_sales.field.service;

import com.example.football_sales.common.exception.BusinessException;
import com.example.football_sales.field.entity.FootballField;
import com.example.football_sales.field.repository.FootballFieldRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FootballFieldService {

    private final FootballFieldRepository footballFieldRepository;

    public FootballField create(FootballField field) {
        return footballFieldRepository.save(field);
    }

    public List<FootballField> getAll() {
        return footballFieldRepository.findAll();
    }

    public FootballField getById(Long id) {
        return footballFieldRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Football field not found"));
    }

    public FootballField update(Long id, FootballField updatedField) {
        FootballField existing = getById(id);

        existing.setName(updatedField.getName());
        existing.setDescription(updatedField.getDescription());
        existing.setImageUrl(updatedField.getImageUrl());
        existing.setLatitude(updatedField.getLatitude());
        existing.setLongitude(updatedField.getLongitude());
        existing.setOpenTime(updatedField.getOpenTime());
        existing.setCloseTime(updatedField.getCloseTime());

        return footballFieldRepository.save(existing);
    }

    public void delete(Long id) {
        FootballField field = getById(id);
        footballFieldRepository.delete(field);
    }
}
