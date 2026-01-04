public class task4 {
    public void main(String[] args){

    }
}

class Entity4t {
    public void move(){
        System.out.println("I am moving");
    }

    public void eat(){
        System.out.println("I am eating");
    }
}

class Human4t extends Entity4t{
    public void speak(){
        System.out.println("I am speaking");
    }
}

class JavaDeveloper4t extends Human4t{
    public void code(){
        System.out.println("I know how to communicate in Java.");
    }
}
