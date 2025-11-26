package org.example.table;

public class Sc {

  String  sno         ;
  String  cno         ;
  String  grade       ;
  String  semester    ;
  String  teachingclass;

    public String getTeachingclass() {
        return teachingclass;
    }

    public void setTeachingclass(String teachingclass) {
        this.teachingclass = teachingclass;
    }

    public String getSno() {
        return sno;
    }

    public void setSno(String sno) {
        this.sno = sno;
    }

    public String getCno() {
        return cno;
    }

    public void setCno(String cno) {
        this.cno = cno;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }


    @Override
    public String toString() {
        return "Sc{" +
                "sno='" + sno + '\'' +
                ", cno='" + cno + '\'' +
                ", grade='" + grade + '\'' +
                ", semester='" + semester + '\'' +
                ", teachingclass='" + teachingclass + '\'' +
                '}';
    }
}
