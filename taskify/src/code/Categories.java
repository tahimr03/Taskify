package code;

import java.util.*;


//The Category class allows the user to choose a category (Work or Personal) for their planner entry.

public class Categories {

    private List<String> allCategories;

    String DEFAULT_CAT1= "Work";
    String DEFAULT_CAT2= "Personal";


    public Categories() {
        setAllCategories(new ArrayList<>());
        getAllCategories().add(DEFAULT_CAT1);
        getAllCategories().add(DEFAULT_CAT2);
    }


    //Prompts the user to choose a category and adds a planner entry based on the chosen category.
    public String catChoice() {
        while (true) {

            // Display current category options
            displayCategories();

            // Scanner to take user input
            Scanner prompt = new Scanner(System.in);

            // Prompt user to choose a category
            System.out.println("Select a category. Alternatively, enter 'custom' to make your own category:");
            String userInput = prompt.nextLine();

            // Accepts numbered category values
            for (int i = 0; i <= this.getAllCategories().size(); i++) {
                String value = String.valueOf(i);
                if (userInput.equals(value)) {
                    return this.getAllCategories().get(i - 1);
                }
            }
            // Accepts string name of a category
            for (String i : allCategories) {
                if (userInput.equalsIgnoreCase(i)) {
                    return userInput;
                }
            }
           if (userInput.equalsIgnoreCase("custom")) {
                return customCat();

            } else {
                System.out.println("That is not an existing category.");
            }
        }
    }

    private String customCat() {
        Scanner prompt = new Scanner(System.in);
        while (true) {
            System.out.println("Enter a name for your custom category: ");
            String customCat = prompt.nextLine();
            if (isValidCustomCat(customCat)) {
                addCat(customCat);
                return customCat;
            } else {
                System.out.println("That entry is invalid.");
            }
        }
    }

            public boolean isValidCustomCat(String userInput) {
                for (String category : getAllCategories()) {
                    if (userInput.equalsIgnoreCase(category)) {
                        return false;
                    }
                }
                return (!userInput.isEmpty() && !userInput.contains("@@@") && !userInput.equalsIgnoreCase("custom"));
            }
            public void addCat(String customCat) {
                getAllCategories().add(customCat);
            }

            public void displayCategories() {
                System.out.println("Categories:");
                for (int i = 0; i < getAllCategories().size(); i++) {
                    String value = String.valueOf(i + 1);
                    String option = value + ") " + getAllCategories().get(i);
                    System.out.println(option);
                }
            }

    public List<String> getAllCategories() {
        return allCategories;
    }

    public void setAllCategories(List<String> allCategories) {
        this.allCategories = allCategories;
    }
}
