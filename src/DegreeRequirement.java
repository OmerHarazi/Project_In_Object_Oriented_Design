import java.io.Serializable;

public interface DegreeRequirement extends Serializable {
    boolean isEligible(TypeOfDegree degree);
}