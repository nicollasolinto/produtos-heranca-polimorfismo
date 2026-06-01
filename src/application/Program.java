package application;

import entities.Produto;
import entities.ProdutoImportado;
import entities.ProdutoUsado;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Program {

    public static void main(String[] args) throws ParseException {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        List<Produto> listaProdutos = new ArrayList<>();

        System.out.print("Entre com o numero de produtos: ");
        int n = sc.nextInt();

        for (int i=0; i<n; i++) {
            System.out.println("Dados do produto #" + (i+1) + ":");
            System.out.print("Comum, usado ou importado (c/u/i)? ");
            char tipoProduto = sc.next().charAt(0);
            System.out.print("Nome: ");
            sc.nextLine();
            String nome  = sc.nextLine();
            System.out.print("Preço: ");
            double preco = sc.nextDouble();

            if (tipoProduto == 'u') {
                System.out.print("Data de fabricação (DD/MM/YYYY): ");
                sc.nextLine();
                String dataDigitada = sc.nextLine();
                Date dataFabricacao = sdf.parse(dataDigitada);

                listaProdutos.add(new ProdutoUsado(nome, preco, dataFabricacao));
            }
            else if (tipoProduto == 'i') {
                System.out.print("Taxa alfandegária: ");
                double taxaAlfandega = sc.nextDouble();

                listaProdutos.add(new ProdutoImportado(nome, preco, taxaAlfandega));
            }
            else {
                listaProdutos.add(new Produto(nome, preco));
            }
        }

        System.out.println();
        System.out.println("ETIQUETAS DE PREÇO:");

        for (Produto prod : listaProdutos) {
            System.out.println(prod.etiquetaPreco());
        }

        sc.close();
    }
}
