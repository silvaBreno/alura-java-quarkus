package br.com.alura.utils;

import br.com.alura.domain.Agencia;
import br.com.alura.domain.Endereco;
import br.com.alura.domain.http.AgenciaHttp;
import br.com.alura.service.http.SituacaoCadastral;

public class AgenciaFixture {

    public static AgenciaHttp criarAgenciaHttp(SituacaoCadastral situacaoCadastral){
        return new AgenciaHttp("Agencia Teste", "Razao Agencia Teste", "123", situacaoCadastral);
    }

    public static Agencia criarAgencia(){
        Endereco endereco = new Endereco(1, "Quadra", "Teste", "Teste", 1);
        return new Agencia(1, "Agencia Teste", "Razao Agencia Teste", "123", endereco);
    }
}
