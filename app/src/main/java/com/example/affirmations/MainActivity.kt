package com.example.affirmations

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.affirmations.data.Datasource
import com.example.affirmations.model.Affirmation
import com.example.affirmations.ui.theme.AffirmationsTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      AffirmationsTheme {
        AffirmationApp()
      }
    }
  }
}

@Composable
fun AffirmationApp() {
  Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
    AppContent(modifier = Modifier.padding(innerPadding))
  }
}

@Composable
fun AppContent(modifier: Modifier = Modifier) {
  Surface(
    modifier = modifier
      .fillMaxSize()
  ) {
    AffirmationList(
      affirmationList = Datasource().loadAffirmations()
    )
  }
}
@Composable
fun AffirmationCard(affirmation: Affirmation, modifier: Modifier = Modifier) {
  Card(modifier = modifier) {
    Column {
      Image(
        painter = painterResource(affirmation.imageResourceId),
        contentDescription = stringResource(affirmation.stringResourceId),
        contentScale = ContentScale.Crop,
        modifier = Modifier
          .fillMaxWidth()
          .height(194.dp)
      )
      Text(
        text = stringResource(affirmation.stringResourceId),
        style = MaterialTheme.typography.headlineSmall,
        modifier = Modifier.padding(16.dp)
      )
    }
  }
}

@Composable
fun AffirmationList(affirmationList: List<Affirmation>, modifier: Modifier = Modifier) {
  LazyColumn(modifier = modifier) {
    items(affirmationList) {affirmation ->
      AffirmationCard(
        affirmation = affirmation,
        modifier = Modifier.padding(8.dp)
      )
    }
  }
}

@Preview(
  showBackground = true,
  showSystemUi = true
)
@Composable
fun Preview() {
  AffirmationsTheme {
    AffirmationApp()
  }
}