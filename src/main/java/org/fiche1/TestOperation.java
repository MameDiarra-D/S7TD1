package org.fiche1;

public class TestOperation {
    public static void main(String[] args) {

        Operation op1 = new Operation(10, 5);
        System.out.println("Quotient : " + op1.quotient());
        try {
            System.out.println("Racine de la somme : " + op1.racineDeLaSomme());
            System.out.println("Est divisible : " + op1.estDivisible());
        } catch (OperationException e) {
            System.out.println("Exception : " + e.getMessage());
        }

    }
}
