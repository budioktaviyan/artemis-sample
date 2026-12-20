package com.example.transferdemo

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class TransferComposeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TransferScreen(
                onContinue = { Toast.makeText(this, "Demo only", Toast.LENGTH_SHORT).show() }
            )
        }
    }
}

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun TransferScreen(onContinue: () -> Unit) {
    // testTagsAsResourceId lets UI Automator read the test tags as resource ids.
    Column(
        Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .semantics { testTagsAsResourceId = true }
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(56.dp)
                .testTag("toolbar")
                .background(colorResource(R.color.bg_brand_bolder))
                .padding(start = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text("Transfer", style = TextStyle(Color.White, 20.sp, FontWeight.Bold))
        }

        Column(
            Modifier
                .weight(1f)
                .padding(16.dp)
        ) {
            BodyText("Transfer from", Modifier.testTag("label_from"))
            AccountCard(Modifier.testTag("card_from")) {
                AccountName("Main Savings")
                BodyText("1234 5678 90", Modifier.padding(top = 4.dp))
            }

            Spacer(Modifier.height(24.dp))
            BodyText("Transfer to", Modifier.testTag("label_to"))
            AccountCard(Modifier.testTag("card_to")) {
                AccountName("Holiday Fund")
                BodyText("0987 6543 21", Modifier.padding(top = 4.dp))
            }

            Spacer(Modifier.height(36.dp))
            BodyText("Transfer amount", Modifier.testTag("label_amount"))
            AmountInput()
        }

        Button(
            onClick = onContinue,
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .height(48.dp)
                .testTag("btn_continue"),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.bg_brand_bold))
        ) {
            Text("Continue", style = TextStyle(Color.White, 16.sp, FontWeight.Bold))
        }
    }
}

@Composable
private fun AccountCard(modifier: Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier
            .padding(top = 8.dp)
            .then(modifier)
            .fillMaxWidth()
            .height(96.dp)
            .border(1.dp, colorResource(R.color.border_secondary), RoundedCornerShape(8.dp))
            .padding(16.dp),
        content = content
    )
}

@Composable
private fun AmountInput() {
    val amount = rememberTextFieldState()
    BasicTextField(
        state = amount,
        modifier = Modifier
            .padding(top = 8.dp)
            .testTag("input_amount")
            .fillMaxWidth()
            .height(56.dp)
            .border(1.dp, colorResource(R.color.border_secondary), RoundedCornerShape(8.dp)),
        textStyle = TextStyle(colorResource(R.color.fg_primary), 16.sp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        lineLimits = TextFieldLineLimits.SingleLine,
        cursorBrush = SolidColor(colorResource(R.color.bg_brand_bold)),
        decorator = { innerTextField ->
            Box(Modifier.padding(horizontal = 16.dp), contentAlignment = Alignment.CenterStart) {
                if (amount.text.isEmpty()) {
                    Text("IDR 0", style = TextStyle(colorResource(R.color.fg_placeholder), 16.sp))
                }
                innerTextField()
            }
        }
    )
}

@Composable
private fun AccountName(text: String) {
    Text(text, style = TextStyle(colorResource(R.color.fg_primary), 16.sp, FontWeight.Bold))
}

@Composable
private fun BodyText(text: String, modifier: Modifier = Modifier) {
    Text(text, modifier, style = TextStyle(colorResource(R.color.fg_secondary), 14.sp))
}

@Preview(showBackground = true)
@Composable
private fun TransferScreenPreview() {
    TransferScreen(onContinue = {})
}
