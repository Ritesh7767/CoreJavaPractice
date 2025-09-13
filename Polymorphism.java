class Animal {
    public void makeSound(){
        System.out.println("Animal is making sound");
    }
    public void dummyMethod(){
        System.out.println("hello from dummyMethod");
    }
}

class Bird extends Animal {
    @Override
    public void makeSound(){
        System.out.println("Bird is making sound");
    }
    public void fly(){
        System.out.println("Bird is flying");
    }
}

class Cat extends Animal {
    @Override
    public void makeSound(){
        System.out.println("Cat is making sound");
    }
}

class Vehicle {
    
}

public class Polymorphism {
    public static void main(String[] args){
        Animal pegion = new Bird();
        pegion.makeSound();
        pegion.dummyMethod();
        // pegion.fly();
    }
}