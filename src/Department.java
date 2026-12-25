import java.io.Serializable;
import java.util.Iterator;
import java.util.Objects;
import java.util.TreeSet;

public class Department implements Serializable, Comparable<Department> {

    private static final long serialVersionUID = 1L;

    private String nameOfDepartment;
    private int numberOfStudents;
    private TreeSet<Lecturer> LecturersInDepartment;
    private int numberOfLecturersInDepartment;
    private int sumOfArticles;

    public Department(String nameOfDepartment, int numberOfStudents) {
        setNameOfDepartment(nameOfDepartment);
        setNumberOfStudents(numberOfStudents);
        setPersonalArrayOfLecturersInDepartment(new TreeSet<>());
    }

    public Department(Department other) {
        Objects.requireNonNull(other, "ERROR: Department to copy cannot be null.");
        setNameOfDepartment(other.nameOfDepartment);
        setNumberOfStudents(other.numberOfStudents);
        setPersonalArrayOfLecturersInDepartment(other.LecturersInDepartment);
    }

    // get
    public String getNameOfDepartment() {
        return nameOfDepartment;
    }

    public int getNumberOfStudents() {
        return numberOfStudents;
    }

    public TreeSet<Lecturer> getPersonalArrayOfLecturersInDepartment() {
        return LecturersInDepartment;
    }

    public int getNumberOfLecturersInDepartment() {
        return numberOfLecturersInDepartment;
    }

    public int getSumOfArticles() {
        return sumOfArticles;
    }

    // set
    public void setNameOfDepartment(String nameOfDepartment) {
        if (nameOfDepartment == null || nameOfDepartment.isBlank()) {
            throw new IllegalArgumentException("ERROR: Department name cannot be empty.");
        }
        this.nameOfDepartment = nameOfDepartment;
    }

    public void setNumberOfStudents(int numberOfStudents) {
        if (numberOfStudents >= 0) {
            this.numberOfStudents = numberOfStudents;
        } else {
            throw new IllegalArgumentException("ERROR. Number of students must be non-negative.");
        }
    }

    public void setNumberOfLecturersInDepartment(int numberOfLecturersInDepartment) {
        this.numberOfLecturersInDepartment = numberOfLecturersInDepartment;
    }

    public void setPersonalArrayOfLecturersInDepartment(TreeSet<Lecturer> personalArrayOfLecturersInDepartment) {
        this.LecturersInDepartment = (personalArrayOfLecturersInDepartment != null)
                ? new TreeSet<>(personalArrayOfLecturersInDepartment) : new TreeSet<>();
        this.numberOfLecturersInDepartment = this.LecturersInDepartment.size();
        int totalArticles = 0;
        for (Lecturer lecturer : this.LecturersInDepartment) {
            if (lecturer instanceof Articleable) {
                totalArticles += ((Articleable) lecturer).getArticleAmount();
            }
        }
        this.sumOfArticles = totalArticles;
    }

    public void setSumOfArticles(int sumOfArticles) {
        this.sumOfArticles = Math.max(0, sumOfArticles);
    }

    @Override
    public int compareTo(Department other) {
        return this.nameOfDepartment.compareTo(other.nameOfDepartment);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Department)) return false;
        Department other = (Department) o;
        return Objects.equals(this.nameOfDepartment, other.nameOfDepartment);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nameOfDepartment);
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder("name of department: " + nameOfDepartment +
                ". number of students in the department: " + numberOfStudents +
                ". total amount of articles in the department: " + sumOfArticles + "\n");
        Iterator<Lecturer> lecIt = LecturersInDepartment.iterator();
        int count = 1;
        while (lecIt.hasNext()) {
            Lecturer curr = lecIt.next();
            str.append("\t").append(count++).append("--> ").append(curr.getNameOfLecturer()).append("\n");
        }
        return str.toString();
    }
}