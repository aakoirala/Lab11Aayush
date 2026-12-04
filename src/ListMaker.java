import java.util.Arrays;
import java.util.Scanner;
import java.util.ArrayList;

public class ListMaker {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<String>();
        list.addAll(Arrays.asList("test1", "test2", "test3", "test4", "test5", "test6", "test7", "test8", "test9", "test10"));

        String userOption;
        String userPrompt = "\nChoose an option from the menu\n A - Add an item to the list\n D - Delete an item from the list\n P - Print the list";
        String userAction;
        String value;

        int index;

        System.out.println("Welcome to List Maker!");
        System.out.println("Current List: ");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " - " + list.get(i));
        }

        System.out.println();

        do {
            System.out.println(userPrompt);
            userAction = InputHelper.getRegExString(scan, " Q - Quit the program", "[AaDdPpQq]");

            if (userAction.equalsIgnoreCase("A") {


            } else if (userAction.equalsIgnoreCase("D") {

            } else if (userAction.equalsIgnoreCase("P") {

            }
        } while(!userAction.equalsIgnoreCase("Q"));

    }

    public static void addMethod (Scanner scan, String value) {
        value = InputHelper.getNonZeroLenString(scan, "What do you want to add to the list?");
    }

    public static void deleteMethod (Scanner scan, int index) {
        index = InputHelper.getPositiveNonZeroInt(scan, "What index would you like to delete?");
    }

    public static void printMethod (Scanner scan, String print) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " - " + list.get(i));
        }

        System.out.println();
    }

    public static void quitMethod (Scanner scan, boolean YN) {

    }
}
