package com.example.exa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exa.ui.theme.ExaTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TabRow
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exa.R

sealed class Screen {
    object SignIn: Screen()
    object SignUp: Screen()
    object Main: Screen()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExaTheme {
                var currentScreen by remember {mutableStateOf<Screen>(Screen.SignIn)}

                when (currentScreen) {
                    Screen.SignIn -> CinemaSignin(
                        modifier = Modifier,
                        onNavigateToSignup = { currentScreen = Screen.SignUp},
                        onNavigateToMain = {currentScreen = Screen.Main}
                    )
                    Screen.SignUp -> CinemaSingup(
                        modifier = Modifier,
                        onNavigateToSignin = { currentScreen = Screen.SignIn}
                    )
                    Screen.Main -> CinemaMain(
                        modifier = Modifier,
                        onNavigateToMain = {currentScreen = Screen.SignIn}
                    )
                }

            }
        }
    }
}

@Composable
fun CinemaSignin(modifier: Modifier, onNavigateToSignup: () -> Unit, onNavigateToMain: () -> Unit) {
    var input by remember { mutableStateOf("") }

    val logo = painterResource(R.drawable.logo)

    val orange = Color(0xFFEF3A01)

    Box(
        modifier = modifier
            .wrapContentSize(Alignment.Center)
            .background(Color(0xFF332973))
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(modifier = modifier
            .absoluteOffset(0.dp, -100.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {

            Image(
                painter = logo,
                contentDescription = null,
                modifier = modifier
                    .size(width = 179.dp, height = 95.dp)

            )

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "WorldCinema",
                fontSize = 32.sp,
                color = orange,
                fontWeight = FontWeight(550),
                modifier = modifier
            )

            Spacer(modifier = Modifier.height(100.dp))

            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(51.dp),
                placeholder = { Text("E-mail")},
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
            )

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedTextField(
                value = input,
                onValueChange = { input = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(51.dp),
                placeholder = { Text("Пароль")},
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),

                )

            Spacer(modifier = modifier.height(100.dp))

            Button(onClick = onNavigateToMain,
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(44.dp),
                colors = ButtonDefaults.buttonColors(Color(0xFFEF3A01))) {
                Text(
                    text= "Войти",
                    fontSize = 14.sp,
                )
            }

            Spacer(modifier = modifier.height(15.dp))

            Button(onClick = onNavigateToSignup,
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(44.dp),
                colors = ButtonDefaults.buttonColors(
                    Color.Transparent,
                    Color.White,
                )) {
                Text(
                    text= "Регистрация",
                    fontSize = 14.sp,
                )
            }
        }
    }
}

@Composable
fun CinemaSingup(modifier: Modifier, onNavigateToSignin: () -> Unit) {
    var input by remember { mutableStateOf("") }

    val logo = painterResource(R.drawable.logo)

    val orange = Color(0xFFEF3A01)

    Box(
        modifier = modifier
            .wrapContentSize(Alignment.Center)
            .background(Color(0xFF332973))
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally) {

            Image(
                painter = logo,
                contentDescription = null,
                modifier = modifier
                    .size(width = 179.dp, height = 95.dp)

            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "WorldCinema",
                fontSize = 32.sp,
                color = orange,
                fontWeight = FontWeight(550),
                modifier = modifier
            )



            Spacer(modifier = Modifier.height(50.dp))

            OutlinedTextField(
                value = input,
                onValueChange = { input = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(51.dp),
                placeholder = { Text("Имя")},
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
            )

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedTextField(
                value = input,
                onValueChange = { input = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(51.dp),
                placeholder = { Text("Фамилия")},
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
            )

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(51.dp),
                placeholder = { Text("E-mail")},
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
            )

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedTextField(
                value = input,
                onValueChange = { input = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(51.dp),
                placeholder = { Text("Пароль")},
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
            )

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedTextField(
                value = input,
                onValueChange = { input = it},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(51.dp),
                placeholder = { Text("Повторите пароль")},
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
            )

            Spacer(modifier = modifier.height(100.dp))

            Button(onClick = {},
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(44.dp),
                colors = ButtonDefaults.buttonColors(Color(0xFFEF3A01))) {
                Text(
                    text= "Зарегистрироваться",
                    fontSize = 14.sp,
                )
            }

            Spacer(modifier = modifier.height(15.dp))

            Button(onClick = onNavigateToSignin,
                shape = RoundedCornerShape(4.dp),
                modifier = modifier
                    .width(343.dp)
                    .height(44.dp),
                colors = ButtonDefaults.buttonColors(
                    Color.Transparent,
                    Color.White,
                )) {
                Text(
                    text= "У меня уже есть аккаунт",
                    fontSize = 14.sp,
                )
            }
        }
    }
}

@Composable
fun CinemaMain(modifier: Modifier, onNavigateToMain: () -> Unit) {
    val tabs = listOf("В тренде", "Новое", "Для вас")
    var selectedTabIndex by remember { mutableStateOf(0) }

    val orange = Color(0xFFEF3A01)
    val col = Color(0xFFC4C4C41A)

    Box(
        modifier = modifier
            .background(Color(0xFF332973))
            .fillMaxSize(),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            Box(modifier = Modifier.size(375.dp, 400.dp)) {
                Image(
                    painter = painterResource(R.drawable.image_1),
                    contentDescription = null,
                    modifier = Modifier.size(375.dp, 400.dp)
                )

                Image(
                    painter = painterResource(R.drawable.mag_1),
                    contentDescription = null,
                    modifier = Modifier
                        .size(240.dp, 98.36.dp)
                        .absoluteOffset(50.dp, 100.dp)
                )

                Image(
                    painter = painterResource(R.drawable.image_2_1_),
                    contentDescription = null,
                    modifier = Modifier.size(375.dp, 400.dp)
                )
            }

            Button(
                onClick = {},
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier
                    .width(134.dp)
                    .height(44.dp)
                    .absoluteOffset(125.dp, -100.dp),
                colors = ButtonDefaults.buttonColors(orange)
            ) {
                Text(text = "Смотреть", fontSize = 14.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))

            TabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = Color(0xFF332973),
                indicator = { tabPositions ->
                    TabRowDefaults.Indicator(
                        color = orange,
                        height = 3.dp,
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex])
                    )
                }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = {
                            Text(
                                text = title,
                                color = if (selectedTabIndex == index) orange else Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            when (selectedTabIndex) {
                0 -> PosterList(listOf(
                    R.drawable.poster1,
                    R.drawable.poster2,
                    R.drawable.poster3,
                    R.drawable.poster4
                ))
                1 -> PosterList(listOf(
                    R.drawable.poster1,
                    R.drawable.poster2,
                    R.drawable.poster3,
                    R.drawable.poster4
                ))
                2 -> PosterList(listOf(
                    R.drawable.poster1,
                    R.drawable.poster2,
                    R.drawable.poster3,
                    R.drawable.poster4
                ))
            }
        }
    }
}

@Composable
fun PosterList(posterIds: List<Int>) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(posterIds.size) { index ->
            val id = posterIds[index]
            Image(
                painter = painterResource(id),
                contentDescription = "Постер $index",
                modifier = Modifier
                    .width(150.dp)
                    .height(220.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
        }
    }
}

@Preview
@Composable
fun Preview() {
    ExaTheme {
        CinemaSignin(modifier = Modifier, {}, {})
    }
}