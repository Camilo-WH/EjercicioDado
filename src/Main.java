import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random aleatorio=new Random();
        int a,b,sumaD1=0,sumaD2=0,c,sumaD3=0;
        for(int x=1;x<=20;x++){
            a=aleatorio.nextInt((6-1)+1)+1;
            b=aleatorio.nextInt((6-1)+1)+1;
            c=aleatorio.nextInt((6-1)+1)+1;
            sumaD1+=a;
            sumaD2+=b;
            sumaD3+=c;
            System.out.println("La suma del dado 1 es:"+sumaD1);
            System.out.println("La suma del dado 2 es:"+sumaD2);
            System.out.println("La suma del dado 3 es:"+sumaD3);
        }
        
        if(sumaD1==sumaD2 && sumaD2==sumaD3) {
            System.out.println("Empate");
        }  if (sumaD1>sumaD2 || sumaD1>sumaD3) {
            if (sumaD1>sumaD2 && sumaD1>sumaD3){
                System.out.println("Dado 1 Gana");
            }
            else{
                System.out.println("Dado 1 Segunda posicion");
            }
        }
        else{
            System.out.println("Dado 1 tercera posicion");
        }
        if (sumaD2>sumaD1 || sumaD2>sumaD3) {
            if (sumaD2>sumaD1 && sumaD2>sumaD3){
                System.out.println("Dado 2 Gana");
            }
            else{
                System.out.println("Dado 2 Segunda posicion");
            }
        }
        else{
            System.out.println("Dado 2 tercera posicion");
        }
        if (sumaD3>sumaD1 || sumaD3>sumaD2) {
            if (sumaD3>sumaD2 && sumaD3>sumaD1){
                System.out.println("Dado 3 Gana");
            }
            else{
                System.out.println("Dado 3 Segunda posicion");
            }
        }
        else{
            System.out.println("Dado 3 tercera posicion");
        }


    }
    }