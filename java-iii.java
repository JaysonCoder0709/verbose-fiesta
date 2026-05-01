class Superclass
{
    int number = 56;
}

{
    int number = 96;
    void printNumber(){
        System.out.println(number);
    }
}

class main{
    public static void main(String[] args){
        Subclass sub = new Subclass();
        sub.printNumber();
    }
}