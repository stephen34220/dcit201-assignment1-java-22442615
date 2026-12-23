//Dankwah Stephen Offei
// 22442615
// Question 3: Polymorphism
public class Intern extends Employee {
    private static final double FIXED_STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, FIXED_STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}