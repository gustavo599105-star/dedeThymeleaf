package com.example.exercicio_games_web.controller;

import com.example.exercicio_games_web.model.UsuarioGamer;
import com.example.exercicio_games_web.service.UsuarioGamerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor

public class UsuarioGamerController {

    private final UsuarioGamerService service;

    @GetMapping("/")
    public String listar(Model listar){
        listar.addAttribute("pessoas", service.listar());
        return "lista";
    }

    @GetMapping("/novo")
    public String novo(Model pessoa){
        pessoa.addAttribute("pessoa", new UsuarioGamer());
        return "form";
    }

    @PostMapping("/salvar")
    public String salvar(UsuarioGamer pessoa) {
        service.salvar(pessoa);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        UsuarioGamer pessoa = service.buscarPorId(id);

        model.addAttribute(pessoa);

        return "form";
    }

    @GetMapping("/excluir/{id}")  // ← {id} é uma VARIÁVEL na URL
    public String excluir(@PathVariable Long id)
    {
        service.excluir(id);
        return "redirect:/";
    }
}