// Name: RAZAK RAKIB | Student ID: 22491036 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new SmsNotification("0209876543", "Reminder: ".repeat(20)));
        service.add(new SmsNotification("12345", "This number is invalid."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment deadline is this Friday at midnight."));
        service.add(new EmailNotification("ama.example@com", "No dot after the @."));
        service.add(new PushNotification("tok_abc12345", "New results are out."));
        service.add(nsew PushNotification("tok_1", "Token too short."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        System.out.println("-- Scheduling -");
        service.scheduleAll("2027-01-11 08:00");
    }
}
