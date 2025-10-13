package com.example.college.controller;

import com.example.college.model.College;
import com.example.college.service.CollegeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/colleges")
public class CollegeController {

    private final CollegeService collegeService;

    public CollegeController(CollegeService collegeService) {
        this.collegeService = collegeService;
    }

    @GetMapping
    public String listColleges(Model model) {
        model.addAttribute("colleges", collegeService.getAllColleges());
        return "colleges/list";
    }

    @GetMapping("/new")
    public String createCollegeForm(Model model) {
        model.addAttribute("college", new College());
        return "colleges/form";
    }

    @PostMapping
    public String saveCollege(@ModelAttribute College college) {
        collegeService.saveCollege(college);
        return "redirect:/colleges";
    }

    @GetMapping("/edit/{id}")
    public String editCollege(@PathVariable Long id, Model model) {
        College college = collegeService.getCollegeById(id);
        model.addAttribute("college", college);
        return "colleges/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCollege(@PathVariable Long id) {
        collegeService.deleteCollege(id);
        return "redirect:/colleges";
    }
}

