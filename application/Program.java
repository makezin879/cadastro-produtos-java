package application;
import entities.Product;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    Product product= new Product ();

    System.out.println("insira os dados do produto");
    System.out.print("nome ");
    product.name= sc.nextLine();
    System.out.print("preco ");
    product.price=sc.nextDouble();
    System.out.print("quantidade ");
    product.quantity=sc.nextInt();

    System.out.println();
    System.out.println("Dados do produto "+product);
    System.out.println("");
    System.out.println("Entre com o numero de produtos para ser adicionado no estoque");
    int quantity= sc.nextInt();
    product.addProduct(quantity);
    System.out.println();
    System.out.println("Dados atualizados"+ product);
      System.out.println("");
    System.out.println("Entre com o numero de produtos a ser removidos no estoque");
    quantity= sc.nextInt();
    product.removeProduct(quantity);
    System.out.println();
    System.out.println("Dados atualizados"+ product);



        sc.close();
    }
    
}
