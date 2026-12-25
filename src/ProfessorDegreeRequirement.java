public class ProfessorDegreeRequirement implements DegreeRequirement {
    private static final long serialVersionUID = 1L;

    @Override
    public boolean isEligible(TypeOfDegree degree) {
        return degree == TypeOfDegree.PROFESSOR;
    }
}