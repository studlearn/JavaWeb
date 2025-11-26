package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.table.Course;

import java.util.List;

public interface CourseMapper {
    List<Course> selectCourseALL();
    List<String> selectCourseByColumn(String column);
    List<Course> selectCourseByCno(String courseName);
    void deleteByCno(String cno);
    void add(Course course);
    void updateCourseCname(String cname,String cno);
}
