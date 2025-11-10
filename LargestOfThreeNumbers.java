// solution 1 using only if and else 
public class LargestOfThreeNumbers {
    public static void main(String[] args) {
        int num1=100;
        int num2=200;
        int num3=300;
        if(num1>num2){
            if(num1>num3){
                System.out.println("num1 is largest");
            }
            else{
                System.out.println("num3 is largest");
            }
        }
        else{
            if(num2>num3){
                System.out.println("num2 is largest");
            }
            else{
                System.out.println("num3 is largest");
            }

        }
    }
}


//solution 2 use && operator

// public class LargestOfThreeNumbers {
//     public static void main(String[] args) {
//         int num1=1000;
//         int num2=200;
//         int num3=30;
//         if(num1>num2 && num1>num3){
//             System.out.println("num1 is largest");
//         }
//         else if(num2>num3 && num2>num1){
//             System.out.println("num2 is largest");
//         }
//         else{
//             System.out.println("num3 is largest");
//         }
//     }
// }




// solution 3 using Math function
// public class LargestOfThreeNumbers {
//     public static void main(String[] args) {
//         int num1=100;
//         int num2=200;
//         int num3=300;
//         int largest=Math.max(num1, Math.max(num2,num3));
//         System.out.println(largest);
//     }
// }
