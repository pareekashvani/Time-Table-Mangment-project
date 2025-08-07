package com.example.service;

import com.example.model.TimetableEntry;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TimetableService {

    private final List<TimetableEntry> entries = new ArrayList<>();
    private int counter = 1;

    public ResponseEntity<String> addTimetable(TimetableEntry entry) {
        if (!isValid(entry)) return ResponseEntity.badRequest().body("❌ Invalid timetable entry");
        for (TimetableEntry e : entries) {
            if (e.day.equals(entry.day) && e.period == entry.period) {
                if (e.gradeId == entry.gradeId && e.section.equals(entry.section) && e.subject.equals(entry.subject)) {
                    return ResponseEntity.badRequest().body("❌ Slot already filled");
                }
                if (e.teacherId == entry.teacherId) {
                    return ResponseEntity.badRequest().body("❌ Teacher already has a class at that time");
                }
            }
        }
        entry.id = counter++;
        entries.add(entry);
        return ResponseEntity.ok("✅ Timetable added");
    }

    public ResponseEntity<String> editTimetable(int id, TimetableEntry updated) {
        for (TimetableEntry e : entries) {
            if (e.id == id) {
                entries.remove(e);
                updated.id = id;
                return addTimetable(updated);
            }
        }
        return ResponseEntity.badRequest().body("❌ Entry not found");
    }

    public List<TimetableEntry> getAll() {
        return entries;
    }

    private boolean isValid(TimetableEntry entry) {
        List<String> validDays = Arrays.asList("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday");
        return validDays.contains(entry.day) && entry.period >= 1 && entry.period <= 8;
    }
}