import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class RomanoParaInt {

    public static int AlgarismoRomanoParaInteiro(String s) {

        Map<Character, Integer> romano = new HashMap<>();

        romano.put('I', 1);
        romano.put('V', 5);
        romano.put('X', 10);
        romano.put('L', 50);
        romano.put('C', 100);
        romano.put('D', 500);
        romano.put('M', 1000);

        int total = 0;

        for (int i = 0; i < s.length(); i++) {

            int valorAtual = romano.get(s.charAt(i));

            if (i < s.length() - 1) {
                int proximoValor = romano.get(s.charAt(i + 1));

                if (valorAtual < proximoValor) {
                    total -= valorAtual;
                } else {
                    total += valorAtual;
                }
            } else {
                total += valorAtual;
            }
        }

        return total;
    }

    public static void main(String[] args) {

        if (args.length > 0) {
            String algarismos = String.join("", args).toUpperCase();
            int valor = AlgarismoRomanoParaInteiro(algarismos);
            System.out.println(valor);
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.print("Informe o algarismo: ");
        String algarismos = sc.nextLine().toUpperCase();

        int valor = AlgarismoRomanoParaInteiro(algarismos);

        System.out.println("Valor inteiro: " + valor);

        sc.close();
    }
}
