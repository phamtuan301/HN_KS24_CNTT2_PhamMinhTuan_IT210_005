package com.example.it210_hackathon.controller;

import com.example.it210_hackathon.model.Attraction;
import com.example.it210_hackathon.service.AttractionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/attractions")
public class AttractionController {

    @Autowired
    private AttractionService service;

    @GetMapping
    public String list(Model model,
                       @RequestParam(name ="keyword" ,required = false) String keyword,
                       @RequestParam(name = "location",required = false) String location) {

        model.addAttribute("attractions", service.search(keyword, location));
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("attraction", new Attraction());
        return "form";
    }

    @PostMapping("/add")
    public String save(@Valid @ModelAttribute("attraction") Attraction attraction,
                       BindingResult result,
                       @RequestParam("coverImage") MultipartFile file) throws IOException {

        if (result.hasErrors()) return "form";

        if (!file.isEmpty()) {
            String fileName = file.getOriginalFilename();
            file.transferTo(new File("uploads/" + fileName));
            attraction.setCoverImage(fileName);
        }

        service.save(attraction);
        return "redirect:/attractions";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable ("id") Long id, Model model) {
        model.addAttribute("attraction", service.findById(id));
        return "form";
    }

    @PostMapping("/edit")
    public String update(Attraction attraction) {
        service.update(attraction);
        return "redirect:/attractions";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable ("id") Long id) {
        service.delete(id);
        return "redirect:/attractions";
    }
}
