package com.example.football_sales.field.controller;

import com.example.football_sales.field.entity.FootballField;
import com.example.football_sales.field.service.FootballFieldService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fields")
@RequiredArgsConstructor
public class FootballFieldController {

    private final FootballFieldService footballFieldService;

    @PostMapping
    public ResponseEntity<FootballField> create(
            @Valid @RequestBody FootballField field
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(footballFieldService.create(field));
    }

    @GetMapping
    public List<FootballField> getAll() {
        return footballFieldService.getAll();
    }

    @GetMapping("/{id}")
    public FootballField getById(@PathVariable Long id) {
        return footballFieldService.getById(id);
    }

    @PutMapping("/{id}")
    public FootballField update(
            @PathVariable Long id,
            @Valid @RequestBody FootballField field
    ) {
        return footballFieldService.update(id, field);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        footballFieldService.delete(id);
    }
}
