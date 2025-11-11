package org.fiche1;

public class InexistantMembreException extends Exception {
    public InexistantMembreException(String message) {
        super(message);
    }
}

 class IdentifiantExistantException extends Exception {
    public IdentifiantExistantException(String message) {
        super(message);
    }
}


