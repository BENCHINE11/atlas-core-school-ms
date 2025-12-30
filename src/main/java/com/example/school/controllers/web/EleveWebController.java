package com.example.school.controllers.web;

import com.example.school.entities.Eleve;
import com.example.school.services.CoursService;
import com.example.school.services.EleveService;
import com.example.school.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/eleves")
public class EleveWebController {
    @Autowired
    private EleveService eleveService;
    @Autowired
    private FiliereService filiereService;
    @Autowired
    private CoursService coursService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("eleves", eleveService.findAll());
        return "eleves/list";
    }

    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        model.addAttribute("eleve", eleveService.findById(id));
        return "eleves/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.findAll());
        model.addAttribute("cours", coursService.findAll());
        return "eleves/edit";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("eleve", eleveService.findById(id));
        model.addAttribute("filieres", filiereService.findAll());
        model.addAttribute("cours", coursService.findAll());
        return "eleves/edit";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Eleve eleve) {
        eleveService.createEleve(eleve);
        return "redirect:/eleves";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        System.out.println("Delete Eleve called !");
        eleveService.delete(id);
        System.out.println("Eleve " + id + " deleted");
        return "redirect:/eleves";
    }
}
