import java.util.Scanner;
public class Productos{
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);
        final float IVA = .16f;
        float producto1f;
        float producto2f;
        float producto3f;
        float resultado;
        float resultado2;
        float resultadofinal;


        System.out.println("ingrese el precio de su primer producto");
        float producto1 = scanner.nextFloat();
        System.out.println("ingrese el precio de su segundo producto");
        float producto2 = scanner.nextFloat();
        System.out.println("ingrese el precio de su tercer producto");
        float producto3 = scanner.nextFloat();
        resultado=producto1 + producto2 + producto3;
        System.out.println("el precio final sin iva es"+ resultado);
        resultado2=resultado*IVA;
        resultadofinal=resultado+resultado2;
        System.out.println("el precio final con iva es"+ resultadofinal);

        

        
       
        












    }












} 