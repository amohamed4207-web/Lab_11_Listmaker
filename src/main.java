import java.util.ArrayList;
import java.util.Scanner;

public class main {


    private static ArrayList<String> myArrList = new ArrayList<>();
    private static Scanner pipe = new Scanner(System.in);

    public static void main(String[] args) {
        final String menu = "A - Add  D - Delete  I - Insert  P - Print  Q - Quit";
        boolean quit = false;
        String command = "";

        do {
            displayList();
            command = SafeInput.getRegExString(pipe, menu, "[AaDdIiPpQq]");

            switch (command.toUpperCase()) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":

                    break;
                case "Q":
                    if (SafeInput.getYNConfirm(pipe, "Are you sure you want to quit?")) {
                        quit = true;
                    }
                    break;
            }
        } while (!quit);

        System.out.println("Program terminated. Goodbye!");
    }


    private static void displayList() {
        System.out.println("\n==================================================");
        if (myArrList.isEmpty()) {
            System.out.println("\tThe list is currently empty.");
        } else {
            for (int i = 0; i < myArrList.size(); i++) {

                System.out.printf("\t%d. %s\n", i + 1, myArrList.get(i));
            }
        }
        System.out.println("==================================================");
    }


    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(pipe, "Enter the item to add to the list");
        myArrList.add(item);
    }


    private static void deleteItem() {
        if (myArrList.isEmpty()) {
            System.out.println("The list is empty. Nothing to delete.");
            return;
        }

        int index = SafeInput.getRangedInt(pipe, "Enter the item number to delete", 1, myArrList.size());

        myArrList.remove(index - 1);
    }


    private static void insertItem() {
        String item = SafeInput.getNonZeroLenString(pipe, "Enter the item to insert");


        int maxRange = myArrList.isEmpty() ? 1 : myArrList.size() + 1;
        int position = SafeInput.getRangedInt(pipe, "Enter the position number for this item", 1, maxRange);

        myArrList.add(position - 1, item);
    }
}