package com.nainfigueroa.expensemanager.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nainfigueroa.expensemanager.ui.theme.amountTextStyle
import com.nainfigueroa.expensemanager.ui.theme.entryTextStyle
import com.nainfigueroa.expensemanager.ui.theme.expenditureTextStyle

@Composable
fun AmountInfoItem(totalAmount: Int, entryAmount: Int, expenditureAmount: Int, month: String){
    Card(
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.width(500.dp).padding(24.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                month,
                modifier = Modifier.padding(top = 14.dp, start = 24.dp)
            )
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("$${(totalAmount / 100).toFloat()}",
                    modifier = Modifier.padding(top = 8.dp, bottom = 15.dp),
                    style = amountTextStyle)
                Row(
                    modifier = Modifier.padding(bottom = 25.dp)
                ) {

                    Text("$${(entryAmount / 100).toFloat()}+",
                        modifier = Modifier.padding(end = 24.dp),
                        style = entryTextStyle
                    )
                    Text("$${(expenditureAmount / 100).toFloat()}-",
                        modifier = Modifier.padding(start = 24.dp),
                        style = expenditureTextStyle
                    )
                }
            }

        }
    }
}

@Preview(showBackground = false, showSystemUi = true)
@Composable
fun AmountInfoItemPreview(){
    AmountInfoItem(10000, 2000, 10000, "Febrero")
}