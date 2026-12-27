package io.github.prasannanuvai.kural.complaint;

import java.security.Principal;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @ModelAttribute("categories")
    public Category[] categories() {
        return Category.values();
    }

    @GetMapping("/complaints")
    public String list(HttpServletRequest request, Principal principal, Model model) {
        if (request.isUserInRole("STAFF")) {
            return "redirect:/staff/complaints";
        }
        model.addAttribute("complaints", complaintService.findMine(principal.getName()));
        return "complaints/list";
    }

    @GetMapping("/complaints/new")
    public String newForm(@ModelAttribute("form") ComplaintForm form) {
        return "complaints/new";
    }

    @PostMapping("/complaints")
    public String raise(@Valid @ModelAttribute("form") ComplaintForm form, BindingResult result,
            Principal principal) {
        if (result.hasErrors()) {
            return "complaints/new";
        }
        Long id = complaintService.raise(principal.getName(), form.getTitle(), form.getDescription(),
                form.getCategory());
        return "redirect:/complaints/" + id;
    }

    @GetMapping("/complaints/{id}")
    public String details(@PathVariable Long id, HttpServletRequest request, Principal principal, Model model) {
        model.addAttribute("complaint",
                complaintService.getVisible(id, principal.getName(), request.isUserInRole("STAFF")));
        return "complaints/details";
    }
}
