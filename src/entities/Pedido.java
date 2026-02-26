package entities;

import entitiesEnum.TipoPedido;

import java.util.Scanner;

public class Pedido {
    private int numeroPedido;
    private Cliente cliente;
    private TipoPedido tipoPedido;
    private boolean taxaAplicada;
    private double valorTotal;
    private double valor;
    private int opcao;

    public Pedido(Cliente cliente) {
        this.setCliente(cliente);
    }

    public void exibirPedido(){
        System.out.println("--------PEDIDO--------");
        System.out.println("Numero Pedido: " + this.getNumeroPedido());
        System.out.println("Tipo Pedido: " + this.getTipoPedido());
        System.out.println("Cliente: " + this.getCliente());
        System.out.println("Valor total: " + this.getValorTotal());
        System.out.println("-----------------------");

    }
    public void itensPedidos(){
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("1-COCA 2L R$15.00");
            System.out.println("2-PRATO FEITO R$35.00");
            System.out.println("3-MARMITEX R$20.00");
            System.out.println("4-AGUA R$3.00");
            System.out.println("0-Sair");
            switch (opcao) {
                case 1: {
                    this.setValor(this.getValor() + 15.00);
                    System.out.println("Adicionado com sucesso!");
                    break;
                }
                case 2: {
                    this.setValor(this.getValor() + 35.00);
                    System.out.println("Adicionado com sucesso!");

                    break;
                }
                case 3: {
                    this.setValor(this.getValor() + 20.00);
                    System.out.println("Adicionado com sucesso!");

                    break;
                }
                case 4: {
                    this.setValor(this.getValor() + 3.00);
                    System.out.println("Adicionado com sucesso!");

                    break;
                }
                case 0: {
                    opcao = 0;
                }
            }
            opcao =  sc.nextInt();
        }while(opcao != 0);
    }
    public void cadastrarPedido(TipoPedido tipoPedido , Cliente cliente){
        this.setTipoPedido(tipoPedido);
        this.setCliente(cliente);
        this.setValorTotal(this.getValorTotal() + this.getValor());
        this.setNumeroPedido((int) (Math.random() * 10) + 1);
        if(!this.isTaxaAplicada() && this.getTipoPedido() == TipoPedido.DELIVERY){
            this.setValorTotal(this.getValorTotal() + 10.00);
            this.setTaxaAplicada(true);
            System.out.println("Taxa aplicada com sucesso!");
        }

    }
    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public TipoPedido getTipoPedido() {
        return tipoPedido;
    }

    public void setTipoPedido(TipoPedido tipoPedido) {
        this.tipoPedido = tipoPedido;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public boolean isTaxaAplicada() {
        return taxaAplicada;
    }

    public void setTaxaAplicada(boolean taxaAplicada) {
        this.taxaAplicada = taxaAplicada;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
