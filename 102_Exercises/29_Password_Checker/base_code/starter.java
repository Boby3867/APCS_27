import java.util.*;
import java.io.*;


class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
        int a = 0;
        int b = 0;
        int c = 0;
        int d = 0;
        int pool = 0;
        while(true){
            if(passwords[pool].length() <= 8 && checkSymbols(passwords[pool])){
                c++;
            }
            else if(checkSymbols(passwords[pool])){
                b++;
            }
            else if(passwords[pool].length() <= 8){
                a++;
            }
            else{
                d++;
            }
            pool++;
            if(pool > passwords.length - 1){
                break;
            }
        }
        System.out.println("There are " + a + " passwords of strength 1 with 8 or more characters.");
        System.out.println("There are " + b + " passwords of strength 2 with a special symbol.");
        System.out.println("There are " + c + " passwords of strength 3 with both strength 1 and 2.");
        System.out.println("There are " + d + " passwords with no strength.");       
	}
    public static boolean checkSymbols(String line){
    String [] arr = new String[]{"!", "@", "#", "$", "%", "^", "&", "*"};
    for(int i = 0; i < arr.length; i++){
        if(line.indexOf(arr[i]) != -1) return false;
    }
    return true;
    }
}
