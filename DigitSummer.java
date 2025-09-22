public class DigitSummer {

    public static void main(String[] args) {
        int number = 12345;
        int sum = 0;
        int tempNumber = number;

        System.out.println("Calculating the sum of digits for " + number + " with a loop...");


        System.out.println("The sum of the digits is: " + sumDigitsRecursive(tempNumber));
    }

   public static int sumDigitsRecursive(int number){
        if(number==0){
            return 0;
        }
        else{
            return (number%10)+sumDigitsRecursive(number/10);
        }
   }
}