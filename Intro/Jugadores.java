

import java.util.Scanner;
public class Jugadores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("Ingrese id de jugador para observar posible fichaje (1,2 o 3)");
            int id = sc.nextInt();
            Jugador jugador = new Jugador();

            switch(id){
            case 1:
                jugador.name = "Fabian Martinez";
                jugador.dorsal = 14;
                jugador.altura = 180;
                jugador.equipo = "Millonarios FC";

                 System.out.println("Jugador: " + jugador.name + ", Dorsal: "+jugador.dorsal +", Altura: " + jugador.altura + " cm" + ", Equipo: " + jugador.equipo);

                break;
            case 2:
                jugador.name = "Radamel Falcao";
                jugador.dorsal = 9;
                jugador.altura = 177;
                jugador.equipo = "Millonarios FC";

                System.out.println("Jugador: " + jugador.name + ", Dorsal: "+jugador.dorsal +", Altura: " + jugador.altura + " cm" + ", Equipo: " + jugador.equipo);

                break;
            case 3:
                jugador.name = "Rodrigo Contreras";
                jugador.dorsal = 27;
                jugador.altura = 182;
                jugador.equipo = "Millonarios FC";

                System.out.println("Jugador: " + jugador.name + ", Dorsal: "+jugador.dorsal +", Altura: " + jugador.altura + " cm" + ", Equipo: " + jugador.equipo);
                       
                break;
            default:
                System.out.println("Jugador no existe");
            }

        }
    }

}