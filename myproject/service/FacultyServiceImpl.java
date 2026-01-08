package com.myproject.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myproject.dto.FacultyDTO;
import com.myproject.model.Faculty;
import com.myproject.repository.FacultyRepository;
@Service
public class FacultyServiceImpl implements FacultyService {

    @Autowired
    private FacultyRepository facultyRepository;

    @Override
    public Faculty saveFaculty(FacultyDTO dto) {
        Faculty f = new Faculty();
        f.setName(dto.getName());
        f.setDepartment(dto.getDepartment());
        f.setSubject(dto.getSubject());
        f.setContact(dto.getContact());
        return facultyRepository.save(f);
    }

    @Override
    public List<Faculty> getAllFaculties() {
        return facultyRepository.findAll();
    }

    @Override
    public Faculty updateFaculty(Long id, FacultyDTO dto) {
        return facultyRepository.findById(id).map(faculty -> {
            faculty.setName(dto.getName());
            faculty.setDepartment(dto.getDepartment());
            faculty.setSubject(dto.getSubject());
            faculty.setContact(dto.getContact());
            return facultyRepository.save(faculty);
        }).orElse(null);
    }

    @Override
    public boolean deleteFaculty(Long id) {
        if (facultyRepository.existsById(id)) {
            facultyRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

















































