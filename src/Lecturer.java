import java.io.Serializable;
import java.util.Iterator;
import java.util.Objects;
import java.util.TreeSet;

public class Lecturer implements Cloneable, Serializable, Comparable<Lecturer> {

    private static final long serialVersionUID = 1L;

    protected String nameOfLecturer;
    protected int id;
    protected int salary;
    protected String nameOfDegree;
    protected String nameOfDepartment;
    protected TypeOfDegree degree;
    protected TreeSet<Committee<?>> TreeSetCommittee;
    protected int numOfPersonalCommittees;

    public Lecturer(String nameOfLecturer, int id, int salary, String nameOfDegree, TypeOfDegree degree, String nameOfDepartment) {
        setNameOfLecturer(nameOfLecturer);
        setId(id);
        setSalary(salary);
        setNameOfDegree(nameOfDegree);
        setDegree(degree);
        setNameOfDepartment(nameOfDepartment);
        setTreeSetCommittee(new TreeSet<>());
        this.numOfPersonalCommittees = 0;
    }

    public Lecturer(String nameOfLecturer, int id, int salary, String nameOfDegree, TypeOfDegree degree) {
        this(nameOfLecturer, id, salary, nameOfDegree, degree, null);
    }

    public Lecturer(Lecturer other) {
        Objects.requireNonNull(other, "ERROR: Lecturer to copy cannot be null.");
        setNameOfLecturer(other.nameOfLecturer);
        setId(other.id);
        setSalary(other.salary);
        setNameOfDegree(other.nameOfDegree);
        setDegree(other.degree);
        setNameOfDepartment(other.nameOfDepartment);
        this.TreeSetCommittee = other.TreeSetCommittee != null ? new TreeSet<>(other.TreeSetCommittee) : new TreeSet<>();
        this.numOfPersonalCommittees = this.TreeSetCommittee.size();
    }

    // get
    public String getNameOfLecturer() {
        return nameOfLecturer;
    }

    public int getId() {
        return id;
    }

    public int getSalary() {
        return salary;
    }

    public String getNameOfDegree() {
        return nameOfDegree;
    }

    public TypeOfDegree getDegree() {
        return degree;
    }

    public String getNameOfDepartment() {
        return nameOfDepartment;
    }

    public TreeSet<Committee<?>> getTreeSetCommittee() {
        return TreeSetCommittee;
    }

    public int getNumOfPersonalCommittees() {
        return numOfPersonalCommittees;
    }

    // set
    public void setNameOfLecturer(String nameOfLecturer) {
        this.nameOfLecturer = nameOfLecturer;
    }

    public void setId(int id) {
        if (id >= 0) {
            this.id = id;
        } else {
            throw new IllegalArgumentException("ERROR: ID must be non-negative.");
        }
    }

    public void setSalary(int salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            throw new IllegalArgumentException("ERROR: Salary must be non-negative.");
        }
    }

    public void setNameOfDegree(String nameOfDegree) {
        this.nameOfDegree = nameOfDegree;
    }

    public void setDegree(TypeOfDegree degree) {
        this.degree = degree;
    }

    public void setNameOfDepartment(String nameOfDepartment) {
        this.nameOfDepartment = nameOfDepartment;
    }

    public void setTreeSetCommittee(TreeSet<Committee<?>> treeSetCommittee) {
        this.TreeSetCommittee = (treeSetCommittee != null) ? new TreeSet<>(treeSetCommittee) : new TreeSet<>();
        this.numOfPersonalCommittees = this.TreeSetCommittee.size();
    }

    public void setNumOfPersonalCommittees(int numOfPersonalCommittees) {
        this.numOfPersonalCommittees = numOfPersonalCommittees;
    }

    @Override
    public Lecturer clone() throws CloneNotSupportedException {
        Lecturer temp = (Lecturer) super.clone();
        temp.TreeSetCommittee = new TreeSet<>(this.TreeSetCommittee);
        return temp;
    }

    @Override
    public int compareTo(Lecturer other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Lecturer)) return false;
        Lecturer other = (Lecturer) o;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder("name: " + nameOfLecturer + ". id: " + id + ". salary: "
                + salary + ". name of degree: " + nameOfDegree + ". type of degree: "
                + degree + ". department: " + (nameOfDepartment != null ? nameOfDepartment : "None") + "\n"
                + "all the committees the lecturer is in: \n");
        Iterator<Committee<?>> comIt = TreeSetCommittee.iterator();
        int count = 1;
        while (comIt.hasNext()) {
            Committee<?> curr = comIt.next();
            str.append("\t").append(count++).append("--> ").append(curr.getNameOfCommittee()).append("\n");
        }
        return str.toString();
    }

    public static class Memento implements Serializable {
        private static final long serialVersionUID = 1L;

        private final String nameOfLecturer;
        private final int id;
        private final int salary;
        private final String nameOfDegree;
        private final String nameOfDepartment;
        private final TypeOfDegree degree;
        private final TreeSet<Committee<?>> TreeSetCommittee;
        private final int numOfPersonalCommittees;

        public Memento(String nameOfLecturer, int id, int salary, String nameOfDegree, String nameOfDepartment,
                       TypeOfDegree degree, TreeSet<Committee<?>> treeSetCommittee, int numOfPersonalCommittees) {
            this.nameOfLecturer = nameOfLecturer;
            this.id = id;
            this.salary = salary;
            this.nameOfDegree = nameOfDegree;
            this.nameOfDepartment = nameOfDepartment;
            this.degree = degree;
            this.TreeSetCommittee = (treeSetCommittee != null) ? new TreeSet<>(treeSetCommittee) : new TreeSet<>();
            this.numOfPersonalCommittees = numOfPersonalCommittees;
        }
    }

    public Memento createMemento() {
        return new Memento(nameOfLecturer, id, salary, nameOfDegree, nameOfDepartment, degree, TreeSetCommittee, numOfPersonalCommittees);
    }

    public void restoreSalaryFromMemento(Memento m) {
        if (m == null) {
            return;
        }
        this.salary = m.salary;
    }

    public void setMemento(Memento m) {
        if (m == null) {
            return;
        }
        this.nameOfLecturer = m.nameOfLecturer;
        // id intentionally stays unchanged so TreeSet ordering remains valid
        this.salary = m.salary;
        this.nameOfDegree = m.nameOfDegree;
        this.nameOfDepartment = m.nameOfDepartment;
        this.degree = m.degree;
        this.TreeSetCommittee = new TreeSet<>(m.TreeSetCommittee);
        this.numOfPersonalCommittees = m.numOfPersonalCommittees;
    }
}