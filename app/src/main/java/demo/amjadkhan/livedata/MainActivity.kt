package demo.amjadkhan.livedata

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import demo.amjadkhan.livedata.ui.theme.LiveDataTheme

class MainActivity : ComponentActivity() {

    var _data = MutableLiveData<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        setContent {

            LiveDataTheme {
                var currentData by remember {
                    mutableStateOf(_data.value ?: "NA" )
                }

                LaunchedEffect(Unit) {
                    _data.observe(this@MainActivity, Observer{
                        newValue->
                        currentData = newValue ?: "NA"
                        println("New Value: $newValue")
                    });
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android $currentData",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Column {
            Spacer(modifier= Modifier.height(30.dp))
            Text(
                text = "Hello $name!",
                modifier = modifier
            )
            Button(onClick = {
                _data.value = "Click me pressed"
            }
            ) {
                Text("Click Me")
            }
        }
    }
}
