import java.util.Scanner;
public class array1{
	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	System.out.println("¿Cuantos numeros deseas ingresar?");
	int tamaño= sc.nextInt();
	int numero[]=new int[tamaño];
	for(int i=0;i<tamaño;i++){
	   System.out.println("Ingresa el numero "+(i+1));
	   numero[i]=sc.nextInt();
	   } 
	System.out.println();
	for (int j=0;j<tamaño;j++){
	   System.out.println("El numero "+(j+1)+" es:");
	   System.out.println(numero[j]);
	   }
	}
}