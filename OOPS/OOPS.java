
public class OOPS {
    public static void main(String[] args) {
        // Pen p1 = new Pen(); // Created a pen object p1
        // p1.setColor("Blue");
        // System.out.println(p1.getColor());
        // p1.setTip(5);
        // System.out.println(p1.getTip());
        // p1.setColor("Yellow");
        // System.out.println(p1.getColor());

        // BankAccount myAcc = new BankAccount();
        // myAcc.username = "Kumaresh Jana";
        // myAcc.setPassword("Kumaresh");

        student S1 = new student();

        S1.name = "Kumaresh";
        S1.rollNo = 29;
        S1.Password = "Kumar";

        S1.marks[0] = 100;
        S1.marks[1] = 90;
        S1.marks[2] = 80;

        student S2 = new student(S1);
        S2.Password = "xyz";
        S1.marks[2] = 100;
        for(int i=0; i<3;i++) {
            System.out.println(S2.marks[i]);
        }   
    }
}

// class BankAccount {
//     public String username;
//     private String password;
//     public void setPassword(String pwd) {
//         password = pwd;
//     }

// }

class student {
    String name;
    int rollNo;
    String Password;
    int marks[];

    // Constructor
    student() {
        System.out.println();
    }
    public student(String name) {
        this.name = name;
    }

    // Shallow Copy Constructor

    // student(student S1) {
    //     this.name = S1.name;
    //     this.rollNo = S1.rollNo;
    // }

    // Deep Copy Constructor

    student (student S1) {
        marks = new int[3];
        this.name = S1.name;
        this.rollNo = S1.rollNo;
        for(int i=0; i<3; i++) {
            this.marks[i] = S1.marks[i];
        }

    }

    
}

class Pen {
    private String color;
    private int tip;

    // Getters

    String getColor() {
        return this.color;
    }
    int getTip() {
        return this.tip;
    }

    // Setters

    void setColor(String newColor) {
        color = newColor;
    }
    void setTip(int newTip) {
        tip = newTip;
    }
}

// class Student {
//     striing name;
//     int age;
//     float percentage;

//     void calcPrcnt(int phy, int math, int chem) {
//         percentage = (phy+chem+math)/3;
//     }
// }


