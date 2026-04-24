import java.util.Scanner;
public class Job_Placement_Idea {
    
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        JobPlacementSystem system = new JobPlacementSystem();

        System.out.println("Welcome to the Job Placement Support System");

        while (true) {
            System.out.println("\n1. Add Company");
            System.out.println("2. Add Graduate");
            System.out.println("3. Add Event");
            System.out.println("4. Host Career Fair");
            System.out.println("5. Host Webinar");
            System.out.println("6. Network");
            System.out.println("7. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter company name:");
                    String companyName = scanner.nextLine();
                    System.out.println("Enter industry:");
                    String industry = scanner.nextLine();
                    system.addCompany(new Company(companyName, industry));
                }

                case 2 -> {
                    System.out.println("Enter graduate name:");
                    String graduateName = scanner.nextLine();
                    System.out.println("Enter skills:");
                    String skills = scanner.nextLine();
                    system.addGraduate(new Graduate(graduateName, skills));
                }

                case 3 -> {
                    System.out.println("Enter event name:");
                    String eventName = scanner.nextLine();
                    System.out.println("Enter date (YYYY-MM-DD):");
                    String date = scanner.nextLine();
                    System.out.println("Enter type (Career Fair, Webinar, etc.):");
                    String type = scanner.nextLine();
                    system.addEvent(new Event(eventName, date, type));
                }

                case 4 -> system.hostCareerFair();
                case 5 -> system.hostWebinar();
                case 6 -> system.network();
                case 7 -> {
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);
                }
                
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
