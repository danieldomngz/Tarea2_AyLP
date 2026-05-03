import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Productos {
    public static void main(String[] args) {
File archivo = new File("productos.txt");
if(!archivo.exists()){
System.out.println("Error: el archivo no existe.");
return;
}
float subtotal=0, total=0, pMayor=0, precioP=0;
String prodMayor=null;
try{
Scanner scan = new Scanner(archivo);
while (scan.hasNext()) {
String producto = scan.next();
float precio = scan.nextFloat();
int cantidad = scan.nextInt();

precioP = precio*cantidad;
subtotal += precioP;

if(precioP>pMayor){
    pMayor=precioP;
    prodMayor=producto;
}
System.out.println("Producto: " + producto);
System.out.println("Precio: " + precio);
System.out.println("Cantidad: " + cantidad);
System.out.println("--------------------------");
}
total=subtotal+subtotal*0.15f;
scan.close();
System.out.println("Subtotal: " + subtotal);
System.out.println("Total: " + total);
System.out.println("Producto mayor: " + prodMayor + " " + pMayor);

}catch(FileNotFoundException e){
    System.out.println("Error al leer el archivo. ");
}
    }
}