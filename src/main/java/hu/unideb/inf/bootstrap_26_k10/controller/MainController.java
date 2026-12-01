package hu.unideb.inf.bootstrap_26_k10.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    String showHomapage(){
        return "index";
    }
}
