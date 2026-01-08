package com.myproject.service;

import java.util.List;

import com.myproject.dto.FacultyDTO;
import com.myproject.model.Faculty;

public interface FacultyService {
	Faculty saveFaculty(FacultyDTO facultyDTO);
    List<Faculty> getAllFaculties();
    Faculty updateFaculty(Long id, FacultyDTO facultyDTO);
    boolean deleteFaculty(Long id);
}
