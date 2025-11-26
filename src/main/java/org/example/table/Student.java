package org.example.table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

/**
 * Hello world!
 *
 */
public class Student
{
    private String sno;
    private String sname;
    private String ssex;
    private LocalDate sbirthdate; // 若为 LocalDate，需配置日期解析（参考之前的指导）
    private String smajor;

    // 生成对应的 getter/setter（字段名与实体类一致）
    public String getSno() { return sno; }
    public void setSno(String sno) { this.sno = sno; }
    public String getSname() { return sname; }
    public void setSname(String sname) { this.sname = sname; }
    public String getSsex() { return ssex; }
    public void setSsex(String ssex) { this.ssex = ssex; }
    public LocalDate getSbirthdate() { return sbirthdate; }
    public void setSbirthdate(LocalDate sbirthdate) { this.sbirthdate = sbirthdate; }
    public String getSmajor() { return smajor; }
    public void setSmajor(String smajor) { this.smajor = smajor; }

    @Override
    public String toString() {
        return "Student{" +
                "Sno='" + sno + '\'' +
                ", Sname='" + sname + '\'' +
                ", Ssex='" + ssex + '\'' +
                ", Sbirthdate=" + sbirthdate +
                ", Smajor='" + smajor + '\'' +
                '}';
    }
}
