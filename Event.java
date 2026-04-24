public class Event {
    String name;
    String date;
    String type;

    public Event(String name, String date, String type) {
        this.name = name;
        this.date = date;
        this.type = type;
    }

    public String getName() {
        return name;
    }
    public String getDate(){
        return date;
    }
    public String getType(){
        return type;
    }
}