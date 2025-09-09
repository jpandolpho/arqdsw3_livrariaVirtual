package br.edu.ifsp.arqdsw3.livrariaVirtual.web;

import br.edu.ifsp.arqdsw3.livrariaVirtual.model.Livro;
import br.edu.ifsp.arqdsw3.livrariaVirtual.service.LivroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/livros")
public class LivroController {
    private final LivroService service;
    public LivroController(LivroService service){ this.service = service;}

    @GetMapping
    public String listar(Model model){
        model.addAttribute("livros", service.listar());
        return "livros";
    }

    @PostMapping
    public String adicionar(@ModelAttribute Livro livro){
        System.out.println("Livro recebido: "+livro.getTitulo());
        service.adicionar(livro);
        return "redirect:/livros";
    }
}
