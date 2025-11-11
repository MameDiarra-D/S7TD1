package org.fiche1;

public class Exception1 extends Exception {

    Exception1(String s) { super(s); }
  }
  class Exception2 extends Exception {

    Exception2(String s) { super(s); }
  }
  class Exception3 extends Exception1 {
    Exception3(String s) { super(s); }
  }