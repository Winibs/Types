public class Main {
    public static void main(String[] args) {

 
        System.out.println("Clientes");

        Fila<Cliente> filaClientes = new Fila<>();


        filaClientes.adicionar(new Cliente("Ana Souza", ""));
        filaClientes.adicionar(new Cliente("Bruno Lima", ""));
        filaClientes.adicionar(new Cliente("Carla Mendes", ""));

 
        System.out.println("\n[Listagem inicial]");
        filaClientes.listar();

        System.out.println("\n[Primeiro da fila] " + filaClientes.primeiro());


        System.out.println("[Removido com proximo()] " + filaClientes.proximo());


        System.out.println("\n[Listagem após remoção]");
        filaClientes.listar();

        System.out.println("\n[Quantidade restante] " + filaClientes.quantidade());



        System.out.println("Fila de chamados");
        Fila<Chamado> filaChamados = new Fila<>();

   
        filaChamados.adicionar(new Chamado(1001, "Sistema fora do ar"));
        filaChamados.adicionar(new Chamado(1002, "Usuário é incapaz de ligar o próprio monitor"));
        filaChamados.adicionar(new Chamado(1003, "Usuário sem acesso ao portal"));


        System.out.println("\n[Listagem inicial]");
        filaChamados.listar();

       
        System.out.println("\n[Primeiro da fila] " + filaChamados.primeiro());


        System.out.println("[Removido com proximo()] " + filaChamados.proximo());


        System.out.println("\n[Listagem após remoção]");
        filaChamados.listar();

        System.out.println("\n[Quantidade restante] " + filaChamados.quantidade());


        System.out.println("Pedidos");

        Fila<Pedido> filaPedidos = new Fila<>();


        filaPedidos.adicionar(new Pedido(5001, 149.90));
        filaPedidos.adicionar(new Pedido(5002, 399.00));
        filaPedidos.adicionar(new Pedido(5003, 89.50));


        System.out.println("\n[Listagem inicial]");
        filaPedidos.listar();

        System.out.println("\n[Primeiro da fila] " + filaPedidos.primeiro());


        System.out.println("[Removido com proximo()] " + filaPedidos.proximo());


        System.out.println("\n[Listagem após remoção]");
        filaPedidos.listar();


        System.out.println("\n[Quantidade restante] " + filaPedidos.quantidade());



        System.out.println("Fila empty");    // retorna null k
        Fila<Cliente> filaVazia = new Fila<>();
        System.out.println("[proximo() em fila vazia] " + filaVazia.proximo());
        System.out.println("[primeiro() em fila vazia] " + filaVazia.primeiro());
        System.out.println("[vazia()] " + filaVazia.vazia());
    }
}
