package com.nishanth.colorpicker

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ColorPickerWithImage()
        }

    }
}

@Composable
fun ColorPickerDemo() {
    var selectedColor by remember { mutableStateOf(Color.Red) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Selected Color", color = selectedColor, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(16.dp))
        SimpleColorPicker(selectedColor = selectedColor) {
            selectedColor = it
        }
    }
}

@Preview
@Composable
fun previewColorPickerDemo() {
    ColorPickerWithImage()
}

@Composable
fun ColorPickerWithImage() {
    var selectedColor by remember { mutableStateOf(Color.Red) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Image with color overlay (e.g. blend effect)
        Box(
            modifier = Modifier
                .height(200.dp)
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_background), // Replace with your image
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(selectedColor.copy(alpha = 0.4f)) // Overlay with transparency
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // RGB values
        val red = (selectedColor.red * 255).toInt()
        val green = (selectedColor.green * 255).toInt()
        val blue = (selectedColor.blue * 255).toInt()

        Text("RGB: ($red, $green, $blue)", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(16.dp))

        val hexCode = String.format("#%02X%02X%02X", red, green, blue)

        Text("HexCode :${String.format("%s", hexCode)}")

        Spacer(modifier = Modifier.height(16.dp))

        // Color picker
        SimpleColorPicker(
            selectedColor = selectedColor,
            onColorSelected = { selectedColor = it }
        )
    }
}