package com.tecsup.gitfolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.tecsup.gitfolio.ui.navigation.NavGraph
import com.tecsup.gitfolio.ui.theme.GitFolioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GitFolioTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}

