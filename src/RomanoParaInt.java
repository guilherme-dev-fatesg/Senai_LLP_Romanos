import java.util.Scanner;

public class RomanoParaInt {

    public static int valor(char algarismo) {
        switch (algarismo){
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o número romano");
        String romano = sc.nextLine().toUpperCase();

        int soma = 0;

        for(int i = 0; i < romano.length() - 1; i++){
            int valor = valor(romano.charAt(i));
            int valor2 = valor(romano.charAt(i + 1));

            if(valor < valor2){
                soma -= valor;
            } else{
                soma += valor;
            }
        }

        soma += valor(romano.charAt(romano.length() - 1));

        System.out.println("Resultado: " + soma);
    }
}