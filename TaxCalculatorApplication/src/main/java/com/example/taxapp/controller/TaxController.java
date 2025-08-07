package com.example.taxapp.controller;

import com.example.taxapp.model.UserDetails;
import com.example.taxapp.model.TaxResult;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaxController implements ErrorController {

    @GetMapping("/")
    public String showForm(Model model) {
        System.out.println(">>> Controller reached <<<");
        model.addAttribute("userDetails", new UserDetails());
        return "tax_form";
    }

    @PostMapping("/calculate")
    public String calculateTax(@ModelAttribute UserDetails userDetails, Model model) {
        double rate;

        switch (userDetails.getCategory()) {
            case "Salaried":
                rate = 0.1;
                break;
            case "Business":
                rate = 0.2;
                break;
            case "Freelancer":
                rate = 0.15;
                break;
            default:
                rate = 0.0;
        }

        double taxAmount = userDetails.getIncome() * rate;
        TaxResult result = new TaxResult(rate, taxAmount);

        model.addAttribute("user", userDetails);
        model.addAttribute("result", result);

        return "result";
    }

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request) {
        return "error"; // make sure error.html exists under /templates/
    }
}
