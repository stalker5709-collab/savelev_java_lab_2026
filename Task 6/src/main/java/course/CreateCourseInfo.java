package course;

import java.util.List;

public class CreateCourseInfo {

    private final String title;
    private final String description;
    private final List<String> lessonTitles;

    public CreateCourseInfo(String title, String description, List<String> lessonTitles) {
        this.title = title;
        this.description = description;
        this.lessonTitles = lessonTitles;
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
}