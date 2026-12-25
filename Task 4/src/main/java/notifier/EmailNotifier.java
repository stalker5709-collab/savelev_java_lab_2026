package course.notifier;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class EmailNotifier implements EnrollmentNotifier {

    @Override
    public void notify(String email, String courseTitle) {
        System.out.println("Email уведомление отправлено на " + email + " о курсе: " + courseTitle);
    }
}