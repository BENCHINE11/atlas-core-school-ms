package com.example.school.controllers.web;

import com.example.school.entities.Filiere;
import com.example.school.services.CoursService;
import com.example.school.services.FiliereService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/filieres")
public class FiliereWebController {
    @Autowired
    FiliereService filiereService;
    @Autowired
    private CoursService coursService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("filieres", filiereService.findAll());
        return "filieres/list";
    }

    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        model.addAttribute("filiere", filiereService.findById(id));
        return "filieres/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("filiere", new Filiere());
        model.addAttribute("cours", coursService.findAll());
        return "filieres/edit";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("filiere", filiereService.findById(id));
        model.addAttribute("cours", coursService.findAll());
        return "filieres/edit";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Filiere filiere,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("cours", coursService.findAll());
            return "filieres/edit";
        }
        else {
            filiereService.save(filiere);
            return "redirect:/filieres";
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        Filiere filiere = filiereService.findById(id);
        if (!filiere.getEleves().isEmpty()) {
            throw new IllegalStateException("Impossible de supprimer : des élèves sont encore affectés à cette filière.");
        }
        filiereService.delete(id);
        return "redirect:/filieres";
    }
}
