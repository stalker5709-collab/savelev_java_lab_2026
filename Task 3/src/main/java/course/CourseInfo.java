package course;

public class CourseInfo {

    private final Integer id;
    private final String title;
    private final String description;

    public CourseInfo(Integer id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Integer getId() {
        return id;
    }

    @Override
    public String toString() {
        return "CourseInfo{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}