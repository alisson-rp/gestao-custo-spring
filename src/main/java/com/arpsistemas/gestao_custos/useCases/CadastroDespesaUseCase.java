package com.arpsistemas.gestao_custos.useCases;

import com.arpsistemas.gestao_custos.model.Despesa;
import org.springframework.stereotype.Service;

@Service
public class CadastroDespesaUseCase {

    public void execute(Despesa despesa) {
        System.out.println("Despesa: " + despesa.getDescricao());
    }
}
