public class GradeCalculator {
 static double average(int a, int b, int c) {
  if(a<0||a>100||b<0||b>100||c<0||c>100){
    throw new IllegalArgumentExpection("marks must be between 0 and 100");
  }  
 return (a + b + c) / 3; // inspect the result type
 }
 public static void main(String[] args) {
 System.out.println(average(70, 80, 91));
 }
}