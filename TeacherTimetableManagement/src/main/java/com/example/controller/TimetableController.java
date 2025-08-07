package com.example.controller;

import com.example.model.TimetableEntry;
import com.example.service.TimetableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timetable")
public class TimetableController {

    @Autowired
    private TimetableService service;

    @PostMapping
    public ResponseEntity<String> addEntry(@RequestBody TimetableEntry entry) {
        return service.addTimetable(entry);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> editEntry(@PathVariable int id, @RequestBody TimetableEntry entry) {
        return service.editTimetable(id, entry);
    }

    @GetMapping
    public List<TimetableEntry> getAll() {
        return service.getAll();
    }
}