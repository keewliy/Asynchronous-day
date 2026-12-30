public class University {
    private Teacher teacher;

    public University(Teacher teacher) {
        this.teacher = teacher;
    }

    public void showTeacher() {
        System.out.println("Teacher: "+teacher.name);
    }
}
