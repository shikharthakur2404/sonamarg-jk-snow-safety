package com.shikharthakur2404.sonamarg.jksafety.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SplashScreen(onContinue: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Sonamarg: J&K Snow Safety", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = onContinue, modifier = Modifier.padding(top = 16.dp)) {
            Text("Continue")
        }
    }
}

@Composable
fun PlaceholderScreen(title: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun SettingsScreen(
    onFirstAidClick: () -> Unit,
    onNumbersClick: () -> Unit,
    onAboutClick: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Settings", style = MaterialTheme.typography.headlineMedium)
        OutlinedButton(onClick = onFirstAidClick, modifier = Modifier.padding(top = 16.dp)) {
            Text("First Aid")
        }
        OutlinedButton(onClick = onNumbersClick) {
            Text("Numbers")
        }
        OutlinedButton(onClick = onAboutClick) {
            Text("About")
        }
    }
}
