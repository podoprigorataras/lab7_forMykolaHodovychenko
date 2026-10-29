package ua.opnu.list;

import java.util.Comparator;

public class AvgMarkSorter implements Comparator<Student> {

    private boolean order;

    private Comparator<Student> comparator;

    public AvgMarkSorter(boolean order) {
        this.order = order;

        comparator = (s1, s2) -> {
            if (this.order) {
                return Double.compare(s1.getAvgMark(), s2.getAvgMark());
            } else {
                return Double.compare(s2.getAvgMark(), s1.getAvgMark());
            }
        };
    }

    @Override
    public int compare(Student s1, Student s2) {
        return comparator.compare(s1, s2);
    }
}