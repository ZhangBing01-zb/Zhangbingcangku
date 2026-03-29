package com.example.attendance.controller;

import com.example.attendance.entity.AttendanceRecord;
import com.example.attendance.entity.Student;
import com.example.attendance.service.StudentService;
import com.example.attendance.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    // ==================== Week4 新增：注入 Service ====================
    @Autowired
    private StudentService studentService;

    // ==================== Week2 原有接口（保留不动）====================
    // 任务一：GET接口，返回学生信息
    @GetMapping("/info")
    public String getStudentInfo() {
        return "姓名：张兵，学号：42411102，班级：网络空间安全";
    }

    // 任务二：POST接口，处理考勤打卡
    @PostMapping("/attendance")
    public String checkAttendance(@RequestParam String studentId) {
        return "学号为 " + studentId + " 的学生打卡成功！";
    }

    // 任务三：GET接口，返回课程列表
    @GetMapping("/courses")
    public List<String> getCourseList() {
        return Arrays.asList(
                "Java EE开发实践",
                "计算机网络",
                "数据库原理",
                "操作系统",
                "数据结构与算法"
        );
    }

    // ==================== Week3 接口 + Week4 分层改造 ====================

    /**
     * 路径参数 @PathVariable
     * 访问地址：GET http://localhost:8080/student/42411102
     */
    @GetMapping("/{id}")
    public Result<Student> findById(@PathVariable String id) {
        // 调用 Service 层
        Student student = studentService.getStudentById(id);
        if (student == null) {
            // 模拟数据（不连数据库也能运行）
            student = new Student();
            student.setStudentId(id);
            student.setName("张兵");
            student.setClassName("网络空间安全");
            student.setAge(20);
        }
        return Result.success(student);
    }

    /**
     * 查询参数 @RequestParam
     */
    @GetMapping("/page")
    public Result<List<Student>> findByPage(
            @RequestParam Integer pageNum,
            @RequestParam Integer pageSize
    ) {
        Student s1 = new Student();
        s1.setStudentId("42411102");
        s1.setName("张兵");
        s1.setClassName("网络空间安全");
        s1.setAge(20);

        Student s2 = new Student();
        s2.setStudentId("42411103");
        s2.setName("李四");
        s2.setClassName("网络空间安全");
        s2.setAge(21);

        List<Student> list = Arrays.asList(s1, s2);
        return Result.success(list);
    }

    /**
     * JSON参数 @RequestBody
     */
    @PostMapping
    public Result<String> add(@RequestBody Student student) {
        // 调用 Service 添加学生
        String res = studentService.createStudent(student);
        return Result.success(res);
    }

    /**
     * 扩展：考勤记录提交
     */
    @PostMapping("/attendance/update")
    public Result<String> updateAttendance(@RequestBody AttendanceRecord record) {
        return Result.success("考勤更新成功：学号" + record.getStudentId());
    }
}