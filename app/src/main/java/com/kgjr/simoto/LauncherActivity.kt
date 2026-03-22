package com.kgjr.simoto

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.kgjr.simoto.navigationGraph.NavigationDestinations
import com.kgjr.simoto.ui.theme.SiMotoTheme

class LauncherActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //TODO: need to add some check if needed then need to jump the views
        //for now directly go to the login screen
        val destination = NavigationDestinations.loginScreenMain

        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("destination", destination)
        startActivity(intent)
        finish()
    }
}