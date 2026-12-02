package com.example.generated
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
class MainActivity: ComponentActivity(){ override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent { MaterialTheme { HomeScreen() } } } }

package com.example.generated

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable fun HomeScreen() {
 Column(Modifier.fillMaxSize().padding(16.dp)) {
  Text("مرحباً بك")
  Spacer(Modifier.height(12.dp))
  Text("استكشف تصميم تطبيقك")
  Spacer(Modifier.height(12.dp))
  Text("ابدأ الآن")
  Spacer(Modifier.height(12.dp))
  Text("ادخل الجميل")
  Spacer(Modifier.height(12.dp))
  Text("دخول")
  Spacer(Modifier.height(12.dp))
 }
}
