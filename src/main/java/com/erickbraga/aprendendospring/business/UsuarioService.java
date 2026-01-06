package com.erickbraga.aprendendospring.business;

import com.erickbraga.aprendendospring.infrastructure.entity.Usuario;
import com.erickbraga.aprendendospring.infrastructure.exceptions.ConflictException;
import com.erickbraga.aprendendospring.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public Usuario salvaUsuario(Usuario usuario) {
        try {


            emailExiste(usuario.getEmail());
            return usuarioRepository.save(usuario);

        }catch(ConflictException e){
            throw new ConflictException("Email ja cadastrado" + e.getCause());
        }
    }
    public void emailExiste(String email){
        try{
            boolean existe = verificaEmailExistente(email);
            if(!existe){
                throw new ConflictException("Email ja existente" +  email);
            }
        }catch (ConflictException e){
            throw new ConflictException("Email ja cadastrado" + e.getCause());
        }
    }
    public boolean verificaEmailExistente(String email){
        return usuarioRepository.existsByEmail(email);
    }
}