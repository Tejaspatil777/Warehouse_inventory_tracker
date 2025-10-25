package com.example.warehouse.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class RootController {

    @GetMapping("/")
    public RedirectView root() {
        // Redirect to the API products list so the root path doesn't return a Whitelabel 404.
        return new RedirectView("/api/inventory/products");
    }
}
