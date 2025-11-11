package org.fiche1;

public class PlaceOccupeeException extends RuntimeException {
    public PlaceOccupeeException(String message) {
        super(message);
    }
}
class  PlaceInexistanteException extends Exception{
    public PlaceInexistanteException(String message){
        super(message);
    }
}