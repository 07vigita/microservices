package com.vigita.ServiceRegistry;

class A{
        public void display(){
            System.out.println("Hello from Class A display");

        }
    }
    class  B extends  A{

        @Override
        public void display() {
            System.out.println("");
        }
    }

    class D {
        public static void main(String[] args) {

        }
    }