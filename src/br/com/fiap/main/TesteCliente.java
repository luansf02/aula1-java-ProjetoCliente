package br.com.fiap.main;

import br.com.fiap.entities.Cliente;

import javax.swing.*;

public class TesteCliente {

    // atalho (atalho -> psvm)
    public static void main(String[] args) {

    // instanciar objeto (mouse no Cliente e import class)
        Cliente objCliente = new Cliente();

    // entradas
        objCliente.setNome(JOptionPane.showInputDialog("Informe o nome do cliente"));
        objCliente.setCpf(JOptionPane.showInputDialog("Informe o cpf do cliente"));
        objCliente.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Informe a idade")));
        objCliente.setAltura(Double.parseDouble(JOptionPane.showInputDialog("Digite a altura")));

    // saidas (atalho -> sout)
        System.out.println(
                "Nome: " + objCliente.getNome() +
                "\nCPF: " + objCliente.getCpf() +
                "\nIdade: " + objCliente.getIdade() +
                "\nAltura: " + objCliente.getAltura()
        );


    }
}
