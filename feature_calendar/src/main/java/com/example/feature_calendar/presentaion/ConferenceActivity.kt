package com.example.feature_calendar.presentaion

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.feature_calendar.R
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.feature_calendar.domain.GetConferencesUseCase
import org.koin.android.ext.android.inject

class ConferenceActivity: AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.conference_layout)

    }
}