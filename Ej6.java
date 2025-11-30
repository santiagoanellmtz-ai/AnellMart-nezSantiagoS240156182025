import java.util.Scanner;
public class Ej6{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int aprobados=0,reprobados=0;
	double sum=0,cal;
	for(int i=1;i<=5;i++){
	System.out.println("Ingrese las calificaciones de los alumnos");
	System.out.println("Calificacion del alumno " + i + ": ");
	cal=sc.nextInt();
		if(cal>=6){
		aprobados++;
		}
		else{
		reprobados++;
		}
	sum+=cal;
	}
	double prom=sum/5;
	System.out.println("Total de aprobados:  " + aprobados);
	System.out.println("Total de reprobados:  " + reprobados);
	System.out.println("Promedio del grupo:  " + prom);
	}
}