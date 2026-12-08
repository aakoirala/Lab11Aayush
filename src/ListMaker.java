import java.util.Arrays;
import java.util.Scanner;
import java.util.ArrayList;

public class ListMaker {

    private static ArrayList<String> list = new ArrayList<String>();

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        list.addAll(Arrays.asList("test1", "test2", "test3", "test4", "test5", "test6", "test7", "test8", "test9", "test10"));

        String userPrompt = "\nChoose an option from the menu\n A - Add an item to the list\n D - Delete an item from the list\n P - Print the list";
        String userAction;

        boolean quitChoice = false;

        System.out.println("Welcome to List Maker!");
        System.out.println("Current List: ");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " - " + list.get(i));
        }

        System.out.println();

        do {
            printMethod();
            System.out.println(userPrompt);
            userAction = InputHelper.getRegExString(scan, " Q - Quit the program", "[AaDdPpQq]");

            if (userAction.equalsIgnoreCase("A")) {
                addMethod(scan);
            } else if (userAction.equalsIgnoreCase("D")) {
                deleteMethod(scan);
            } else if (userAction.equalsIgnoreCase("P")) {
                printMethod();
            } else if (userAction.equalsIgnoreCase("Q")) {
                quitChoice = quitMethod(scan);
            }
        } while(!quitChoice);
    }

    public static void addMethod (Scanner scan) {
        String value = InputHelper.getNonZeroLenString(scan, "What do you want to add to the list?");
        list.add(value);
    }

    public static void deleteMethod (Scanner scan) {
        if (list.isEmpty()) {
            System.out.println("List is empty");
            return;
        }

        int index = InputHelper.getRangedInt(scan, "What index would you like to delete?", 0, list.size() - 1);
        list.remove(index);
    }

    public static void printMethod () {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " - " + list.get(i));
        }
        System.out.println();
    }

    public static boolean quitMethod (Scanner scan) {
        return InputHelper.getYNConfirm(scan, "Are you sure you want to quit? [Y/N]");
    }
}