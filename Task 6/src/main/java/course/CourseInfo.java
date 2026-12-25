package course;

import java.util.List;

public class CourseInfo {

    private final Integer id;
    private final String title;
    private final String description;
    private final List<String> lessonTitles;

    public CourseInfo(Integer id, String title, String description, List<String> lessonTitles) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.lessonTitles = lessonTitles;
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getLessonTitles() {
        return lessonTitles;
    }

    @Override
    public String toString() {
        return "CourseInfo{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", lessons=" + lessonTitles +
                '}';
    }
}