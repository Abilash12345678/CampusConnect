package com.myproject.controller;

import com.myproject.dto.FacultyDTO;
import com.myproject.model.Faculty;
import com.myproject.service.FacultyService;
import com.myproject.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/faculty")
public class FacultyController {

    @Autowired
    private FacultyService facultyService;

    @PostMapping("/save")
    public Map<String, Object> saveFaculty(@RequestBody FacultyDTO dto) {
        Faculty f = facultyService.saveFaculty(dto);
        return ResponseUtil.frameResponse("Faculty saved successfully", HttpStatus.CREATED, f);
    }

    @GetMapping("/all")
    public Map<String, Object> getAllFaculties() {
        List<Faculty> list = facultyService.getAllFaculties();
        return ResponseUtil.frameResponse("All faculties fetched", HttpStatus.OK, list);
    }

    @PutMapping("/update/{id}")
    public Map<String, Object> updateFaculty(@PathVariable Long id, @RequestBody FacultyDTO dto) {
        Faculty updated = facultyService.updateFaculty(id, dto);
        if (updated != null) {
            return ResponseUtil.frameResponse("Faculty updated successfully", HttpStatus.OK, updated);
        } else {
            return ResponseUtil.frameResponse("Faculty not found", HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteFaculty(@PathVariable Long id) {
        boolean deleted = facultyService.deleteFaculty(id);
        if (deleted) {
            return ResponseUtil.frameResponse("Faculty deleted successfully", HttpStatus.OK);
        } else {
            return ResponseUtil.frameResponse("Faculty not found", HttpStatus.NOT_FOUND);
        }
    }
}
