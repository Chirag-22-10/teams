package com.sujanix.teams.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.room.Room
import com.sujanix.teams.R
import com.sujanix.teams.db.DataBase
import kotlinx.coroutines.launch


@Composable
fun TopHeader(navigateToForgotPassword: () -> Unit, navigateToHomeScreen: () -> Unit) {
    val context = LocalContext.current
//    val sharedPref = context.getSharedPreferences("user_pref", Context.MODE_PRIVATE)
//    val loggedInEmail = sharedPref.getString("logged_in_email", null)
//    if (loggedInEmail != "" || loggedInEmail != null){
//        navigateToHomeScreen()
//    }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        val (imageRef, loginBackgroundRef, loginBox) = createRefs()
        Image(
            painter = painterResource(id = R.drawable.bg_main),
            contentDescription = "top header",
            modifier = Modifier
                .constrainAs(imageRef) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                }
                .size(180.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.login_image),
            contentDescription = "Login Background",
            modifier = Modifier
                .constrainAs(loginBackgroundRef) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .size(160.dp)
                .padding(top = 30.dp),

            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .constrainAs(loginBox) {
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    end.linkTo(parent.end)
                }
                .padding(top = 250.dp)
                .fillMaxSize()) {
            ConstraintLayout(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp)
                    .align(Alignment.TopCenter)
                    .navigationBarsPadding()
                    .background(color = colorResource(R.color.cardBackground))
            ) {
                val (textRef) = createRefs()
                Column(
                    modifier = Modifier
                        .constrainAs(textRef) {
                            bottom.linkTo(parent.bottom)
                            start.linkTo(parent.start)
                        })
                {
                    Text(
                        text = "Login",
                        modifier = Modifier
                            .padding(start = 16.dp, bottom = 16.dp, top = 16.dp),
                        fontSize = 34.sp,
                        fontStyle = FontStyle.Normal
                    )
                    BasicInputField(
                        email,
                        onEmailChange = { email = it },
                        password,
                        onPasswordChange = { password = it })
                    ButtonsClickAble(
                        navigateToForgotPassword,
                        navigateToHomeScreen,
                        email,
                        password
                    )
                }

            }
        }

    }

}

@Composable
fun BasicInputField(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit
) {
    val passwordVisible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = email,
        onValueChange = onEmailChange,
        label = { Text(text = "Email") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp),
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_email),
                contentDescription = "Email Icon"
            )
        }, minLines = 1,
        singleLine = true

    )
    Spacer(modifier = Modifier.height(10.dp))

    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        label = { Text(text = "Password") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp),
        minLines = 1,
        singleLine = true,
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_password),
                contentDescription = "Password Icon"
            )
        },
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = androidx.compose.ui.text.input.ImeAction.Done
        ),
    )
}

@Composable
fun ButtonsClickAble(
    navigateToForgotPassword: () -> Unit,
    navigateToHomeScreen: () -> Unit,
    text: String,
    password: String
) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val db = remember {
        Room.databaseBuilder(context, DataBase::class.java, "my_database").build()
    }
    val userDao = db.employeeDao()
    var imageData by remember { mutableStateOf<String?>(null) }


    Spacer(
        modifier = Modifier
            .height(16.dp)
    )
    Button(
        onClick = {
            scope.launch {
                val user = if(text.trim() == "chirag@sujanix.com" && password == "Chirag@123"){
                    "Success"
                }
                else{
                    "Failed"
                }

                if (user != "Failed") {
                    Toast.makeText(context, "Login Success", Toast.LENGTH_SHORT).show()
                    navigateToHomeScreen()
                } else {
                    Toast.makeText(context, "Invalid credentials", Toast.LENGTH_SHORT).show()
                }
            }
        }, modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp),
        colors = ButtonDefaults.buttonColors(
            colorResource(R.color.colorMain)
        )

    ) {
        Text(text = "Continue")
    }

    Spacer(
        modifier = Modifier
            .height(16.dp)
    )

    Text(
        text = "Forgot Password?",
        fontSize = 14.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navigateToForgotPassword() })

    Spacer(
        modifier = Modifier
            .height(16.dp)
    )
}