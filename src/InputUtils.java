import java.util.Scanner;

public final class InputUtils {
    private final  static Scanner sc = new Scanner(System.in);

    private  InputUtils(){}

    public  static  String getString(String prompt){
        System.out.println(prompt);
        return   sc.nextLine().trim();

    }

    public  static int getInt(String prompt){
        while (true) {
            System.out.println(prompt);
            try{
                return Integer.parseInt(sc.nextLine().trim());
            }
            catch (NumberFormatException e){
                System.out.println("Please enter valid number!");
            }



        }
    }

    public  static double getDouble(String prompt){
        while (true) {
            System.out.println(prompt);
            try{
                return Double.parseDouble(sc.nextLine().trim());
            }
            catch (NumberFormatException e){
                System.out.println("Please enter valid number!");
            }



        }
    }
}
