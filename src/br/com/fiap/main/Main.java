// Guilherme de Paula Kuskowski RM:562471
// Guilherme Eduardo de Lima RM: 566045
// Enzo de Faria Ferreira RM: 562448

package br.com.fiap.main;

import java.util.Scanner;
import br.com.fiap.bean.DespesaFamiliar;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DespesaFamiliar df = new DespesaFamiliar();

        try {

            System.out.println("Digite a renda familiar:");
            df.rendaFamiliar = sc.nextDouble();

            System.out.println("Digite o numero de moradores:");
            df.numeroDeMoradores = sc.nextInt();

            System.out.println("Digite o gasto com luz:");
            df.gastoComLuz = sc.nextDouble();

            System.out.println("Digite o gasto com agua:");
            df.gastoComAgua = sc.nextDouble();

            System.out.println("Digite o gasto com internet:");
            df.gastoComInternet = sc.nextDouble();

            System.out.println("Digite o valor da academia:");
            df.valorMensalidadeDaAcademia = sc.nextDouble();

            System.out.printf("\nRenda Familiar: %.3f\n", df.rendaFamiliar);
            System.out.printf("Total de Despesas: %.3f\n", df.calcularTotalDeDespesas());
            System.out.printf("Renda Familiar Liquida: %.3f\n", df.calcularRendaFamiliarLiquida());

        } catch (Exception e) {
            System.out.println("Erro: digite apenas valores numéricos válidos!");
        }

        sc.close();
    }
}