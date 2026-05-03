import java.io.*;
import java.util.*;
public class SistemaNotasArchivo {
 public static void main(String[] args) throws Exception {
 File archivo = new File("estudiantes.txt");
 Scanner sc = new Scanner(archivo);
 int total=0, aprobados=0;
 double suma=0;
 while (sc.hasNext()) {
 String nombre = sc.next();
 double n1=sc.nextDouble(), n2=sc.nextDouble(), n3=sc.nextDouble();
 double promedio = (n1+n2+n3)/3.0;
 if (promedio >= 7) aprobados++;
 suma += promedio;
 total++;
 }
 System.out.println("Promedio general: "+(suma/total));
 sc.close();
 }
}
