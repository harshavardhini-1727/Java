// //import java.util.*;
// public class Construct {
//   public static void main(String[] args) {
//         Main obj = new Main();
//         Main obj1 = new Main(30);
//         System.out.println(obj.getAge());
//         System.out.println(obj1.getAge());

//         //obj.setAge(30);

//     }
// }

// class Main{
//     private int age;

//     public Main()
//     {
//         //System.out.println("in Constructor");

//         age = 45;
//     }

//     //overloading constructor
//     public Main(int n)
//     {
//        age = n;
//     }
//     public int getAge(){
//          return age;
//     }

//     public void setAge(int age){
//         this.age = age;
//     }
// }


//anonymous object

public class Construct{
    public static void main(String[] args) {
        new Main().show();
    }
}

class Main{
    public Main()
    {
       System.out.println("Object created");
    }
    public void show()
    {
        System.out.println("In Main Show");
    }
}


