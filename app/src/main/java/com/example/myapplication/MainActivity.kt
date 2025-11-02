package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet.Constraint
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.main_layout)
        val step_tracker : AppCompatButton = findViewById(R.id.btn_step_tracker)
        step_tracker.setOnClickListener{
            val intent = Intent(this, StepTrackerActivity::class.java)
            startActivity(intent)
        }
        val goal_today : AppCompatButton = findViewById(R.id.btn_goal_today)
        goal_today.setOnClickListener{
            val intent = Intent(this, DailyGoalActivity ::class.java)
            startActivity(intent)
        }
        val goal_friend : AppCompatButton = findViewById(R.id.btn_friends_goal)
        goal_friend.setOnClickListener{
            val intent = Intent(this, WithFriendActivity::class.java)
            startActivity(intent)
        }
        val daily_progress: AppCompatButton = findViewById(R.id.btn_daily_progress)
        daily_progress.setOnClickListener{
            val intent = Intent(this, DailyProgressActivity::class.java)
            startActivity(intent)
        }
    }
}