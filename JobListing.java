public class JobListing {
    String title;
    String description;
    String requirements;

    public JobListing(String title, String description, String requirements) {
        this.title = title;
        this.description = description;
        this.requirements = requirements;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getRequirements() {
        return requirements;
    }
}
