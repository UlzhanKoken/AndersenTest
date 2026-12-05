//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

//Make up an algorithm
//If the entered number is greater than 7, then print “Hello”
//If the entered name matches “John”, then output “Hello, John”, if not, then output "There is no such name"
//There is a numeric array at the input, it is necessary to output array elements that are multiples of 3


import java.util.Scanner;
void main() {
    //If the entered number is greater than 7, then print “Hello”
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number");
    int n = sc.nextInt();
    sc.nextLine();
    if(n>7){
        System.out.println("Hello");
    }

    //If the entered name matches “John”, then output “Hello, John”, if not, then output "There is no such name"
    System.out.println("Enter your name");
    String name = sc.nextLine();
    if (name == "John") {
        System.out.println("Hello, John");
    }else{
        System.out.println("There is no such name");
    }

    //There is a numeric array at the input, it is necessary to output array elements that are multiples of 3
    System.out.println("Enter the length of the array");
    int l = sc.nextInt();
    int arr[] = new int[l];
    System.out.println("Enter array elements ");
    for(int i=0; i<l; i++){
        arr[i] = sc.nextInt();
    }
    System.out.println("Entered array elements");
    for(int i=0; i<l; i++){
        if(arr[i]%3==0){
            System.out.println(arr[i]);
        }
    }


//    part 2
//    Answer the questions
//    Given bracket sequence:  [((())()(())]]
//    Can this sequence be considered correct?  ===== NO, this is incorrect
//    If the answer to the previous question is “no”, then what needs to be changed in it to make it correct?
//     [ (    (())   ()   (())       ] -- delete one ] in the end and one ( which is second

}

