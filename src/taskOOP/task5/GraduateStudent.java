package taskOOP.task5;

public class GraduateStudent extends Student {

    public GraduateStudent(String name, int grade) {
        super(name, grade);
    }
    @Override
    public int getFinalGrade() {
        return grade + 10;
    }
}
