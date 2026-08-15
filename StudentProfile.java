import java.util.Scanner;
public class StudentProfile{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter student's name:");
        String name=sc.nextLine();
        System.out.print("Enter roll.no:");
        int rollno=sc.nextInt();
        System.out.println("Enter marks for each subject:");
        System.out.println("Maths:");
        int marks1=sc.nextInt();
        System.out.print("Science:");
        int marks2=sc.nextInt();
        System.out.print("English:");
        int marks3=sc.nextInt();
        System.out.print("Social Science:");
        int marks4=sc.nextInt();
        System.out.print("Computer:");
        int marks5=sc.nextInt();
        int total=marks1+marks2+marks3+marks4+marks5;
        System.out.println("Total marks:"+total);
        float percentage=total/5.0f;
        System.out.println("Total percentage="+percentage);
        if(percentage>=40){
            System.out.println("Status:Pass");
        }else{
            System.out.println("Status:Fail!");
        }
        if(percentage>=90){
            System.out.println("Grade:A");
        }else if(percentage>=80){
            System.out.println("Grade:B");
        }else if(percentage>=70){
            System.out.println("Grade:C");
        }else if(percentage>=60){
            System.out.println("Grade:D");
        }else{
            System.out.println("Grade:F");
        }
        }
}