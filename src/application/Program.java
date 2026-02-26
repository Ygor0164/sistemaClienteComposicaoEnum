package application;

import entities.Cliente;
import entities.Pedido;
import entitiesEnum.TipoPedido;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Digite seu endereco: ");
        String endereco = sc.nextLine();

        Cliente cliente = new Cliente(nome ,  endereco);
        Pedido pedido = new Pedido(cliente);


        pedido.itensPedidos();

        System.out.println("Qual o tipo do pedido?");
        for (TipoPedido tipo : TipoPedido.values()) {
            System.out.println(tipo);
        }
        System.out.println("Digite o tipo do pedido:");
        String entrada = sc.nextLine().toUpperCase();
        TipoPedido tipoPedido = TipoPedido.valueOf(entrada);

        pedido.cadastrarPedido(tipoPedido , cliente);

        pedido.exibirPedido();





        sc.close();
    }
}
