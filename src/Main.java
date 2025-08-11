import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite o salário atual: R$ ");
        double salario = en.nextDouble();

        double percentual = 0;
        if (salario <= 280) {
            percentual = 20;
        } else if (salario <= 700) {
            percentual = 15;
        } else if (salario <= 1500) {
            percentual = 10;
        } else {
            percentual = 5;
        }

        double valorAumento = salario * (percentual / 100);
        double novoSalario = salario + valorAumento;


        System.out.println("Salário antes do reajuste: R$ " + String.format("%.2f", salario));
        System.out.println("Percentual de aumento aplicado: " + percentual + "%");
        System.out.println("Valor do aumento: R$ " + String.format("%.2f", valorAumento));
        System.out.println("Novo salário após o aumento: R$ " + String.format("%.2f", novoSalario));
    }
}