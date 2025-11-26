package org.example.controller;

import org.example.mapper.CourseMapper;
import org.example.mapper.StudentMapper;
import org.example.table.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {
    @Autowired
    private CourseMapper courseMapper;

    //查询所有的选课情况
    @GetMapping("/Course/all")
    public List<Course> getAllCourses(){
        return courseMapper.selectCourseALL();
    }

    //按列查询
    @GetMapping("/Course/column")
    public List<String> selectCourseColumn(@RequestParam String column){
        return courseMapper.selectCourseByColumn( column);
    }

    @GetMapping("/Course/cno")
    public List<Course> selectCourseCno(@RequestParam String cno){
        return courseMapper.selectCourseByCno( cno);
    }

    @GetMapping("/Course/delete")
    public void deleteCourse(@RequestParam String cno){
        courseMapper.deleteByCno(cno);
    }

    @PostMapping("/Course/add")
    public String addCourse(@RequestBody Course course){
        courseMapper.add(course);
        return "添加成功";
    }
    @PostMapping("/Course/update")
    public String updateCourse(@RequestParam String cname,@RequestParam String cno){
        courseMapper.updateCourseCname(cname,cno);
        return "修改成功！";
    }
}
