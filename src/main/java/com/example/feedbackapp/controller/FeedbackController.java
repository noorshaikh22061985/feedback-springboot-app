package com.example.feedbackapp.controller;

import com.example.feedbackapp.model.Feedback;
import com.example.feedbackapp.service.FeedbackService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class FeedbackController {

    private final FeedbackService service;

    public FeedbackController(FeedbackService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/feedback/new";
    }

    @GetMapping("/feedback/new")
    public String showForm(Model model) {
        model.addAttribute("feedback", new Feedback());
        return "feedback/form";
    }

    @PostMapping("/feedback")
    public String submitForm(@Valid @ModelAttribute("feedback") Feedback feedback,
                             BindingResult bindingResult,
                             Model model) {
    	//feedback.setId(1001L);
        if (bindingResult.hasErrors()) {
            return "feedback/form";
        }
        service.save(feedback);
        return "redirect:/feedback/list";
    }

    @GetMapping("/feedback/list")
    public String listFeedback(Model model) {
        model.addAttribute("feedbacks", service.findAll());
        return "feedback/list";
    }

    @PostMapping("/feedback/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/feedback/list";
    }
}
