public class Mammals {
    int age;
    Mammals(int age){
        age = age;
    }

    public static void main(String[] args){
        Mammals obj = new Mammals(24);
        System.out.println("obj.age = " + obj.age);
    }
}
