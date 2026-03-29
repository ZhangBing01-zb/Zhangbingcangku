package com.example.attendance.entity;

import java.time.LocalDateTime;

public class AttendanceRecord {
    private String studentId;       // 学号
    private LocalDateTime checkTime; // 打卡时间
    private String status;           // 状态：正常/迟到/缺勤

    public AttendanceRecord() {}

    public AttendanceRecord(String studentId, LocalDateTime checkTime, String status) {
        this.studentId = studentId;
        this.checkTime = checkTime;
        this.status = status;
    }

    // Getter & Setter
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public LocalDateTime getCheckTime() { return checkTime; }
    public void setCheckTime(LocalDateTime checkTime) { this.checkTime = checkTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
