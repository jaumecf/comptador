package org.example;

class Comptador {
    private int valor = 0;

    public synchronized void incrementa() {
        valor++;
    }

    public synchronized void decrementa() {
        valor--;
    }

    public int getValor() {
        return valor;
    }
}

class Incrementador extends Thread {
    private Comptador c;

    public Incrementador(Comptador c) {
        this.c = c;
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            c.incrementa();
            try { Thread.sleep(1); } catch (InterruptedException e) {}
        }
    }
}

class Decrementador extends Thread {
    private Comptador c;

    public Decrementador(Comptador c) {
        this.c = c;
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            c.decrementa();
            try { Thread.sleep(1); } catch (InterruptedException e) {}
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Comptador c = new Comptador();
        Incrementador inc = new Incrementador(c);
        Decrementador dec = new Decrementador(c);
        System.out.println("Valor inicial del comptador: " + c.getValor());

        inc.start();
        dec.start();

        inc.join();
        dec.join();

        System.out.println("Valor final del comptador: " + c.getValor());
    }
}
