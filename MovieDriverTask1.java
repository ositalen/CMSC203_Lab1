import java.util.Scanner;

public class MovieDriverTask1 
{

    public static void main(String[] args)
    {

        Scanner keyboard = new Scanner(System.in);

        Movie movie = new Movie();

        // Question about movie title
        System.out.println("Enter the name of the movie:");
        String title = keyboard.nextLine();
        movie.setTitle(title);

        // Rating question
        System.out.println("Enter the rating of th movie:");
        String rating = keyboard.nextLine();
        movie.setRating(rating);

        // the amount of tickets sold
        System.out.println("Enter the number of tickets sold forthis movie:");
        int tickets = keyboard.nextInt();
        movie.setSoldTickets(tickets);

        System.out.println(movie.toString());
        System.out.println("Goodbye");
        keyboard.close();
    }
}

