// VisitorComparator.java
import java.util.Comparator;

public class VisitorComparator implements Comparator<Visitor> {
    @Override
    public int compare(Visitor visitor1, Visitor visitor2) {
        // First compare by name
        int nameComparison = visitor1.getName().compareTo(visitor2.getName());
        if (nameComparison != 0) {
            return nameComparison;
        }

        // If names are equal, compare by age
        return Integer.compare(visitor1.getAge(), visitor2.getAge());
    }
}