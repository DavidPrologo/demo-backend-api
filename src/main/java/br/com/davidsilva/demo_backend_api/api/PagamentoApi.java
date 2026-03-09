package br.com.davidsilva.demo_backend_api.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.davidsilva.demo_backend_api.dto.PagamentoDto;
import br.com.davidsilva.demo_backend_api.facade.PagamentoFacade;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/pagamentos")
public class PagamentoApi {
    @Autowired private PagamentoFacade pagamentoFacade;
    
    @PostMapping
    public String processar(@RequestBody PagamentoDto request) {
        return pagamentoFacade.solicitarPagamento(request);
    }
    
    
}
