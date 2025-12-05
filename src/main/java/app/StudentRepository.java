package app;

import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    private final List<Student> data=new ArrayList<>();

    public void add(Student s){ data.add(s); }
    public List<Student> getAll(){ return new ArrayList<>(data); }
}
