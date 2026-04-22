package org.example.javaweb_ss13_bai1.controller;
import lombok.RequiredArgsConstructor;
import org.example.javaweb_ss13_bai1.model.Person;
import org.example.javaweb_ss13_bai1.repository.IPersonRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class PersonController {
    private final IPersonRepository personRepository;
    @GetMapping
    public String homee (Model model) {
        model.addAttribute("persons", personRepository.findAll());
        return "person-list";
    }
    @GetMapping("add-list")
    public String add_list(Model model) {
        return "form-add";
    }
    @PostMapping("add-list")
    public String add_list(Person person) {
        personRepository.save(person);
        return "redirect:/person-list";
    }
}
