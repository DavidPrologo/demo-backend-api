package br.com.davidsilva.demo_backend_api.facade;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.davidsilva.demo_backend_api.dto.PagamentoDto;
import br.com.davidsilva.demo_backend_api.producer.PagamentoRequestProducer;

@Service
public class PagamentoFacade {
    @Autowired private PagamentoRequestProducer producer;

    public String solicitarPagamento(PagamentoDto request){
        try {
            producer.integrar(request);
        } catch (Exception e) {
            e.printStackTrace();
            return "Ocorreu um erro ao socilitar pagamento: " + e.getMessage();
        }
        return "Pagamento aguardando confirmação...";
    }

    public void erroPagamento(String payload) {
        System.out.println("=== RESPOSTA ERRO ===" + payload);
    }

    public void sucessoPagamento(String payload) {
        System.out.println("=== RESPOSTA SUCESSO ===" + payload);
    }
}
