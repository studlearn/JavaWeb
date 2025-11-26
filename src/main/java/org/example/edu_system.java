package org.example;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.example.mapper.StudentMapper;
import org.example.table.Student;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class edu_system {
    //加载mybatis的核心配置文件，获取sqlsessionfactory

    public static void main(String[] args) throws IOException {
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        //2.获取 SqlSession对象，用它来执行sql
        SqlSession sqlSession = sqlSessionFactory.openSession(true);

        //3.执行sql
        //List<Student> student = sqlSession.selectList("org.example.mapper.StudentMapper.selectStudentALL");
        //3.1获得StudentMapper的代理对象
        StudentMapper studentMapper = sqlSession.getMapper(StudentMapper.class);
        List<Student> student=studentMapper.selectStudentALL();
        List<Student> liyong= studentMapper.selectStudentByName("李勇");
        List<String> column=studentMapper.selectStudentColumnByName("Sbirthdate");
        System.out.println(column);
        //4.释放资源
        sqlSession.close();
    }
}
