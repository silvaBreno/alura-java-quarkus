package br.com.alura.service.http;

import br.com.alura.domain.http.AgenciaHttp;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/situacao-cadastral")
@RegisterRestClient(configKey = "situacao-cadastral-api")
public interface SituacaoCadastralHttpService {

    /* ele vai fazer com que a aplicacao banking-service consiga fazer a requisicao para API externas */

    /* o que a API vai retornar? ela vai retornar aquelas informacoes que vamos retornar como sendo uma AgenciaHttp, porque foi o que mapeamos */
    /* o jackson que vai fazer esse mapeamento e converter esse json para uma AgenciaHttp */
    @GET()

    @Path("/{cnpj}")
    AgenciaHttp buscarPorCnpj(String cnpj);
}
