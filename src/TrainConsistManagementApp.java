import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp{

    public static void main(String[] args) {

        // Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Initialize empty train consist (list of bogies)
        List<String> trainConsist = new ArrayList<>();

        // Display initial bogie count
        System.out.println("Train consist initialized.");
        System.out.println("Initial number of bogies: " + trainConsist.size());

        // Continue program (next use cases will build on this)
        System.out.println("Program is ready for further operations...");
    }
}
