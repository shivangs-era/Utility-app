package com.example.utilityapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "habits")
public class Habit {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public String habitName;
    public boolean isCompleted;

    public Habit(String habitName) {
        this.habitName = habitName;
        this.isCompleted = false;
    }
}
