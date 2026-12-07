package com.example.realestate.ui.components

import com.example.realestate.R
import androidx.annotation.ColorRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MetaChip(icon : Int,text : String, modifier: Modifier = Modifier){
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ){
        Image(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size (26.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text (
            text = text,
            color = colorResource(R.color.grey),
            fontSize = 10.sp
        )
    }
}