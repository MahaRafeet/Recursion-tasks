public class CharacterCounter {

    public static void main(String[] args) {
        String sentence = "recursion is replacing the repetition of loops";
        char target = 'r';
        int count = 0;

        System.out.println("Counting occurrences of '" + target + "' with a loop...");



        System.out.println("The character '" + target + "' appears " +countCharRecursive(sentence,target,0) + " times.");
    }

   public static int countCharRecursive(String text, char target, int index){
        if(index == text.length()){
            return 0;

        }
        else{
           int count= text.charAt(index) == target ? 1:0;
           return count+countCharRecursive(text,target,index+1);

        }
   }
}