package com.example.channapatnannammapride
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MainDashboard()
        }
    }
}

@Composable
fun ChannapatnaApp() {

    var loggedIn by remember {
        mutableStateOf(false)
    }

    if (loggedIn) {

        MainDashboard()

    } else {

        LoginScreen {
            loggedIn = true
        }
    }
}

@Composable
fun LoginScreen(onLogin: () -> Unit) {

    var name by remember {
        mutableStateOf("")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF001B5E)),
        contentAlignment = Alignment.Center
    ) {

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFF9800)
            ),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.padding(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "🪀 Channapatna Namma Pride",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Authentic Wooden Toy Heritage",
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                    },
                    label = {
                        Text(
                            "Enter Your Name",
                            color = Color.White
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.White,
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = onLogin,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50)
                    )
                ) {

                    Text(
                        text = "ENTER APP",
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun MainDashboard() {

    var toyId by remember {
        mutableStateOf("")
    }

    var verificationResult by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF001B5E))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "🪀 Channapatna-Namma Pride",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "GI Tag Protection & Artisan Recognition",
            color = Color.White
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE91E63)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "✅ Verify My Toy",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = toyId,
                    onValueChange = {
                        toyId = it
                    },
                    label = {
                        Text(
                            "Enter 6-digit Toy ID",
                            color = Color.White
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.White,
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {

                        verificationResult =
                            when (toyId) {

                                "123456" ->
                                    "🎨 Artisan: Ramesh Kumar\nToy: Wooden Elephant"

                                "654321" ->
                                    "🪀 Artisan: Kavya Toys\nToy: Spinning Top"

                                "111222" ->
                                    "🎠 Artisan: Lakshmi Crafts\nToy: Rocking Horse"

                                "777888" ->
                                    "🧸 Artisan: Naveen Crafts\nToy: Wooden Train"

                                "333444" ->
                                    "🎨 Artisan: Shivu Arts\nToy: Color Puzzle"

                                "999000" ->
                                    "🪅 Artisan: Chandan Toys\nToy: Dancing Doll"

                                "555666" ->
                                    "🐘 Artisan: Karnataka Heritage Toys\nToy: Mini Elephant Cart"

                                "121212" ->
                                    "🚂 Artisan: Vinay Creations\nToy: Wooden Toy Train"

                                "232323" ->
                                    "🧩 Artisan: Eco Toy Makers\nToy: Brain Puzzle"

                                "454545" ->
                                    "🐴 Artisan: Traditional Crafts Hub\nToy: Rocking Horse Deluxe"

                                else ->
                                    "❌ Invalid Toy ID"
                            }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50)
                    )
                ) {

                    Text(
                        text = "VERIFY TOY",
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = verificationResult,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFF9800)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "🎥 How It's Made",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                WhiteBullet("Hale wood preparation")
                WhiteBullet("Natural lac dye coloring")
                WhiteBullet("Traditional hand carving")
                WhiteBullet("Eco-friendly polishing")

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "ಕನ್ನಡದ ಹೆಮ್ಮೆ - ಚನ್ನಪಟ್ಟಣ ಆಟಿಕೆಗಳು",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "🧑‍🎨 Meet The Makers",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        WorkshopCard("Maya Toys Workshop")
        WorkshopCard("Royal Lac Arts")
        WorkshopCard("Heritage Wooden Crafts")
        WorkshopCard("Namma Channapatna Toys")
        WorkshopCard("Kaveri Toy Makers")

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "🧸 Toy Catalog",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        ToyCard(
            title = "Spinning Top",
            description = "Eco-friendly spinning toy",
            image = android.R.drawable.ic_menu_gallery
        )

        ToyCard(
            title = "Rocking Horse",
            description = "Traditional rocking horse",
            image = android.R.drawable.ic_menu_gallery
        )

        ToyCard(
            title = "Wooden Puzzle",
            description = "Creative educational puzzle",
            image = android.R.drawable.ic_menu_gallery
        )

        ToyCard(
            title = "Toy Train",
            description = "Classic wooden train",
            image = android.R.drawable.ic_menu_gallery
        )

        ToyCard(
            title = "Wooden Elephant",
            description = "Handcrafted elephant toy",
            image = android.R.drawable.ic_menu_gallery
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF4CAF50)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "🌍 Impact Goals",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                WhiteBullet("Protect GI-tag products")
                WhiteBullet("Support artisan identity")
                WhiteBullet("Promote non-toxic toys")
                WhiteBullet("Preserve Karnataka heritage")
                WhiteBullet("Encourage sustainable play")
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun ToyCard(
    title: String,
    description: String,
    image: Int
) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF009688)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(20.dp)
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Icon(
                painter = painterResource(id = image),
                contentDescription = title,
                tint = Color.Unspecified,
                modifier = Modifier
                    .size(120.dp)
                    .padding(top = 16.dp)
            )

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = description,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun WorkshopCard(name: String) {

    val context = LocalContext.current

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF673AB7)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "📍 $name",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Channapatna, Karnataka",
                color = Color.White
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {

                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(
                            "https://maps.google.com/?q=Channapatna"
                        )
                    )

                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00C853)
                )
            ) {

                Text(
                    text = "OPEN IN GOOGLE MAPS",
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun WhiteBullet(text: String) {

    Text(
        text = "• $text",
        color = Color.White,
        fontSize = 18.sp,
        modifier = Modifier.padding(vertical = 4.dp)
    )
}