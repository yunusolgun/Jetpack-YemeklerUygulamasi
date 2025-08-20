package com.robusttech.yemekleruygulamasi

import android.annotation.SuppressLint
import android.util.Log
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.robusttech.yemekleruygulamasi.entitiy.Yemekler
import com.robusttech.yemekleruygulamasi.ui.theme.AnaRenk
import com.robusttech.yemekleruygulamasi.ui.theme.YemeklerUygulamasiTheme

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Detaysayfa(yemek: Yemekler) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(yemek.yemek_adi) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AnaRenk,
                    titleContentColor = Color.White
                )
            )
        },
        content = {
            Column(
                modifier = Modifier
                    .padding(it)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val activity = LocalActivity.current

                Image(
                    bitmap = ImageBitmap.imageResource(
                        activity?.resources?.getIdentifier(
                            yemek.yemek_resim_adi,
                            "drawable",
                            activity.packageName
                        )!!
                    ), contentDescription = "", modifier = Modifier.size(250.dp)
                )

                Text("${yemek.yemek_fiyat} TL", color = Color.Blue, fontSize = 50.sp)

                Button(
                    onClick = {
                        Log.e("TAG", "Yemek:  ${yemek.yemek_adi} sipariş verildi")
                    },
                    modifier = Modifier.size(250.dp, 50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AnaRenk,
                        contentColor = Color.White
                    )
                    ) { Text("Sipariş ver") }

            }
        }
    )
}


@Preview(showBackground = true)
@Composable
fun DetayPreview() {
    YemeklerUygulamasiTheme {
        Detaysayfa(yemek = Yemekler(1, "Köfte", "kofte", 15))
    }
}