//Dankwah Stephen Offei
// 22442615
// Question 4: Abstraction
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsMessage = "Reminder: End-of-semester examinations begin next Monday at 8:30 AM. "
                + "Please bring your student ID card, exam timetable printout, and approved stationery "
                + "to your assigned hall at least 20 minutes early.";

        service.add(new SmsNotification("0241234567", "Lab session moved to Room 104."));
        service.add(new SmsNotification("0559876543", longSmsMessage)); // > 160 chars (2 segments -> GHS 0.10)
        service.add(new EmailNotification("student@st.ug.edu.gh", "Course registration closes Friday."));
        service.add(new PushNotification("tok_98a7b6c5d4e3", "New lecture slides uploaded."));
        service.add(new SmsNotification("12345", "Invalid phone number test.")); // Invalid recipient

        System.out.println("=== Sending All Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Eligible Valid Notifications ===");
        service.scheduleAll("2026-12-22 08:00");
    }
}