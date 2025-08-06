package com.sujanix.teams.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.sujanix.teams.R

@Composable
fun Verification(){
    VerifyChangePassword()
}

@Composable
fun VerifyChangePassword(){


    ConstraintLayout(modifier = Modifier.fillMaxWidth().statusBarsPadding().padding(start = 24.dp, end = 24.dp, top = 100.dp).background(color = colorResource(
        R.color.cardBackground))) {

        val (imageRef, textRef) = createRefs()

        Column(modifier = Modifier
            .constrainAs(imageRef){
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }) {
        Image(painter = painterResource(R.drawable.verification_bg), contentDescription = "Change Password Image", modifier = Modifier
            .size(100.dp)

        )
        }
        Spacer(modifier = Modifier.height(60.dp))

        Column(modifier = Modifier
            .constrainAs(textRef){
                bottom.linkTo(imageRef.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        ) {
        Text(text = "Verification Code", modifier = Modifier.fillMaxWidth().padding(top = 60.dp), textAlign = TextAlign.Center, fontSize = 28.sp)

            Text(text = "Enter the OTP sent to your email.", modifier = Modifier.fillMaxWidth().padding(top= 60.dp), textAlign = TextAlign.Center, fontSize = 16.sp)
        }
    }
}


