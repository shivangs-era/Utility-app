package com.example.utilityapp;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void insert(User user);

    @Query("SELECT * FROM users WHERE username = :username AND password = :password LIMIT 1")
    User login(String username, String password);

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    User findByUsername(String username);

    @Query("SELECT * FROM users WHERE isLoggedIn = 1 LIMIT 1")
    User getLoggedInUser();

    @Update
    void update(User user);

    // Habit DAO methods
    @Insert
    void insertHabit(Habit habit);

    @Query("SELECT * FROM habits")
    List<Habit> getAllHabits();

    @Update
    void updateHabit(Habit habit);

    @Query("DELETE FROM habits WHERE id = :id")
    void deleteHabit(int id);
}
