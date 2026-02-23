import java.util.Scanner;

public class MovieDriverTask2 {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        String answer = "yes";

        while (answer.equalsIgnoreCase("yes")) 
        {

            Movie movie = new Movie();

            System.out.println("Enter the name of the movie:");
            String title = keyboard.nextLine();
            movie.setTitle(title);

            System.out.println("Enter the rating of th movie:");
            String rating = keyboard.nextLine();
            movie.setRating(rating);

            System.out.println("Enter the number of tickets sold for this movie:");
            int tickets = keyboard.nextInt();
            movie.setSoldTickets(tickets);

            System.out.println(movie.toString());

            keyboard.nextLine();

            System.out.println("Do you want to enter another movie? (yes/no)");
            answer = keyboard.nextLine();
        }

        keyboard.close();
        System.out.println("Goodbye");
    }
}