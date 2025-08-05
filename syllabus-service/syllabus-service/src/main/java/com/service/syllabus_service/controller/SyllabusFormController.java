package com.service.syllabus_service.controller;

import com.service.syllabus_service.model.Syllabus;
import com.service.syllabus_service.services.SyllabusServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SyllabusFormController {



        @Autowired
        private SyllabusServices syllabusService;

        @PostMapping("/add-syllabus")
        public String addSyllabus(@ModelAttribute Syllabus syllabus, Model model) {
            try {
                syllabusService.addSyllabus(syllabus);
                model.addAttribute("message", "Syllabus added successfully!");
            } catch (Exception e) {
                model.addAttribute("error", "Error adding syllabus");
            }
            return "add-syllabus-form"; // Return view directly, no redirect
        }

        @GetMapping("/add-syllabus")
        public String showAddSyllabusForm(Model model) {
            model.addAttribute("syllabus", new Syllabus());
            return "add-syllabus-form";
        }
    }
