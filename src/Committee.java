import java.io.Serializable;
import java.util.Iterator;
import java.util.Objects;
import java.util.TreeSet;

public class Committee<T extends DegreeRequirement> implements Cloneable, Serializable, Comparable<Committee<?>> {

    private static final long serialVersionUID = 1L;

    private String nameOfCommittee;
    private Lecturer headOfCommittee;
    private TreeSet<Lecturer> setLecturer;
    private int numberOfLecturersInCommittee;
    private T requirement;

    public Committee(String nameOfCommittee, Lecturer headOfCommittee, T requirement) throws Exception {
        setNameOfCommittee(nameOfCommittee);
        setSetLecturer(new TreeSet<>());
        setHeadOfCommittee(headOfCommittee);
        setRequirement(requirement);
    }

    public Committee(Committee<T> other) throws Exception {
        Objects.requireNonNull(other, "ERROR: Committee to copy cannot be null.");
        setNameOfCommittee(other.nameOfCommittee);
        setHeadOfCommittee(other.headOfCommittee);
        this.setLecturer = other.setLecturer != null ? new TreeSet<>(other.setLecturer) : new TreeSet<>();
        this.numberOfLecturersInCommittee = this.setLecturer.size();
        setRequirement(other.requirement);
    }

    // get
    public String getNameOfCommittee() {
        return nameOfCommittee;
    }

    public Lecturer getNameOfHeadOfCommittee() {
        return headOfCommittee;
    }

    public TreeSet<Lecturer> getSetLecturer() {
        return setLecturer;
    }

    public int getNumberOfLecturersInCommittee() {
        return numberOfLecturersInCommittee;
    }

    public T getRequirement() {
        return requirement;
    }

    // set
    public void setNameOfCommittee(String nameOfCommittee) {
        if (nameOfCommittee == null || nameOfCommittee.isBlank()) {
            throw new IllegalArgumentException("ERROR: Committee name cannot be empty.");
        }
        this.nameOfCommittee = nameOfCommittee;
    }

    public void setHeadOfCommittee(Lecturer headOfCommittee) throws Exception {
        if (headOfCommittee != null && (headOfCommittee.getDegree() == TypeOfDegree.DOCTOR
                || headOfCommittee.getDegree() == TypeOfDegree.PROFESSOR)) {
            this.headOfCommittee = headOfCommittee;
        } else {
            throw new Exception("ERROR. Please choose head of committee who is at least a Dr.");
        }
    }

    public void setSetLecturer(TreeSet<Lecturer> setLecturer) {
        this.setLecturer = (setLecturer != null) ? new TreeSet<>(setLecturer) : new TreeSet<>();
        this.numberOfLecturersInCommittee = this.setLecturer.size();
    }

    public void setNumberOfLecturersInCommittee(int numberOfLecturersInCommittee) {
        this.numberOfLecturersInCommittee = numberOfLecturersInCommittee;
    }

    public void setRequirement(T requirement) {
        if (requirement == null) {
            throw new IllegalArgumentException("ERROR: Requirement cannot be null.");
        }
        this.requirement = requirement;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Committee<T> clone() throws CloneNotSupportedException {
        Committee<T> temp = (Committee<T>) super.clone();
        temp.setLecturer = new TreeSet<>(this.setLecturer);
        return temp;
    }

    @Override
    public int compareTo(Committee<?> other) {
        return this.nameOfCommittee.compareTo(other.nameOfCommittee);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Committee<?>)) return false;
        Committee<?> other = (Committee<?>) o;
        return Objects.equals(this.nameOfCommittee, other.nameOfCommittee);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nameOfCommittee);
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder("name of committee: " + nameOfCommittee + ". name of head of committee: "
                + (headOfCommittee != null ? headOfCommittee.getNameOfLecturer() : "None") + "\n");
        Iterator<Lecturer> lecIt = setLecturer.iterator();
        int count = 1;
        while (lecIt.hasNext()) {
            Lecturer curr = lecIt.next();
            str.append("\t").append(count++).append("--> ").append(curr.getNameOfLecturer()).append("\n");
        }
        return str.toString();
    }
}