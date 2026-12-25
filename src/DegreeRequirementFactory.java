public class DegreeRequirementFactory {

    public static DegreeRequirement create(TypeOfDegree degree) {
        if (degree == null) {
            throw new IllegalArgumentException("ERROR: Degree cannot be null.");
        }
        if (degree == TypeOfDegree.PROFESSOR) {
            return new ProfessorDegreeRequirement();
        }
        if (degree == TypeOfDegree.DOCTOR) {
            return new DoctorDegreeRequirement();
        }
        if (degree == TypeOfDegree.FIRST || degree == TypeOfDegree.SECOND) {
            return new FirstAndSecondDegreeRequirement();
        }
        throw new IllegalArgumentException("ERROR: Unsupported degree: " + degree);
    }
}