package course.notifier;

import org.springframework.stereotype.Component;

@Component
public class SmsNotifier implements EnrollmentNotifier {

    @Override
    public void notify(String email, String courseTitle) {
        System.out.println("SMS уведомление отправлено на " + email + " о курсе: " + courseTitle);
    }
}