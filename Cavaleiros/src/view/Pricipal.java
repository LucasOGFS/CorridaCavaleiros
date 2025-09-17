package view;

import controller.cavaleirosThread;
import java.util.concurrent.Semaphore;

public class Pricipal {
    public static void main(String[] args){
        Semaphore semaforo = new Semaphore(1);
        for(int i = 1; i <= 4; i++){
            cavaleirosThread cavaleiro = new cavaleirosThread(i, semaforo);
            cavaleiro.start();
        }
    }
    
}
