import java.util.Scanner;

public class EveryThingFishy
{
    // Constant variables for prices of menu items and extras
    final static double LARGE_HAKE_FISH_COST = 100;
    final static double FISH_BURGER_COST = 85;
    final static double SALAD_COST = 10;
    final static double CHIPS_COST = 5;
    final static double SPICE_COST = 2;
    
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        // Declaring variables for menu choice, extras, amounts, payment, and change
        int choice;
        char extras;
        double amountDue = 0.0;
        double payment = 0.0;
        double change = 0.0;
        
        // Display menu and allow the user to select an item
        System.out.println("Please enter a code below:");
        System.out.println("---------------------------");
        System.out.print("1 - to buy large fish\n"+
                         "2 - to buy fish burger\n\n");
        
        // Loop to handle invalid input for menu selection
        while (true) 
        {
            System.out.print("Your Choice: ");
            if (sc.hasNextInt()) 
            {
                choice = sc.nextInt();
                if (choice == 1 || choice == 2) 
                {
                    break; // Valid input, exit loop
                }
                else 
                {
                    // Handle invalid menu selection
                    System.out.println(choice + " is invalid code. Please enter valid code\n"+
                                      "1 - to buy large fish\n"+
                                      "2 - to buy fish burger\n\n");
                }
            } 
            else 
            {
                // Handle non-integer input for choice
                System.out.println("Invalid input. Please enter a whole number.\n"+
                                   "1 - to buy large fish\n"+
                                   "2 - to buy fish burger\n\n");
                sc.next(); // Consume the invalid input (e.g., "abc", "1.5", etc.)
            }
        }   
        
        // Process the selection of a large fish (choice 1)
        if(choice == 1)
        {
            System.out.println("Thank you for taking our large fish. With what will you take it?");
            System.out.println("Enter C/c - to take with chips, or\n"+
                               "Enter S/s - to take with salads:\n\n");
            System.out.print("Your Choice: ");
            extras = sc.next().charAt(0);
            
            // Process the selection of salad as an extra
            if(extras == 'S' || extras == 's')
            {
                amountDue = LARGE_HAKE_FISH_COST + SALAD_COST;
                System.out.println("The amount due is R" + String.format("%.2f",amountDue));
                
                // Loop to handle invalid payment input
                while (true) 
                {
                    System.out.print("Please make payment: R");
                    if (sc.hasNextDouble()) 
                    {
                        payment = sc.nextDouble();
                        break; // Valid payment, exit loop
                    } 
                    else 
                    {
                        // Handle invalid payment amount
                        System.out.println("Invalid input entered, enter a valid amount(e.g 100,200,or 300)\n\n");                   
                        sc.next(); // Consume the invalid input (e.g., "abc", "1.5", etc.)
                        System.out.println("The amount due is R" + String.format("%.2f",amountDue));
                    }
                }    
                
                // Handle insufficient payment
                while(payment < amountDue)
                {
                    System.out.println("R" + payment + " is invalid payment.");
                    System.out.print("Please enter a valid amount (R" + String.format("%.2f", amountDue) + " or more): R");
                    payment = sc.nextDouble();
                }
                
                // Calculate and display change
                change = payment - amountDue;
                System.out.println("Change is R" + String.format("%.2f",change));
                System.out.println("Items bought: Large fish with salad.");
                
            }
            // Process the selection of chips as an extra
            else if(extras == 'C' || extras == 'c')
            {
                amountDue = LARGE_HAKE_FISH_COST + CHIPS_COST;
                System.out.println("The amount due is R" + String.format("%.2f",amountDue));
                
                // Loop to handle invalid payment input
                while (true) 
                {
                    System.out.print("Please make payment: R");
                    if (sc.hasNextDouble()) 
                    {
                        payment = sc.nextDouble();
                        break; // Valid payment, exit loop
                    } 
                    else 
                    {
                        // Handle invalid payment amount
                        System.out.println("Invalid input entered, enter a valid amount(e.g 100,200,or 300)\n\n");                   
                        sc.next(); // Consume the invalid input (e.g., "abc", "1.5", etc.)
                        System.out.println("The amount due is R" + String.format("%.2f",amountDue));
                    }
                }
                
                // Handle insufficient payment
                while(payment < amountDue)
                {
                    System.out.println("R" + payment + " is invalid payment.");
                    System.out.print("Please enter a valid amount (R" + String.format("%.2f", amountDue) + " or more): R");
                    payment = sc.nextDouble();
                }
                
                // Calculate and display change
                change = payment - amountDue;
                System.out.println("Change is R" + String.format("%.2f",change));
                System.out.println("Items bought: Large fish with chips.");
            }
            else
            {
                // Handle invalid extra input
                System.out.println("invalid extras "+extras+" entered!");
            }
            
        }
        // Process the selection of a fish burger (choice 2)
        else if(choice == 2)
        {
            System.out.println("Thank you for taking our fish burger. How do you want the burger?");
            System.out.println("Enter S/s - to have it spicy\n"+
                               "Enter R/r - to have regular:\n\n");
            System.out.print("Your Choice: ");
            extras = sc.next().charAt(0);
            
            // Process the selection of spicy as an extra
            if(extras == 'S' || extras == 's')
            {
                amountDue = FISH_BURGER_COST + SPICE_COST;
                System.out.println("The amount due is R"+amountDue);
                
                // Loop to handle invalid payment input
                while (true) 
                {
                    System.out.print("Please make payment: R");
                    if (sc.hasNextDouble()) 
                    {
                        payment = sc.nextDouble();
                        break; // Valid payment, exit loop
                    } 
                    else 
                    {
                        // Handle invalid payment amount
                        System.out.println("Invalid input entered, enter a valid amount(e.g 100,200,or 300)\n\n");                   
                        sc.next(); // Consume the invalid input (e.g., "abc", "1.5", etc.)
                        System.out.println("The amount due is R" + String.format("%.2f",amountDue));
                    }
                }
                
                // Handle insufficient payment
                while(payment < amountDue)
                {
                    System.out.println("R" + payment + " is invalid payment.");
                    System.out.print("Please enter a valid amount (R" + String.format("%.2f", amountDue) + " or more): R");
                    payment = sc.nextDouble();
                }
                
                // Calculate and display change
                change = payment - amountDue;
                System.out.println("Change is R" + String.format("%.2f",change));
                System.out.println("Items bought: Spicy fish burger.");
            }
            // Process the selection of regular as an extra
            else if(extras == 'R' || extras == 'r')
            {
                amountDue = FISH_BURGER_COST;
                System.out.println("The amount due is R"+String.format("%.2f",amountDue));
                
                // Loop to handle invalid payment input
                while (true) 
                {
                    System.out.print("Please make payment: R");
                    if (sc.hasNextDouble()) 
                    {
                        payment = sc.nextDouble();
                        break; // Valid payment, exit loop
                    } 
                    else 
                    {
                        // Handle invalid payment amount
                        System.out.println("Invalid input entered, enter a valid amount(e.g 100,200,or 300)\n\n");                   
                        sc.next(); // Consume the invalid input (e.g., "abc", "1.5", etc.)
                        System.out.println("The amount due is R" + String.format("%.2f",amountDue));
                    }
                }
                
                // Handle insufficient payment
                while(payment < amountDue)
                {
                    System.out.println("R" + payment + " is invalid payment.");
                    System.out.print("Please enter a valid amount (R" + String.format("%.2f", amountDue) + " or more): R");
                    payment = sc.nextDouble();
                }
                
                // Calculate and display change
                change = payment - amountDue;
                System.out.println("Change is R" + String.format("%.2f",change));
                System.out.println("Items bought: Regular fish burger.");
            }
            else
            {
                // Handle invalid extra input
                System.out.println("invalid extras "+extras+" entered!");
            }
        }
        
        // Close the Scanner object to release resources
        sc.close();
    }
}
