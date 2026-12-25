import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import java.util.TreeSet;

public class LecturerManager implements Serializable {

    private static final long serialVersionUID = 1L;

    private final TreeSet<Lecturer> treeSetLecturer;
    private int numOfAllLecturers;
    private final Map<Integer, Stack<Lecturer.Memento>> salaryHistory;

    public LecturerManager() {
        this.treeSetLecturer = new TreeSet<>();
        this.numOfAllLecturers = 0;
        this.salaryHistory = new HashMap<>();
    }

    public boolean addLecturer(Lecturer lecturer) {
        if (lecturer == null) {
            System.out.println("ERROR: Lecturer is null.");
            return false;
        }
        if (treeSetLecturer.add(lecturer)) {
            numOfAllLecturers++;
            return true;
        }
        System.out.println("ERROR: A lecturer with that ID already exists.");
        return false;
    }

    public boolean checkForSameNameLecturer(String nameOfLecturer) {
        if (nameOfLecturer == null || nameOfLecturer.isBlank()) {
            System.out.println("ERROR: Lecturer name cannot be empty.");
            return false;
        }
        for (Lecturer lecturer : treeSetLecturer) {
            if (lecturer.getNameOfLecturer().equals(nameOfLecturer)) {
                System.out.println("ERROR. Name of lecturer already taken:");
                return false;
            }
        }
        return true;
    }

    public boolean checkForSameIdLecturer(int id) {
        for (Lecturer lecturer : treeSetLecturer) {
            if (lecturer.getId() == id) {
                System.out.println("ERROR. ID of lecturer already exists:");
                return false;
            }
        }
        return true;
    }

    public Lecturer lookForLecturer(String nameOfLecturer) {
        if (nameOfLecturer != null) {
            for (Lecturer lecturer : treeSetLecturer) {
                if (lecturer.getNameOfLecturer().equals(nameOfLecturer)) {
                    return lecturer;
                }
            }
        }
        System.out.println("ERROR. There isn't any lecturer with that name.");
        return null;
    }

    public Articleable lookForArticleable(String nameOfLecturer) {
        if (nameOfLecturer != null) {
            for (Lecturer lecturer : treeSetLecturer) {
                if (lecturer.getNameOfLecturer().equals(nameOfLecturer) && lecturer instanceof Articleable) {
                    return (Articleable) lecturer;
                }
            }
        }
        System.out.println("ERROR. There isn't any Doctor or Professor with that name.");
        return null;
    }

    public void allLecturersSalaryInCollege() {
        if (treeSetLecturer.isEmpty()) {
            System.out.println("No lecturers to average.");
            return;
        }
        double sum = 0;
        for (Lecturer lecturer : treeSetLecturer) {
            sum += lecturer.getSalary();
        }
        System.out.println("The average salary of all lecturers in college:");
        System.out.println(sum / treeSetLecturer.size());
    }

    public String toStringAllLecturers(int sortType) throws Exception {
        if (treeSetLecturer.isEmpty()) {
            throw new Exception("ERROR: There are no Lecturers to print.");
        }

        Collection<Lecturer> toPrint;
        if (sortType == 1) { // sort alphabetically by name of lecturer
            Comparator<Lecturer> byName = Comparator
                    .comparing(Lecturer::getNameOfLecturer)
                    .thenComparingInt(Lecturer::getId);
            TreeSet<Lecturer> sorted = new TreeSet<>(byName);
            sorted.addAll(treeSetLecturer);
            toPrint = sorted;
        } else if (sortType == 2) { // sort by salary of lecturer
            Comparator<Lecturer> bySalary = Comparator
                    .comparingInt(Lecturer::getSalary)
                    .thenComparingInt(Lecturer::getId);
            TreeSet<Lecturer> sorted = new TreeSet<>(bySalary);
            sorted.addAll(treeSetLecturer);
            toPrint = sorted;
        } else {
            toPrint = treeSetLecturer;
        }

        StringBuilder str = new StringBuilder("All the information on the current lecturers in the college:\n");
        Iterator<Lecturer> lecIt = toPrint.iterator();
        int count = 1;
        while (lecIt.hasNext()) {
            Lecturer curr = lecIt.next();
            str.append("\t").append(count++).append("--> ").append(curr.toString()).append("\n");
        }
        return str.toString();
    }

    public void updateSalaryOfLecturer(int id, int salary) {
        if (salary < 0) {
            System.out.println("ERROR: Salary must be non-negative.");
            return;
        }
        Lecturer lecturer = findById(id);
        if (lecturer != null) {
            salaryHistory.computeIfAbsent(id, k -> new Stack<>()).push(lecturer.createMemento());
            lecturer.setSalary(salary);
            System.out.println("Updated salary of lecturer successfully.");
        }
    }

    public Lecturer findById(int id) {
        for (Lecturer lecturer : treeSetLecturer) {
            if (lecturer.getId() == id) {
                return lecturer;
            }
        }
        System.out.println("ERROR: There is no Lecturer with that id.");
        return null;
    }

    public boolean undoSalary(Lecturer l) {
        if (l == null) {
            System.out.println("ERROR: Lecturer not found.");
            return false;
        }
        Stack<Lecturer.Memento> history = salaryHistory.get(l.getId());
        if (history != null && !history.isEmpty()) {
            l.restoreSalaryFromMemento(history.pop());
            return true;
        }
        System.out.println("This is the original salary of the lecturer in the college.");
        return false;
    }

    // get
    public TreeSet<Lecturer> getTreeSetLecturer() {
        return treeSetLecturer;
    }

    public int getNumOfAllLecturers() {
        return numOfAllLecturers;
    }

    // set
    public void setNumOfAllLecturers(int numOfAllLecturers) {
        this.numOfAllLecturers = numOfAllLecturers;
    }
}