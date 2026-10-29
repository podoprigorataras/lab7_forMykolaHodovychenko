package ua.opnu.list;

import java.util.Comparator;

public class NameSorter implements Comparator<Student> {

    private boolean order;

    private Comparator<Student> comparator;

    public NameSorter(boolean order) {
        this.order = order;

        comparator = (s1, s2) -> {
            if (this.order) {
                return s1.getName().compareTo(s2.getName());
            } else {
                return s2.getName().compareTo(s1.getName());
            }
        };
    }

    @Override
    public int compare(Student s1, Student s2) {
        return comparator.compare(s1, s2);
    }
}