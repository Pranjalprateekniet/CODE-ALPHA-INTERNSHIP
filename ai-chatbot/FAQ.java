import java.util.HashMap;
import java.util.Map;

public class FAQ {
    private Map<String[], String> knowledgeBase;

    public FAQ() {
        knowledgeBase = new HashMap<>();
        
        // 1. Greetings
        knowledgeBase.put(new String[]{"hi", "hello", "hey", "greetings"}, "Hello! How can I assist you today? I can help with admissions, fees, courses, and more.");
        
        // 2. Courses
        knowledgeBase.put(new String[]{"courses", "programs", "degrees", "btech", "mtech"}, "We offer B.Tech, M.Tech, BBA, and MBA programs across various disciplines like Computer Science, Electronics, and Management.");
        
        // 3. Fees
        knowledgeBase.put(new String[]{"fees", "cost", "fee", "tuition"}, "Our tuition fee varies by course. For example, B.Tech is ₹1,20,000 per year, and MBA is ₹1,50,000 per year.");
        
        // 4. Admissions
        knowledgeBase.put(new String[]{"admissions", "apply", "admission", "enroll"}, "Admissions for the upcoming academic year are currently open! You can apply through our online admission portal before the end of the month.");
        
        // 5. Placements
        knowledgeBase.put(new String[]{"placements", "jobs", "placement", "recruiters", "salary"}, "We have a 95% placement record with top recruiters like Google, Microsoft, Amazon, and TCS. The highest package last year was ₹45 LPA.");
        
        // 6. Hostel
        knowledgeBase.put(new String[]{"hostel", "accommodation", "dorm", "rooms", "boarding"}, "Hostel facilities are available for both boys and girls inside the campus. The fee is ₹60,000 per year which includes mess charges and laundry.");
        
        // 7. Library
        knowledgeBase.put(new String[]{"library", "books", "study", "journals"}, "Our central library is open 24/7 and contains over 50,000 books, digital journals, and research papers.");
        
        // 8. Contact
        knowledgeBase.put(new String[]{"contact", "phone", "call", "number", "reach"}, "You can contact the main helpdesk at 1800-123-4567 or visit the main reception during office hours.");
        
        // 9. Office timings
        knowledgeBase.put(new String[]{"office", "timing", "timings", "hours", "open"}, "The administrative office and helpdesk are open from Monday to Saturday, 9:00 AM to 5:00 PM.");
        
        // 10. Location
        knowledgeBase.put(new String[]{"location", "address", "where", "situated", "campus"}, "We are located at 123 Education Boulevard, Knowledge City, Bangalore, India.");
        
        // 11. Scholarship
        knowledgeBase.put(new String[]{"scholarship", "scholarships", "financial", "aid", "waiver"}, "We provide merit-based scholarships up to 50% tuition waiver for students scoring above 90% in their board exams or entrance tests.");
        
        // 12. Attendance
        knowledgeBase.put(new String[]{"attendance", "present", "absent", "minimum", "rule"}, "A minimum of 75% attendance is strictly mandatory in all subjects to appear for the final semester examinations.");
        
        // 13. Exams
        knowledgeBase.put(new String[]{"exams", "examination", "schedule", "midterms", "finals"}, "Mid-semester exams are held in October, and final semester exams are conducted in December. You will be notified of the exact schedule via email.");
        
        // 14. Website
        knowledgeBase.put(new String[]{"website", "portal", "link", "url"}, "Please visit our official website at www.exampleuniversity.edu for detailed information on all our facilities.");
        
        // 15. Email
        knowledgeBase.put(new String[]{"email", "mail", "id", "message"}, "You can drop us an email at info@exampleuniversity.edu and our support team will reply within 24 hours.");
    }

    public Map<String[], String> getKnowledgeBase() {
        return knowledgeBase;
    }
}
