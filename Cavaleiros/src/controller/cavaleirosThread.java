package controller;

import java.util.concurrent.Semaphore;

public class cavaleirosThread extends Thread {
    
    private final Semaphore semaforo;
    
    private int distancia;
    private int velocidade;
    private final int id;
    private static int tocha = 1;
    private static int pedra = 1;
    private static int posicao;
    private boolean bonus;
    private static int[] portas = {1, 2, 3, 4};
    private static int portaVencedora = (int)(Math.random() * 4 + 1);
    
    public cavaleirosThread(int id, Semaphore semaforo){
        this.id = id;
        this.semaforo = semaforo;
        this.distancia = 0;
        this.velocidade = (int)(Math.random() * 3 + 2);
        this.bonus = false;
        
    }
    
    public void run(){
        while(distancia < 2000){
            caminhar();
        }        
        try{
            semaforo.acquire();
            escolhaPorta();
        } catch(Exception e){
            System.err.println(e.getMessage());
        } finally{
            semaforo.release();
        }   
    }
    
    private void caminhar(){
        try{
            distancia += velocidade;
            if(!this.bonus){
                if ((distancia >= 500) && (distancia < 504)){
                this.bonus = getTocha(this.bonus);
                System.out.println("O cavaleiro " + this.id + " pegou a tocha");
                }
                if ((distancia >= 1500) && (distancia < 1504)){
                    this.bonus = getPedra(this.bonus);
                    System.out.println("O cavaleiro " + this.id + " pegou a pedra");
                }
                if(this.bonus){
                    velocidade += 2;
                }
            }
            System.out.println("O cavaleiro " + id + " andou " + distancia + "m.");
            Thread.sleep(50);  
        } catch (Exception e){
            System.err.println(e.getMessage());
        }                    
    }
    
    private boolean getTocha(boolean bonus){
        if((tocha == 1) && !bonus){
            tocha = 0;
            return true;
        }
        return false;
    }
    
    private boolean getPedra(boolean bonus){
        if((pedra == 1) && !bonus){
            pedra = 0;
            return true;
        }
        return false;
    } 
    
    private void escolhaPorta(){
        int index;
        posicao++;
        do{
            index = (int)(Math.random() * 4);
        } while(portas[index] != 0);
        if(portas[index] == portaVencedora){
            System.out.println("O cavaleiro " + this.id + " foi o "+ posicao + "º a chegar e saiu da masmorra");
        }
        else{
            System.out.println("O cavaleiro " + this.id + " foi o "+ posicao + "º e foi devorado por um monstro");
        }
        portas[index] = 0;
    }
}
