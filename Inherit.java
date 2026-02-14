// class Calc{
//     public int add(int n1, int n2)
//     {
//         return n1 + n2;
//     }
//     public int sub(int n1, int n2)
//     {
//         return n1 - n2;
//     }
//     public int mul(int n1, int n2)
//     {
//         return n1 * n2;
//     }
//     public int div(int n1, int n2)
//     {
//         return n1 / n2;
//     }
// }


// class AdvClass extends Calc
// {
//     public int mod(int n1, int n2)
//     {
//         return n1 % n2;
//     }
// }

// class VeryAdvClass extends AdvClass
// {
//    public double pow(int n1, int n2)
//    {
//       return Math.pow(n1,n2);
//    }
// }


// public class Inherit {
//     public static void main(String[] args) {
//         VeryAdvClass obj = new VeryAdvClass();
//         int r1 = obj.add(5,4);
//         int r2 = obj.sub(5,4);
//         int r3 = obj.mul(5,5);
//         int r4 = obj.div(4,2);
//         int r5 = obj.mod(4,2);
//         double r6 = obj.pow(4,2);

//         System.out.println(r1 + " " + r2 + " " + r3 + " " + r4 + " " + r5 + " " + r6);
//     }
// }

// class A
// {
//     //it has show method
//     //it has y() method also 
// }

// class B 
// {
//    //it has x() method 
//    //long with that it has y() method also 
// }

// class C extends A //along with b
// {
//     public int show(int n1, int n2)
//     {
//         return n1 - n2;
//     }
//    //tis method wants to access the y() method from which it has to implement
//    //so thats y java does not support te multiinheritence at all
// }

// public class Inherit{
//     public static void main(String[] args) {
//         C obj = new C();
//         int r1 = obj.show(5,6);
//         System.out.println(r1);
//     }
// }

// //java does not support multiple inheritence