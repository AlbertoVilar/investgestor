package com.investgestor.user.controller;

import com.investgestor.user.service.EmailAlreadyRegisteredException;
import com.investgestor.user.service.RegistrationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationController {
    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/register")
    public String registrationForm(Model model) {
        model.addAttribute("form", new RegistrationForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("form") RegistrationForm form,
                           BindingResult bindingResult,
                           Model model) {
        if (!form.getPassword().equals(form.getPasswordConfirmation())) {
            bindingResult.rejectValue("passwordConfirmation", "password.mismatch", "As senhas não coincidem.");
        }
        if (bindingResult.hasErrors()) return "register";

        try {
            registrationService.register(form.getEmail(), form.getPassword());
        } catch (EmailAlreadyRegisteredException | IllegalArgumentException exception) {
            model.addAttribute("registrationError", "Não foi possível criar a conta com os dados informados.");
            return "register";
        }
        return "redirect:/login?registered";
    }

    public static class RegistrationForm {
        @NotBlank @Email @Size(max = 254)
        private String email;
        @NotBlank @Size(min = 12, max = 72)
        private String password;
        @NotBlank @Size(min = 12, max = 72)
        private String passwordConfirmation;

        public String getEmail() { return email == null ? "" : email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password == null ? "" : password; }
        public void setPassword(String password) { this.password = password; }
        public String getPasswordConfirmation() {
            return passwordConfirmation == null ? "" : passwordConfirmation;
        }
        public void setPasswordConfirmation(String passwordConfirmation) {
            this.passwordConfirmation = passwordConfirmation;
        }
    }
}
