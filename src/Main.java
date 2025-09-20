import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        {
                // Cascaded If then Else

                Scanner in = new Scanner(System.in);
                String menuChoice = "";
                String menu = "R - Republican\tD - Democrat\tI - Independent\tOther for other.\nChoose your party: ";

                //Display the menu
                System.out.print(menu);
                menuChoice = in.nextLine();

                if(menuChoice.equalsIgnoreCase("R"))
                {
                    System.out.println("You get a Republican Elephant!");
                }
                else if(menuChoice.equalsIgnoreCase("D"))
                {
                    System.out.println("You get a Democratic Donkey!");
                }
                else if(menuChoice.equalsIgnoreCase("I"))
                {
                    System.out.println("You get an Independent Man!");
                }
                else
                {
                    System.out.println("You get an Other Question Mark!");
                }
        }
    }
}
