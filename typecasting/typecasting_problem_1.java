package typecasting;

class typecasting_problem_1 {

public static void main(String[] args) {
String x = "125";
int z = Integer.parseInt(x);
int Sum = 0;
for(int i = 0; i < x.length(); i++){
    int digit = x.charAt(i) - '0';
    Sum += digit;
    }
System.out.println(Sum);
}

}
