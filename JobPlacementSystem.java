import java.util.List;
import java.util.ArrayList;
public class JobPlacementSystem {
    List<Company> companies;
    List<Graduate> graduates;
    List<Event> events;

    public JobPlacementSystem() {
        companies = new ArrayList<>();
        graduates = new ArrayList<>();
        events = new ArrayList<>();
    }

    public void addCompany(Company company) {
        companies.add(company);
    }

    public void addGraduate(Graduate graduate) {
        graduates.add(graduate);
    }

    public void addEvent(Event event) {
        events.add(event);
    }

    public void hostCareerFair() {
        System.out.println("Hosting Career Fair...");
    }

    public void hostWebinar() {
        System.out.println("Hosting Webinar...");
    }

    public void network() {
        System.out.println("Connecting Graduates with Employers...");
    }
}