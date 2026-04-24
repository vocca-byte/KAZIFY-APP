import java.util.ArrayList;
import java.util.List;
public class Graduate {
    String name;
    String skills;
    List<String> applications;

    public Graduate(String name, String skills) {
        this.name = name;
        this.skills = skills;
        this.applications = new ArrayList<>();
    }

    public void applyForJob(JobListing job) {
        applications.add(job.title);
    }

    public String getName() {
        return name;
    }
    public String getSkills(){
        return skills;
    }
}
