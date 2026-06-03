package com.example.google_maps_intent

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.google_maps_intent.ui.theme.GooglemapsintentTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()
		setContent {
			GooglemapsintentTheme {
				Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
					Main(Modifier.padding(innerPadding))
				}
			}
		}
	}
}

@Composable
fun QueryBox(state: TextFieldState, modifier: Modifier = Modifier) {
	OutlinedTextField(
		state = state,
		placeholder = { Text("Enter location...") },
		modifier = modifier
	)
}

@Composable
fun ShowMapButton(modifier: Modifier = Modifier, onRedirect: () -> Unit) {
	Button(
		onClick = onRedirect,
		colors = ButtonDefaults.buttonColors(
			containerColor = Color(0xcf36013f),
			contentColor = Color.White
		),
		modifier = modifier,
		shape = RoundedCornerShape(2.dp)
	) {
		Text(
			text = "Show map",
			textAlign = TextAlign.Center
		)
	}
}

fun showMap(context: Context) {
	val gmmIntentUri = Uri.parse("geo:0,0")
	val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
	mapIntent.setPackage("com.google.android.apps.maps")
	context.startActivity(mapIntent)
}

@Composable
fun RedirectButton(modifier: Modifier = Modifier, onRedirect: () -> Unit) {
	Button(
		onClick = onRedirect,
		colors = ButtonDefaults.buttonColors(
			containerColor = Color(0xcf36013f),
			contentColor = Color.White
		),
		modifier = modifier,
		shape = RoundedCornerShape(2.dp)
	) {
		Text(
			text = "Search location",
			textAlign = TextAlign.Center
		)
	}
}

fun redirect(context: Context, query: String) {
	val gmmIntentUri = Uri.parse("geo:0,0?q=$query")
	val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
	mapIntent.setPackage("com.google.android.apps.maps")
	context.startActivity(mapIntent)
}

@Composable
fun Main(modifier: Modifier) {
	val state = rememberTextFieldState()
	val context = LocalContext.current

	Column(modifier = modifier) {
		QueryBox(state = state, Modifier.padding(24.dp).fillMaxWidth())
		ShowMapButton(Modifier.padding(24.dp).fillMaxWidth()) {
			showMap(context)
		}
		RedirectButton(Modifier.padding(24.dp).fillMaxWidth()) {
			redirect(context, state.text.toString())
		}
	}
}