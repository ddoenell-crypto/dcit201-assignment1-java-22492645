// Name: David Doe | Student ID: 22492645 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available."));
        service.add(new PushNotification("tok_abc12345", "Library closes at 9pm today."));
        service.add(new SmsNotification("12345", "This one has a bad number."));
        service.add(new SmsNotification("0209876543",
                "Reminder: the DCIT 201 assignment must be pushed to GitHub and the ZIP file "
                + "uploaded to Sakai before the deadline. Check that your repository is public "
                + "and that your README is complete."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-10 08:00");
    }
}