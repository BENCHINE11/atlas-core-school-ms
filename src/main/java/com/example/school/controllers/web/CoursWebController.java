package com.example.school.controllers.web;

import com.example.school.entities.Cours;
import com.example.school.services.CoursService;
import com.example.school.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cours")
public class CoursWebController {
    @Autowired
    private CoursService coursService;
    @Autowired
    private FiliereService filiereService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("cours", coursService.findAll());
        return "cours/list";
    }

    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id,
                       Model model) {
        System.out.println("Show cours Details called !");
        model.addAttribute("cours", coursService.findById(id));
        return "cours/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        System.out.println("Create Form called !");
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.findAll());
        return "cours/edit";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("cours", coursService.findById(id));
        model.addAttribute("filieres", filiereService.findAll());
        return "cours/edit";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Cours cours) {
        coursService.save(cours);
        return "redirect:/cours";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        coursService.delete(id);
        return "redirect:/cours";
    }
}
