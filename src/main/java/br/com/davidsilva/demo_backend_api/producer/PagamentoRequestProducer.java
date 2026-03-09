package br.com.davidsilva.demo_backend_api.producer;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.davidsilva.demo_backend_api.dto.PagamentoDto;

@Component
public class PagamentoRequestProducer {
    @Autowired private AmqpTemplate amqpTemplate; 

    private final ObjectMapper objectMapper = new ObjectMapper();

    public void integrar ( PagamentoDto pagamento) throws JsonProcessingException{
        amqpTemplate.convertAndSend(
            "pagamento-request-exchange",
            "pagamento-request-rout-key",
            objectMapper.writeValueAsString(pagamento)
        );
    }

}
