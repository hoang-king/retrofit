package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.PostResponseItem
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.foundation.lazy.items

import android.util.Log



class MainActivity : ComponentActivity() {

    private val apiService: ApiService by lazy { RetrofitInstance.getApiService() }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
            var posts by remember { mutableStateOf<List<PostResponseItem>>(emptyList()) }

                LaunchedEffect(Unit) {
                    posts = apiService.getPosts()





                            val response = apiService.getComments(map = mapOf("postId" to "1")
//                                mapOf("body" to "this is my body"),1
//                                PostResponseItem(
//                                    body = "body",
//                                    title = "klaafkfajaf",
//                                    id = 1,
//                                    userId = 1
//                                ),1
                            )
                            Log.d("TAGGG", "POST xong: $response")




                }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyColumn(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        items( items  = posts) { post ->
                            Card ( modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                .fillMaxWidth()
                            ){

                                Text(post.userId.toString())
                                Text(post.title)
                                Text(post.body)
                            }
                        }

                    }



                }
            }



        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}

