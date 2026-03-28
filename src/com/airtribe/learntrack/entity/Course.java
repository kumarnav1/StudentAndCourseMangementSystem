package com.airtribe.learntrack.entity;

import com.sun.org.apache.xpath.internal.operations.Bool;

public class Course {

    private Integer id;
    private String courseName;
    private String description;
    private String durationInWeeks;
    private Boolean active;

    public Course(Integer id, String courseName, String description, String durationInWeeks, Boolean active) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = active;
    }

    public Integer getId() {
        return id;
    }
    public String getCourseName() {
        return courseName;
    }
    public String getDescription() {
        return description;
    }
    public String getDurationInWeeks() {
        return durationInWeeks;
    }

    public Boolean getActive() {
        return active;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public void setDurationInWeeks(String durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public String toString() {
        return "Course{id=" + id + ", Course Name='" + courseName + "', description='" + description  +
                "', duration=" + durationInWeeks + ", active=" + active + '}';
    }
}
