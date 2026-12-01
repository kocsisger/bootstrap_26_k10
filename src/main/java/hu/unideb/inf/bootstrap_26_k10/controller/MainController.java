package hu.unideb.inf.bootstrap_26_k10.controller;

import hu.unideb.inf.bootstrap_26_k10.model.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MainController {

    @GetMapping("/")
    String showHomepage(){
        return "index";
    }

    @Autowired
    PersonRepository personRepository;

    @GetMapping("/persons")
    String ksvdapjoisc(Model model){
        model.addAttribute("personsList", personRepository.findAll());
        return "persons";
    }

    @PostMapping("/persons/delete/{id}")
    public String deletePerson(@PathVariable Long id) {
        if (personRepository.existsById(id)) {
            personRepository.deleteById(id);
        }
        return "redirect:/persons";
    }
}
