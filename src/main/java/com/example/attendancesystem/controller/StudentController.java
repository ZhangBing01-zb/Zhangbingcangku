package com.example.attendancesystem.controller;

import org.springframework.web.bind.annotation.*;
        import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    // 任务一：GET接口，返回学生信息
    @GetMapping("/info")
    public String getStudentInfo() {
        // 模拟返回学生信息
        return "姓名：张兵，学号：42411102，班级：网络空间安全";
    }

    // 任务二：POST接口，处理考勤打卡
    @PostMapping("/attendance")
    public String checkAttendance(@RequestParam String studentId) {
        // 模拟接收学号并返回打卡成功消息
        return "学号为 " + studentId + " 的学生打卡成功！";
    }

    // 任务三：GET接口，返回课程列表
    @GetMapping("/courses")
    public List<String> getCourseList() {
        // 模拟返回课程列表
        return Arrays.asList(
                "Java EE开发实践",
                "计算机网络",
                "数据库原理",
                "操作系统",
                "数据结构与算法"
        );
    }
}