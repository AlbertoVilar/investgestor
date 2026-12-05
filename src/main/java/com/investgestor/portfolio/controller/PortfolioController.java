package com.investgestor.portfolio.controller;

import com.investgestor.portfolio.service.PortfolioService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;

@Controller
public class PortfolioController {
    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        model.addAttribute("email", principal.getName());
        model.addAttribute("portfolios", portfolioService.listForOwner(principal.getName()));
        model.addAttribute("form", new PortfolioForm());
        return "dashboard";
    }

    @PostMapping("/portfolios")
    public String create(@Valid @ModelAttribute("form") PortfolioForm form,
                         BindingResult bindingResult, Principal principal, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("email", principal.getName());
            model.addAttribute("portfolios", portfolioService.listForOwner(principal.getName()));
            return "dashboard";
        }
        portfolioService.create(principal.getName(), form.getName(), form.getBaseCurrency());
        return "redirect:/dashboard";
    }

    public static class PortfolioForm {
        @NotBlank @Size(max = 80)
        private String name;
        @NotBlank @Pattern(regexp = "[A-Za-z]{3}")
        private String baseCurrency = "BRL";
        public String getName() { return name == null ? "" : name; }
        public void setName(String name) { this.name = name; }
        public String getBaseCurrency() { return baseCurrency; }
        public void setBaseCurrency(String baseCurrency) { this.baseCurrency = baseCurrency; }
    }
}
