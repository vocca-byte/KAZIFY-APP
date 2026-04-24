import java.util.ArrayList;
import java.util.List;
public class Company {
    String name;
    String industry;
    List<JobListing> jobListings;

    public Company(String name, String industry) {
        this.name = name;
        this.industry = industry;
        this.jobListings = new ArrayList<>();
        }
    public void addJob(JobListing job) {
        jobListings.add(job);
    }
    public String getName() {
        return name;
    }
    public String getIndustry(){
        return industry;
    }
    
}