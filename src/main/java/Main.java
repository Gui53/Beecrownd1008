
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //programas não são alterados, são refatorados

        Scanner sc = new Scanner(System.in);

        int A, B;
        double C, SALARIO;
        

        A = sc.nextInt();
        B = sc.nextInt();
        C = sc.nextDouble();
        
        SALARIO = B*C;
        
        System.out.println("NUMBER = " + A);
        System.out.printf("SALARY = U$ %.2f\n", SALARIO);
        
        
    }
}
