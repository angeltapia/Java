package com.angeltapia.com.beans;

import com.angeltapia.com.hello.Student;
import java.util.ArrayList;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;

/**
 *
 * @author AngeL
 */
@ManagedBean
@RequestScoped
public class StudentBean {

    private static List<Student> lstStudents = new ArrayList<>();
    private Student student = new Student();
    
    
    public StudentBean() {
    }

    public List<Student> getLstStudents() {
        return lstStudents;
    }

    public void setLstStudents(List<Student> lstStudents) {
        this.lstStudents = lstStudents;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

   
    
    public void addStudent(){
        this.lstStudents.add(student);
        
    }
    
    public void deleteStudent(Student student){
        this.lstStudents.remove(student);
        
    }
    
    
}
