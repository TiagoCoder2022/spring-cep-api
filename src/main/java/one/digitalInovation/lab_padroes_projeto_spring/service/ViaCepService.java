package one.digitalInovation.lab_padroes_projeto_spring.service;

import one.digitalInovation.lab_padroes_projeto_spring.model.Endereco;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/*
* Cliente HTTP, criado via <b>OpenFeign</b>, para o consumo de API do
* <b>ViaCep</b>.
*
* @See <a href="https://spring.io/projects/spring-cloud-openfeign">Spring Cloud OpenFeign</a>
* @See <a href="https://viacep.com.br">ViaCep</a>
*
* @author TiagoCoder2022
* */
@FeignClient(name = "viacep", url = "https://viacep.com.br/ws")
public interface ViaCepService {
    @RequestMapping(method = RequestMethod.GET, value = "/{cep}/json/")
    Endereco consultarCep(@PathVariable("cep") String cep);
}
