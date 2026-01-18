package one.digitalInovation.lab_padroes_projeto_spring.service;

import one.digitalInovation.lab_padroes_projeto_spring.model.Cliente;

/*
* Interface que define o padrao <b>Strategy</b> no dominio de cliente. Com
* isso, se necessario, podemos ter multiplas implementacoes dessa mesma
* interface.
*
* @author Tiago.coder
* */

public interface ClienteService {
    Iterable<Cliente> buscarTodos();
    Cliente buscarPorId(Long id);
    void inserir(Cliente cliente);
    void atualizar(Long id, Cliente cliente);
    void deletar(Long id);
}
