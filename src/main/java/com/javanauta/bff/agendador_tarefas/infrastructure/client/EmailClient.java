package com.javanauta.bff.agendador_tarefas.infrastructure.client;

import com.javanauta.bff.agendador_tarefas.business.dto.in.EnderecoDTORequest;
import com.javanauta.bff.agendador_tarefas.business.dto.in.LoginRequestDTO;
import com.javanauta.bff.agendador_tarefas.business.dto.in.TelefoneDTORequest;
import com.javanauta.bff.agendador_tarefas.business.dto.in.UsuarioDTORequest;
import com.javanauta.bff.agendador_tarefas.business.dto.out.EnderecoDTOResponse;
import com.javanauta.bff.agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.javanauta.bff.agendador_tarefas.business.dto.out.TelefoneDTOResponse;
import com.javanauta.bff.agendador_tarefas.business.dto.out.UsuarioDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
public interface EmailClient {

    @PostMapping
    void enviarEmail(@RequestBody TarefasDTOResponse dto);
}
