package controller;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class Pessoa extends Thread {
    private static final int DISTANCIA = 200; // metros
    private Semaphore porta;
    private Random rand = new Random();

    public Pessoa(String nome, Semaphore porta) {
        super(nome);
        this.porta = porta;
    }

    @Override
    public void run() {
        try {
            int velocidade = rand.nextInt(3) + 4; // 4–6 m/s
            double tempoCaminhada = (double) DISTANCIA / velocidade;

            System.out.println(getName() + " começou a andar a " + velocidade + " m/s.");
            Thread.sleep((long) (tempoCaminhada * 1000));

            System.out.println(getName() + " chegou à porta.");

            porta.acquire();
            System.out.println(getName() + " está atravessando a porta.");

            int tempoAtravessar = rand.nextInt(2) + 1; // 1–2s
            Thread.sleep(tempoAtravessar * 1000);

            System.out.println(getName() + " atravessou a porta em " + tempoAtravessar + "s.");

            porta.release();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
