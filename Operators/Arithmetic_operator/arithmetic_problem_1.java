package Operators.Arithmetic_operator;

class arithmetic_problem_1 {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.println("Enter value of a");
        int a = sc.nextInt();

        System.out.println("Enter value of b");
        int b = sc.nextInt();

        int c = a + b;
        System.out.println("a + b = " + c);

        int d = a - b;
        System.out.println("a - b = " + d);

        int e = a * b;
        System.out.println("a * b = " + e);

        int f = a / b;
        System.out.println("a / b = " + f);

        sc.close();
    }
}