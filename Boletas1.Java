//Java
public class Boletas1 {
public static void main(String[] args) { 
double calificacion1 = 8.5; 
double calificacion2 = 8;
double calificacion3 = 7;
double calificacion4 = 10;
double calificacion5 = 6.5;

String materia1= ("Practica profesional 1 "); 
String materia2= ("Formacion Humana y Ciudadana ");
String materia3= ("Datamining y Datawarehousing "); 
String materia4= ("Programacion Orientada a Objetos ");
String materia5= ("Electronica ");

String alumno=("Armando");
System.out.println("------------------------------------------------------"); 
System.out.println("Boleta de calificasion final");
System.out.println("------------------------------------------------------");

System.out.println("Universidad Valle de Grijalva");
System.out.println("------------------------------------------------------");
System.out.println("Alumno:" + alumno);
System.out.println("------------------------------------------------------");

System.out.println("Materias:");
String [] materias={materia1,materia2,materia3,materia4,materia5};

double [] calificasiones={calificacion1,calificacion2,calificacion3,calificacion4,calificacion5};

for (int i = 0; i < materias.length; i++) {
System.out.println(materias[i] + ": " + calificasiones[i]);
}
System.out.println("------------------------------------------------------");

System.out.println("Promedio Final:");
double x = (calificacion1 + calificacion2 + calificacion3 + calificacion4 + calificacion5);
double y = x/5;

if (y>= 6){ System.out.println("Aprobado:" + y); 
}else{ 
System.out.println("Reprobado:" + y); }

if (y >= 10){ System.out.println("Exelente:" + y); 
}else{
System.out.println(""); }

}
}












