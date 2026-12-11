
package com.smartmobilesecurity.sms

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                SmsDashboard()
            }
        }
    }
}

@Composable
fun SmsDashboard() {
    var scanRequested by remember {
        mutableStateOf(false)
    }

    val backgroundColor = Color(0xFF101827)
    val cardColor = Color(0xFF1E293B)
    val accentColor = Color(0xFF20C997)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "SMS",
            color = accentColor,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "SMART MOBILE SECURITY",
            color = Color.White,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = cardColor
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "DEVICE SECURITY STATUS",
                    color = Color.LightGray,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = if (scanRequested)
                        "Scan requested"
                    else
                        "Not yet scanned",
                    color = accentColor,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (scanRequested)
                        "The security scanning feature is being developed."
                    else
                        "Start your first security check.",
                    color = Color.White,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = {
                        scanRequested = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accentColor
                    )
                ) {
                    Text(
                        text = if (scanRequested)
                            "SCAN REQUESTED"
                        else
                            "SCAN DEVICE",
                        color = backgroundColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "SECURITY FEATURES",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        FeatureCard(
            title = "Installed Applications",
            description = "View applications installed on your phone.",
            cardColor = cardColor,
            accentColor = accentColor
        )

        FeatureCard(
            title = "Network Protection",
            description = "Monitor supported network connections.",
            cardColor = cardColor,
            accentColor = accentColor
        )

        FeatureCard(
            title = "Security Alerts",
            description = "Understand suspicious activities and warnings.",
            cardColor = cardColor,
            accentColor = accentColor
        )

        FeatureCard(
            title = "Security History",
            description = "Review previous security events.",
            cardColor = cardColor,
            accentColor = accentColor
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "SMART MOBILE SECURITY V1.0",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun FeatureCard(
    title: String,
    description: String,
    cardColor: Color,
    accentColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardColor
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = title,
                color = accentColor,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = description,
                color = Color.White,
                fontSize = 13.sp
            )
        }
    }
}
