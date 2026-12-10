/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Please enter a sentence:");
      String pig = sc.nextLine();
      System.out.println("Here's your sentence in Pig Latin!");
      while(pig.indexOf(" ") > -1){
         int n = pig.indexOf(" ");
         String p = pig.substring(0, 1);
         if("ariou".indexOf(p) > -1){
            System.out.print(pig.substring(0, n) + "-" + "way ");
         }
         else{
            String first = pig.substring(0, 1);
            pig = pig.substring(1);
            n--;
            p = p.substring(1);
            if("ariou".indexOf(p) > -1){
               System.out.print(pig.substring(0, n) + "-" + first + "ay ");
            }
            else{
               System.out.print(pig.substring(1, n) + "-" + pig.substring(0, 2) + "ay ");
            }
         }
         pig = pig.substring(n + 1);
      }
      System.out.println(pig);

   }
   public String findPig(String pig){
   while(pig.indexOf(" ") > -1){
         int n = pig.indexOf(" ");
         String p = pig.substring(0, 1);
         if("ariou".indexOf(p) > -1){
            System.out.print(pig.substring(0, n) + "-" + "way ");
         }
         else{
            String first = pig.substring(0, 1);
            pig = pig.substring(1);
            n--;
            p = p.substring(1);
            if("ariou".indexOf(p) > -1){
               System.out.print(pig.substring(0, n) + "-" + first + "ay ");
            }
            else{
               System.out.print(pig.substring(1, n) + "-" + pig.substring(0, 2) + "ay ");
            }
         }
         pig = pig.substring(n + 1);
      }
   }
}
// p.indexOf("ariou") > -1


//    while(pig.indexOf(" ") > -1){
      //    int n = pig.indexOf(" ");
      //    String p = pig.substring(0, 1);
      //    if("ariou".indexOf(p) > -1){
      //       System.out.print(pig.substring(0, n) + "-" + "way ");
      //    }
      //    else{
      //       String first = pig.substring(0, 1);
      //       pig = pig.substring(1);
      //       n--;
      //       p = p.substring(1);
      //       if("ariou".indexOf(p) > -1){
      //          System.out.print(pig.substring(0, n) + "-" + first + "ay ");
      //       }
      //       else{
      //          System.out.print(pig.substring(1, n) + "-" + pig.substring(0, 2) + "ay ");
      //       }
      //    }
      //    pig = pig.substring(n + 1);
      // }
      // System.out.println(pig);
