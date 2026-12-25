package course;

public class CreateCourseInfo {

    private final String title;
    private final String description;

    public CreateCourseInfo(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
}