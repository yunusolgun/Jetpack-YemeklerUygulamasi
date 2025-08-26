package com.robusttech.yemekleruygulamasi

import android.annotation.SuppressLint
import android.app.Application
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.google.gson.Gson
import com.robusttech.yemekleruygulamasi.entitiy.Yemekler
import com.robusttech.yemekleruygulamasi.ui.theme.AnaRenk
import com.robusttech.yemekleruygulamasi.ui.theme.YemeklerUygulamasiTheme
import com.robusttech.yemekleruygulamasi.viewmodel.AnasayfaViewModel
import com.robusttech.yemekleruygulamasi.viewmodel.AnasayfaViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YemeklerUygulamasiTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }

                SayfaGecisleri()
            }
        }
    }
}


@Composable
fun SayfaGecisleri() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "anasayfa") {
        composable(route = "anasayfa") {
            Anasayfa(navController)
        }

        composable(
            route = "detay_sayfa/{yemek}", arguments = listOf(
                navArgument("yemek") { type = NavType.StringType }
            )
        ) {
            val json = it.arguments?.getString("yemek")
            val yemek = Gson().fromJson(json, Yemekler::class.java)
            Detaysayfa(yemek = yemek)
        }

    }
}


@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter", "DiscouragedApi")
@Composable
fun Anasayfa(navController: NavController) {
    val context = LocalContext.current
    val viewModel: AnasayfaViewModel = viewModel(
        factory = AnasayfaViewModelFactory(context.applicationContext as Application)
    )
    val yemekListesi = viewModel.yemeklerListesi.observeAsState(listOf())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Yemekler") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AnaRenk,
                    titleContentColor = Color.White
                )
            )
        },
        content = {
            LazyColumn(
                modifier = Modifier.padding(it)
            ) {
                items(
                    count = yemekListesi.value!!.count(),
                    itemContent = {
                        val yemek = yemekListesi.value!![it]
                        Card(
                            modifier = Modifier
                                .padding(5.dp)
                                .fillMaxWidth()
                                .clickable {
                                    val yemekJson = Gson().toJson(yemek)
                                    navController.navigate("detay_sayfa/$yemekJson")
                                }
                        ) {

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .padding(10.dp)
                                    .fillMaxWidth()
                            ) {
                                val activity = LocalActivity.current

                                Image(
                                    bitmap = ImageBitmap.imageResource(
                                        activity?.resources?.getIdentifier(
                                            yemek.yemek_resim_adi,
                                            "drawable",
                                            activity.packageName
                                        )!!
                                    ), contentDescription = "", modifier = Modifier.size(100.dp)
                                )

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Absolute.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        //verticalArrangement = Arrangement.SpaceEvenly,
                                        modifier = Modifier.fillMaxHeight()
                                    ) {
                                        Text(yemek.yemek_adi, fontSize = 20.sp)
                                        Spacer(modifier = Modifier.size(30.dp))
                                        Text("${yemek.yemek_fiyat} TL", color = Color.Blue)
                                    }

                                    Icon(
                                        painter = painterResource(R.drawable.arrow_resim),
                                        contentDescription = ""
                                    )

                                }

                            }
                        }
                    }
                )
            }

        }
    )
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
    YemeklerUygulamasiTheme {
        //Anasayfa()
    }
}
