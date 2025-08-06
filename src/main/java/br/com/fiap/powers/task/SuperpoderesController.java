package br.com.fiap.powers.task;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/poderes")
public class SuperpoderesController {

    private final SuperpoderService superpoderService;

    public SuperpoderesController(SuperpoderService superpoderService) {
        this.superpoderService = superpoderService;
    }

    @GetMapping
    public String index(Model model){
        var poderes = this.superpoderService.getAllPoderes();
        model.addAttribute("superpoderes", poderes);
        return "index";
    }
}
