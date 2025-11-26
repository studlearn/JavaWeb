package org.example.controller;

import org.example.mapper.StudentMapper;
import org.example.table.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentMapper studentMapper;

    /*
     * GetMapping请求，用于将 HTTP 的 GET 请求 绑定到对应的方法上
     * @RequestParam 用于从 HTTP 请求的参数中获取值，并绑定到方法的参数上。如果没有参数会返回400的错误
     * 这些注解本质上属于 Spring Framework（Spring 核心框架）
     * 中的 Spring MVC 模块（用于处理 Web 请求的核心组件）。
     * */
    @GetMapping("/students/all")
    public List<Student> getAllStudents(){
        return studentMapper.selectStudentALL();
    }

    //按照姓名查询学生
    @GetMapping("/students/name")
    public List<Student> getStudentByName(@RequestParam String name){
        return studentMapper.selectStudentByName(name);
    }

    //查找某一列
    @GetMapping("/students/column")
    public List<String> getStudentColumn(@RequestParam String columnName) {
        return studentMapper.selectStudentColumnByName(columnName);
    }


    @GetMapping("/students/like")
    public List<Student> likeStudent(
            @RequestParam String columnName,
            @RequestParam String keyword
    ) {

      //  String likeCondition = keyword;
        return studentMapper.selectByCondition(columnName, keyword);
    }

    @PostMapping("/students/add")
    public String addStudent(@RequestBody Student  student) {
        System.out.println("接收到前端 Student 对象：" + student);
        studentMapper.add(student);
        return "学生添加成功";
    }

    @GetMapping("students/delete")
    public void deleteStudent(@RequestParam String sno) {
        studentMapper.deleteById(sno);
    }

    @PostMapping("/students/update")
    public void updateStudent(@RequestParam String sname,@RequestParam String sno) {
        studentMapper.updateStudentSno(sname,sno);
    }
}
