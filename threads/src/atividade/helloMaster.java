package atividade;

import modelo.helloFromThread;

public class helloMaster {

    public void letsGetHellos(int j){
        Thread[] vetor = new Thread[j]; 
        for(int i=0 ;i < j;i++){
            vetor[i] = new Thread(new helloFromThread(i));
            vetor[i].start();
        }

        System.out.println("Threads criadas!");
    }
}
