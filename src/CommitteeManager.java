import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;

public class CommitteeManager implements Serializable {

    private static final long serialVersionUID = 1L;

    private final TreeSet<Committee<?>> treeSetCommittee;
    private int numOfAllCommittees;

    public CommitteeManager() {
        this.treeSetCommittee = new TreeSet<>();
        this.numOfAllCommittees = 0;
    }

    public boolean addCommittee(Committee<?> committee) {
        if (committee == null) {
            System.out.println("ERROR: Committee is null.");
            return false;
        }
        if (treeSetCommittee.add(committee)) {
            numOfAllCommittees++;
            return true;
        }
        System.out.println("ERROR: Committee with that name already exists.");
        return false;
    }

    public boolean checkForSameNameCommittee(String nameOfCommittee) {
        if (nameOfCommittee == null || nameOfCommittee.isBlank()) {
            System.out.println("ERROR: Committee name cannot be empty.");
            return false;
        }
        for (Committee<?> committee : treeSetCommittee) {
            if (committee.getNameOfCommittee().equals(nameOfCommittee)) {
                System.out.println("ERROR. Name of Committee already taken:");
                return false;
            }
        }
        return true;
    }

    public boolean checkHeadOfCommitteeRank(Lecturer headOfCommittee) {
        if (headOfCommittee == null) {
            System.out.println("ERROR: Head of committee is null.");
            return false;
        }
        if (headOfCommittee.getDegree() == TypeOfDegree.DOCTOR
                || headOfCommittee.getDegree() == TypeOfDegree.PROFESSOR) {
            return true;
        }
        System.out.println("ERROR. Head of committee must be at least a Dr.");
        return false;
    }

    public Committee<?> lookForCommittee(String nameOfCommittee) {
        if (nameOfCommittee != null) {
            for (Committee<?> committee : treeSetCommittee) {
                if (committee.getNameOfCommittee().equals(nameOfCommittee)) {
                    return committee;
                }
            }
        }
        System.out.println("ERROR. There isn't any committee with that name.");
        return null;
    }

    public void addLecturerToCommittee(Lecturer theLecturer, Committee<?> committee) throws Exception {
        if (theLecturer == null || committee == null) {
            throw new Exception("ERROR: Lecturer or committee is null.");
        }
        if (committee.getRequirement() == null) {
            throw new Exception("ERROR: Committee degree requirement is null.");
        }
        if (committee.getSetLecturer().contains(theLecturer)) {
            throw new Exception("ERROR: Lecturer already in committee.");
        }
        if (!committee.getRequirement().isEligible(theLecturer.getDegree())) {
            throw new Exception("Lecturer's degree does not match committee requirement.");
        }

        committee.getSetLecturer().add(theLecturer);
        committee.setNumberOfLecturersInCommittee(committee.getSetLecturer().size());

        if (theLecturer.getTreeSetCommittee().add(committee)) {
            theLecturer.setNumOfPersonalCommittees(theLecturer.getTreeSetCommittee().size());
        }

        System.out.println("Lecturer added to committee successfully.");
    }

    public void removeLecturerFromCommittee(Lecturer lecturer, Committee<?> committee) throws Exception {
        if (committee == null || lecturer == null) {
            throw new Exception("ERROR. Lecturer or committee not found.");
        }

        if (committee.getSetLecturer().remove(lecturer)) {
            committee.setNumberOfLecturersInCommittee(committee.getSetLecturer().size());
            if (lecturer.getTreeSetCommittee().remove(committee)) {
                lecturer.setNumOfPersonalCommittees(lecturer.getTreeSetCommittee().size());
            }
            System.out.println("Lecturer removed from the committee successfully.");
        } else {
            throw new Exception("Lecturer was not a part of the committee.");
        }
    }

    public String toStringAllCommittees(int sortType) throws Exception {
        if (treeSetCommittee.isEmpty()) {
            throw new Exception("ERROR: There are no committees to print.");
        }

        Collection<Committee<?>> toPrint;
        if (sortType == 1) { // sort alphabetically by name of committee
            Comparator<Committee<?>> byName = Comparator.comparing(Committee::getNameOfCommittee);
            TreeSet<Committee<?>> sorted = new TreeSet<>(byName);
            sorted.addAll(treeSetCommittee);
            toPrint = sorted;
        } else if (sortType == 2) { // sort alphabetically by name of head of committee
            Comparator<Committee<?>> byHead = Comparator
                    .comparing((Committee<?> c) -> (c.getNameOfHeadOfCommittee() != null
                            && c.getNameOfHeadOfCommittee().getNameOfLecturer() != null)
                            ? c.getNameOfHeadOfCommittee().getNameOfLecturer() : "")
                    .thenComparing(Committee::getNameOfCommittee);
            TreeSet<Committee<?>> sorted = new TreeSet<>(byHead);
            sorted.addAll(treeSetCommittee);
            toPrint = sorted;
        } else {
            toPrint = treeSetCommittee;
        }

        StringBuilder str = new StringBuilder("All the information on the current committees in the college:\n");
        Iterator<Committee<?>> comIt = toPrint.iterator();
        int count = 1;
        while (comIt.hasNext()) {
            Committee<?> curr = comIt.next();
            str.append("\t").append(count++).append("--> ").append(curr.toString()).append("\n");
        }
        return str.toString();
    }

    // get
    public TreeSet<Committee<?>> getTreeSetCommittee() {
        return treeSetCommittee;
    }

    public int getNumOfAllCommittees() {
        return numOfAllCommittees;
    }

    // set
    public void setNumOfAllCommittees(int numOfAllCommittees) {
        this.numOfAllCommittees = numOfAllCommittees;
    }
}