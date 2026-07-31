package com.nainfigueroa.expensemanager.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nainfigueroa.expensemanager.ui.components.AmountInfoItem
import com.nainfigueroa.expensemanager.ui.theme.Typography

@Composable
fun HomeScreen(modifier: Modifier){
    Column(
        modifier = modifier,
    ) {
        Text("Página principal",
            modifier = Modifier.padding(bottom = 4.dp),
            style = Typography.headlineLarge
        )
        AmountInfoItem(10000, 2000, 10000, "Febrero")
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview(){
    HomeScreen(Modifier.padding(top = 24.dp))
}