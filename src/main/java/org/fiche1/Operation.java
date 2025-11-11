package org.fiche1;

public class Operation {
    private int a;
    private int b;

    public Operation() {
        this.a = 0;
        this.b = 0;
    }

    public Operation(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public double quotient()  {
       try {
           if (b == 0) {
               throw new OperationException("Erreur : division par zéro interdite !");
           }
       } catch (OperationException e) {}

        return (double) a / b;
    }

    public double racineDeLaSomme() throws OperationException {
        int somme = a + b;
        if (somme < 0) {
            throw new OperationException("Erreur : somme négative, racine carrée impossible !");
        }
        return Math.sqrt(somme);
    }

    public boolean estDivisible() throws OperationException {
        if (a <= 0 || b <= 0) {
            throw new OperationException("Erreur : les deux attributs doivent être positifs et non nuls !");
        }
        return (a % b == 0);
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }
}

