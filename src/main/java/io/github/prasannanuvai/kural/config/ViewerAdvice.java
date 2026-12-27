package io.github.prasannanuvai.kural.config;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/** Adds the "viewer" object to every page. */
@ControllerAdvice(annotations = Controller.class)
public class ViewerAdvice {

    @ModelAttribute("viewer")
    public Viewer viewer(HttpServletRequest request) {
        return new Viewer(request.getUserPrincipal() != null, request.isUserInRole("STAFF"));
    }
}
