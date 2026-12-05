package com.javanauta.bff.agendador_tarefas.business;


import com.javanauta.bff.agendador_tarefas.business.dto.in.TarefasDTORequest;
import com.javanauta.bff.agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.javanauta.bff.agendador_tarefas.business.enums.StatusNotificacaoEnum;
import com.javanauta.bff.agendador_tarefas.infrastructure.client.EmailClient;
import com.javanauta.bff.agendador_tarefas.infrastructure.client.TarefasClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailClient emailClient;

    public void enviaEmail(TarefasDTOResponse dto) {
         emailClient.enviarEmail(dto);
    }

}