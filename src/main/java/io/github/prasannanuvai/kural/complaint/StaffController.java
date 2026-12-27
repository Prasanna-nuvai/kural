package io.github.prasannanuvai.kural.complaint;

import java.security.Principal;

import jakarta.validation.Valid;

import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/staff/complaints")
public class StaffController {

    private final ComplaintService complaintService;

    public StaffController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) Status status,
            @RequestParam(defaultValue = "0") int page, Model model) {
        model.addAttribute("page", complaintService.findForStaff(status, page));
        model.addAttribute("counts", complaintService.countByStatus());
        model.addAttribute("selected", status);
        return "staff/list";
    }

    @PostMapping("/{id}/status")
    public String changeStatus(@PathVariable Long id, @Valid @ModelAttribute("statusForm") StatusForm form,
            BindingResult result, Principal principal, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            redirect.addFlashAttribute("error", "Choose a status and write a note of 500 characters or fewer");
        } else {
            try {
                complaintService.changeStatus(id, form.getStatus(), form.getNote(), principal.getName());
                redirect.addFlashAttribute("message", "Status updated");
            } catch (InvalidStatusChangeException e) {
                redirect.addFlashAttribute("error", e.getMessage());
            } catch (OptimisticLockingFailureException e) {
                redirect.addFlashAttribute("error", "Someone else just changed this complaint. Please try again");
            }
        }
        return "redirect:/complaints/" + id;
    }
}
