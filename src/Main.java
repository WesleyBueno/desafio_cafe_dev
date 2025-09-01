import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        final int DIAS_SEMANA = 5;
        final int ESTOQUE_DA_SEMANA = 100;

        System.out.println("Quantos dev há na equipe?");
        int numeroDevs = input.nextInt();

        System.out.println("Quantas xícaras por dia cada um toma? (Separe por espaços)");
        int consumoDiarioTotal = 0;

        //laço para ler quantos copos cada dev consome
        for (int i = 1; i <= numeroDevs; i++) {
            int xicarasPorDev = input.nextInt();
            consumoDiarioTotal += xicarasPorDev;
        }

        int consumoSemanalTotal = consumoDiarioTotal * DIAS_SEMANA;
        System.out.println("Total da semana: " + consumoSemanalTotal);

        if(consumoSemanalTotal <= ESTOQUE_DA_SEMANA){
            System.out.println("✅ Estoque suficiente");
        } else {
            System.out.println("❌ Estoque insuficiente");
        }
    }


}