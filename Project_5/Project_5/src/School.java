import java.util.ArrayList;

public class School {

	private String name;
	private String principal;
	private ArrayList<Teacher> teachers = new ArrayList<>();
	
	public School(String name, String principal) {
		this.name = name;
		this.principal = principal;
	}
	
	public String getName() {
		return name;
	}

	public String setName(String name) {
		return this.name = name;
	}
	
	public void addTeacher(Teacher t) {
        teachers.add(t);
    }
	
	public ArrayList<Teacher> getAllTeachers() {
        return teachers;
    }
}
