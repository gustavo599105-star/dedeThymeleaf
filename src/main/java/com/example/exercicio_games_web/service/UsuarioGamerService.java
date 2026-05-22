package com.example.exercicio_games_web.service;

import com.example.exercicio_games_web.model.UsuarioGamer;
import com.example.exercicio_games_web.repository.UsuarioGamerRepository;
import jakarta.persistence.Id;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor

public class UsuarioGamerService {

    private final UsuarioGamerRepository  repository;

    public List<UsuarioGamer> listar(){
        return repository.findAll();
    }

    public UsuarioGamer buscarPorId(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usúario não encontrada."));
    }

    public UsuarioGamer salvar(UsuarioGamer pessoa){
        return repository.save(pessoa);
    }

    public UsuarioGamer atualizar(Long id, UsuarioGamer dados){

        UsuarioGamer a = buscarPorId(id);
        a.setNickname(dados.getNickname());
        a.setEmail(dados.getEmail());
        a.setJogoFavorito(dados.getJogoFavorito());
        a.setNivel(dados.getNivel());

        return repository.save(a);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }
}
