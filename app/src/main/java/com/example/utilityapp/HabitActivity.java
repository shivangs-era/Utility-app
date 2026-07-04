package com.example.utilityapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HabitActivity extends AppCompatActivity {
    private EditText etHabitName;
    private Button btnAddHabit;
    private RecyclerView rvHabits;
    private HabitAdapter adapter;
    private AppDatabase db;
    private List<Habit> habitList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habit);

        db = AppDatabase.getInstance(this);
        etHabitName = findViewById(R.id.etHabitName);
        btnAddHabit = findViewById(R.id.btnAddHabit);
        rvHabits = findViewById(R.id.rvHabits);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        habitList = db.userDao().getAllHabits();
        adapter = new HabitAdapter(habitList);
        rvHabits.setLayoutManager(new LinearLayoutManager(this));
        rvHabits.setAdapter(adapter);

        btnAddHabit.setOnClickListener(v -> {
            String name = etHabitName.getText().toString().trim();
            if (!name.isEmpty()) {
                Habit habit = new Habit(name);
                db.userDao().insertHabit(habit);
                etHabitName.setText("");
                updateList();
            }
        });
    }

    private void updateList() {
        habitList.clear();
        habitList.addAll(db.userDao().getAllHabits());
        adapter.notifyDataSetChanged();
    }

    private class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.HabitViewHolder> {
        private List<Habit> habits;

        public HabitAdapter(List<Habit> habits) {
            this.habits = habits;
        }

        @NonNull
        @Override
        public HabitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_habit, parent, false);
            return new HabitViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull HabitViewHolder holder, int position) {
            Habit habit = habits.get(position);
            holder.tvName.setText(habit.habitName);
            holder.checkBox.setOnCheckedChangeListener(null);
            holder.checkBox.setChecked(habit.isCompleted);
            holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                habit.isCompleted = isChecked;
                db.userDao().updateHabit(habit);
            });
        }

        @Override
        public int getItemCount() {
            return habits.size();
        }

        class HabitViewHolder extends RecyclerView.ViewHolder {
            TextView tvName;
            CheckBox checkBox;

            public HabitViewHolder(@NonNull View itemView) {
                super(itemView);
                tvName = itemView.findViewById(R.id.tvHabitName);
                checkBox = itemView.findViewById(R.id.cbHabit);
            }
        }
    }
}
