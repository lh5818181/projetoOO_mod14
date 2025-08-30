package com.meuprojeto.app;

import com.meuprojeto.dao.ClienteMapDAO;
import com.meuprojeto.dao.IClienteDAO;
import com.meuprojeto.domain.Cliente;

public class App {

    private static IClienteDAO clienteDAO;

    public static void main(String[] args) {
        clienteDAO = new ClienteMapDAO();

        // 1. Cadastrando clientes
        System.out.println(">>> CADASTRO DE CLIENTES");
        Cliente cliente1 = new Cliente("João da Silva", "12345678910", "11987654321", "Rua A", "100", "São Paulo",
                "SP");
        Cliente cliente2 = new Cliente("Maria Oliveira", "11122233344", "11998877665", "Av. B", "200", "Rio de Janeiro",
                "RJ");

        Boolean cadastrou1 = clienteDAO.cadastrar(cliente1);
        Boolean cadastrou2 = clienteDAO.cadastrar(cliente2);

        System.out.println("Cliente 1 cadastrado? " + cadastrou1);
        System.out.println("Cliente 2 cadastrado? " + cadastrou2);
        System.out.println("--------------------");

        // 2. Buscando clientes
        System.out.println(">>> BUSCANDO CLIENTES");
        Cliente clienteEncontrado1 = clienteDAO.consultar(12345678910L);
        System.out.println("Cliente com CPF 12345678910 encontrado: " + (clienteEncontrado1 != null));
        System.out.println("Nome: " + clienteEncontrado1.getNome());
        System.out.println("--------------------");

        // 3. Listando todos os clientes
        System.out.println(">>> LISTANDO TODOS OS CLIENTES");
        clienteDAO.buscarTodos().forEach(c -> System.out.println("Nome: " + c.getNome() + ", CPF: " + c.getCpf()));
        System.out.println("--------------------");

        // 4. Alterando um cliente
        System.out.println(">>> ALTERANDO CLIENTE");
        clienteEncontrado1.setTel(21991112233L);
        clienteDAO.alterar(clienteEncontrado1);
        Cliente clienteAlterado = clienteDAO.consultar(12345678910L);
        System.out.println("Telefone do cliente alterado: " + clienteAlterado.getTel());
        System.out.println("--------------------");

        // 5. Excluindo um cliente
        System.out.println(">>> EXCLUINDO CLIENTE");
        clienteDAO.excluir(11122233344L);
        Cliente clienteExcluido = clienteDAO.consultar(11122233344L);
        System.out.println("Cliente com CPF 11122233344 ainda existe? " + (clienteExcluido != null));
        System.out.println("--------------------");

        // 6. Listando todos os clientes novamente para verificar a exclusão
        System.out.println(">>> LISTANDO CLIENTES APÓS EXCLUSÃO");
        clienteDAO.buscarTodos().forEach(c -> System.out.println("Nome: " + c.getNome() + ", CPF: " + c.getCpf()));
    }
}