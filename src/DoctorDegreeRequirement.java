public class DoctorDegreeRequirement implements DegreeRequirement {
    private static final long serialVersionUID = 1L;

    @Override
    public boolean isEligible(TypeOfDegree degree) {
        return degree == TypeOfDegree.DOCTOR;
    }
}