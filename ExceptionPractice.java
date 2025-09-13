import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.Arrays;

class PositiveNumberException extends Exception {

    PositiveNumberException(String message) {
        super(message);
    }
}

class FileLengthException extends Exception {

    FileLengthException(String message) {
        super(message);
    }
    
}

class DuplicateException extends Exception {

    DuplicateException(String message) {
        super(message);
    }
}

public class ExceptionPractice {

    public static boolean checkEven(int num){
        if (num % 2 != 0) throw new IllegalArgumentException("Number is odd");
        return true; 
    }    

    public static void tryNumber(int num){
        try {
            checkEven(num);
            System.out.println("Number is even");
        } catch (Exception e) {
            System.out.println("Number is odd");
        } finally {
            System.out.println("Method completed");
        }
    }

    public static void fileReader(String filename) throws FileNotFoundException {

        File file = new File(filename);
        Scanner scanner = new Scanner(file);

        while(scanner.hasNextLine()){
            String content = scanner.nextLine();
            System.out.println(content);
        }
        scanner.close();
    }

    public static void hasPositiveNumber(String filename) throws FileNotFoundException, PositiveNumberException {
        File file = new File(filename);

        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()){
            int number = Integer.parseInt(scanner.nextLine());
            if (number < 0) throw new PositiveNumberException("Positive number found");
        }
        scanner.close();

    }

    public static void containsDuplicate(int[] arr) throws DuplicateException {
        Set<Integer> set = new HashSet<>();

        for(int ele: arr){
            set.add(ele);
        }

        if (set.size() != arr.length) throw new DuplicateException("Array contains duplicate");
    }

    public static void fileStatus(String filename) throws FileLengthException, FileNotFoundException{
        File file = new File(filename);

        if (file.length() == 0) throw new FileLengthException("File is empty");
        
    }

    public static void main(String[] args) {

        // try {
        //     fileReader("ritesh.txt");
        // } catch (Exception e) {
        //     System.out.println(e.getMessage());
        // }    

        // try {
        //     hasPositiveNumber("riteshh.txt");
        //     System.out.println("file does not have positive number");
        // } catch (FileNotFoundException e){
        //     System.out.println(e.getMessage());
        // } catch (PositiveNumberException e){
        //     System.out.println(e.getMessage());
        // } catch (Exception e){
        //     System.out.println(e.getMessage());
        // }

        // int[] arr = {3,3,4,2,2,1};
        int[] arr = {1,2,3,4,5,6};

        try {
            containsDuplicate(arr);
        } catch (DuplicateException e){
            System.out.println(e.getMessage());
        }

        // File file = new File("ritesh.txt");
        // System.out.println(file.length());
        
        try {
            fileStatus("ritesh.txt");
            System.out.println("File is not empty");
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (FileLengthException e){
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}