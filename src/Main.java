/*Una aplicacion que simule un juego donde un jugador gana o pierde vidas.
el jugador inicia con 10 vidas y en cada turno ocurre un evento aleatorio, comprendido entre 1 y 6,
dependiendo el numero generado el jugador puede perder vidas, ganar vidas, sumar puntos o no recibir cambios,
el sistema debe tener un menu funcional que permita ver el estado del jugador asi como finalizar cuando el
jugador se quede sin vidas o decida salir
1 el jugador pierde 3 vidas
2 el jugador pierde 2 vidas
3 el jugador pierde 1 vida
4 no ocurre nada
5 el jugador gana 2 vidas
6 el jugador gana 3 vidas y 10 puntos
el jugador gana cuando los puntos lleguen a 100*/
import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    int v = 10, ea = 0, p = 0, o = 0, r = 0;
        Random rand = new Random();
        ea = rand.nextInt(6) + 1;
        Scanner lector = new Scanner(System.in);
        while (p < 100 && v > 0 ){
        System.out.println("""
                Iniciara con 10 vidas cada turno ocurre un evento aleatorio,
                donde puede ganar vidas o puntos, o perder las vidas
                gana el juego al llegar a los 100 puntos.
                Elija la opcion que quiere
                1. Jugar
                2. Consultar vidas
                3. Consultar puntos
                4.Salir 
                """);
        o = lector.nextInt();



            switch (o) {
                case 1:

                    ea = rand.nextInt(6) + 1;


                    if(ea == 1) {
                        System.out.println("Pierde 3 vidas");
                        v = v - 3;
                    }
                    if (ea == 2) {

                        System.out.println("Pierde 2 vidas");
                        v = v - 2;
                    }
                    if(ea == 3) {
                            System.out.println("Pierde 1 vida");
                            v = v - 1;
                    }



                    if(ea == 4) {
                        System.out.println("No ourre nada");
                    }


                    if (ea == 5) {
                        System.out.println("Gana 2 vidas");
                        v = v + 2;
                    }

                    if(ea == 6) {
                            System.out.println("Gana 1 vida y 10 puntos");
                            v = v + 1;
                            p = p + 10;
                    }

                        if (v <= 0) {
                            System.out.println("Ya no tiene mas vidas perdio.");
                        }
                        if (p >= 100) {

                            System.out.println("Tiene " + p + " puntos gano");
                        }

                        break;


                case 2:


                    System.out.println("Quedo con " + v + " vidas");
                    break;

                case 3:

                    System.out.println("Quedo con " + p + " puntos.");
                    break;

            }

            }
        }
    }
