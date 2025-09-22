import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InputCollector {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String>currenrList=new ArrayList<>();
        System.out.println(collectInputsRecursive(scanner,currenrList));

        scanner.close();


    }

 public static List<String> collectInputsRecursive(Scanner sc, List<String> currentList) {
     System.out.print("Enter allergies one by one. Press 'q' to quit :");
     String userInput = sc.nextLine();
     if (userInput.equals("q")) {
         return currentList;
     } else {
         currentList.add(userInput);
       return collectInputsRecursive(sc, currentList);

     }
 }

}