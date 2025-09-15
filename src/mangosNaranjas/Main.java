package mangosNaranjas;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//system in lee entrada estandar

		//nextInt lee el siguiente valor que el usuario teclee y lo convierte en int
        System.out.print("Ingresa el número de mangos: ");
        int mangos = sc.nextInt();

        System.out.print("Ingresa el número de naranjas: ");
        int naranjas = sc.nextInt();

        //se manda llamar .imprimir que se definio en la clase mangosNaranjas
        MangosNaranjas cajas = new MangosNaranjas(mangos, naranjas);
        cajas.imprimir();
        sc.close();
	}

}
