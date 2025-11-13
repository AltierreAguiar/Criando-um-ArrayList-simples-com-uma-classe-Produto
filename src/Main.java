import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Produto> inventario = new ArrayList<Produto>();

        Produto produto1 = new Produto(1, "Mouse Gamer", 99.30);
        Produto produto2 = new Produto(2, "Monitor", 850.50);
        Produto produto3 = new Produto(3, "Teclado mecânico", 320.00);

        //Adicionando os dados dentro da lista
        inventario.add(produto1);
        inventario.add(produto2);
        inventario.add(produto3);

        System.out.println("Tamanho da minha lista: " + inventario.size());

        //Loop para impressão dos itens da lista
        System.out.println("Itens cadastrados: ");
        for(int i = 0; i < inventario.size(); i++){
            System.out.println(inventario.get(i));
        }

        System.out.println();

        inventario.remove(produto1);//Removendo o objeto monitor da lista

        //Atribuindo um novo preço para o objeto Monitor
        double novoPreco = 120.00;
        produto2.setPreco(novoPreco);

        System.out.println("Dados Atualizados: ");
        for(Produto p: inventario){
            System.out.println(p);
        }


    }
}