package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.table.Student;

import java.util.List;

public interface StudentMapper {

    List<Student> selectStudentALL();
    List<Student> selectStudentByName(String name);
    List<String> selectStudentColumnByName(String name);
    /*
    * 条件查询，如果有多个参数，要用@Param("SQL参数占位符名称")
    *
    * */
    List<Student> selectByCondition(@Param("columnName") String columnName,@Param("likeCondition") String likeCondition);
    void add(Student student);
    void deleteById(String sno);
    void  updateStudentSno(String sname,String sno);
}
