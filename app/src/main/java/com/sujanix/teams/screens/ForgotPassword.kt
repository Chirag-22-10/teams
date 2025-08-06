package com.sujanix.teams.screens

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.sujanix.teams.R


@Composable
fun ForgotPass(onClickBackToLogin: () -> Unit){
    SendEmailBox(onClickBackToLogin)
}

@Composable
fun SendEmailBox(onClickBackToLogin : () -> Unit){

     ConstraintLayout(modifier = Modifier.fillMaxWidth().statusBarsPadding().padding(start = 24.dp, end = 24.dp, top = 100.dp).background(color = colorResource(
         R.color.cardBackground))) {
         val (bgImageRef, columnRef) = createRefs()

         Column(modifier = Modifier
             .constrainAs(bgImageRef) {
             top.linkTo(parent.top)
             start.linkTo(parent.start)
             end.linkTo(parent.end)
         }){
             Image(
                 painter = painterResource(R.drawable.otp_bg), contentDescription = "otpBg",
                 modifier = Modifier
                     .size(350.dp),
             )
             Spacer(modifier = Modifier.height(160.dp))
         }

         Column (modifier = Modifier
             .fillMaxWidth()
             .padding(start = 24.dp, end = 24.dp, top = 30.dp)
             .constrainAs(columnRef){
                 bottom.linkTo(bgImageRef.bottom)
                 start.linkTo(parent.start)
                 end.linkTo(parent.end)
             }){

             Text(text = "Forgot Password", fontSize = 24.sp)
             InputField()
             Spacer(modifier = Modifier.height(16.dp))
             ButtonSend(onClickBackToLogin, )
             Spacer(modifier = Modifier.height(30.dp))
         }

     }
}

@Composable
fun InputField(){
    var text by remember { mutableStateOf("") }

    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text(text = "Enter Your Email") },
        modifier = Modifier
            .fillMaxWidth(),
    )
}

@Composable
fun ButtonSend(onClickBackToLogin: () -> Unit){
    Button(onClick = {}, modifier = Modifier
        .fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            colorResource(R.color.colorMain)
        )

    ) {
        Text(
            text = "SEND OTP"
        )
    }
    Spacer(modifier = Modifier.height(16.dp))
    Text(text = "Back to Login", fontSize = 14.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().clickable { onClickBackToLogin() })
}