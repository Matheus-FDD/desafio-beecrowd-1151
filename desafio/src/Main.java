import java.util.Scanner;
    public class Main{
       public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
           int n = sc.nextInt();
           int a,b;
           a = 0;
           b=1;
           String resultado = "";

           for (int i = 0; i<n;i++){
               resultado += a + " ";

               int fibo = a + b;

               a=b;
               b=fibo;

           }System.out.println(resultado.trim());

           sc.close();
        }
    }