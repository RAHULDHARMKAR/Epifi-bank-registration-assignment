package com.rahuldharmkar.bankregistration.presentation.screen

import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rahuldharmkar.bankregistration.presentation.viewmodel.BankRegistrationViewModel
import com.rahuldharmkar.bankregistration.ui.theme.FiBlue
import com.rahuldharmkar.bankregistration.ui.theme.FiPurple
import com.rahuldharmkar.bankregistration.ui.theme.LinkPurple
import com.rahuldharmkar.bankregistration.ui.theme.TextGrey

@Composable
fun BankRegistrationRoute(
    viewModel: BankRegistrationViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val activity = context as? Activity

    BankRegistrationScreen(
        panNumber = uiState.panNumber,
        day = uiState.day,
        month = uiState.month,
        year = uiState.year,
        isNextEnabled = uiState.isNextEnabled,
        onPanChanged = viewModel::onPanChanged,
        onDayChanged = viewModel::onDayChanged,
        onMonthChanged = viewModel::onMonthChanged,
        onYearChanged = viewModel::onYearChanged,
        onNextClick = {
            Toast.makeText(
                context,
                "Details submitted successfully",
                Toast.LENGTH_SHORT
            ).show()
            activity?.finish()
        },
        onNoPanClick = {
            activity?.finish()
        }
    )
}

@Composable
private fun BankRegistrationScreen(
    panNumber: String,
    day: String,
    month: String,
    year: String,
    isNextEnabled: Boolean,
    onPanChanged: (String) -> Unit,
    onDayChanged: (String) -> Unit,
    onMonthChanged: (String) -> Unit,
    onYearChanged: (String) -> Unit,
    onNextClick: () -> Unit,
    onNoPanClick: () -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 36.dp)
            .padding(top = 52.dp, bottom = 24.dp)
    ) {
        Text(
            text = "S.",
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(36.dp))

        Text(
            text = "First of the few steps to set\nyou up with a Bank Account",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            lineHeight = MaterialTheme.typography.titleLarge.lineHeight
        )

        Spacer(modifier = Modifier.height(64.dp))

        Text(
            text = "PAN NUMBER",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = panNumber,
            onValueChange = onPanChanged,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Characters,
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Down) }
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = FiBlue,
                cursorColor = FiBlue
            )
        )

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "BIRTHDATE",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            DobField(
                value = day,
                placeholder = "DD",
                modifier = Modifier.width(68.dp),
                onValueChange = onDayChanged,
                imeAction = ImeAction.Next
            )

            DobField(
                value = month,
                placeholder = "MM",
                modifier = Modifier.width(68.dp),
                onValueChange = onMonthChanged,
                imeAction = ImeAction.Next
            )

            DobField(
                value = year,
                placeholder = "YYYY",
                modifier = Modifier.width(140.dp),
                onValueChange = onYearChanged,
                imeAction = ImeAction.Done,
                onDone = {
                    focusManager.clearFocus()
                    if (isNextEnabled) onNextClick()
                }
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = buildAnnotatedString {

                withStyle(
                    style = SpanStyle(
                        color = TextGrey
                    )
                ) {
                    append(
                        "Providing PAN & Date of Birth helps us find and\n" +
                                "fetch your KYC from a central registry by the\n" +
                                "Government of India. "
                    )
                }

                withStyle(
                    style = SpanStyle(
                        color = FiPurple,
                        fontWeight = FontWeight.SemiBold
                    )
                ) {
                    append("Learn more")
                }
            },
            style = MaterialTheme.typography.bodySmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onNextClick,
            enabled = isNextEnabled,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = FiBlue,
                contentColor = Color.White,
                disabledContainerColor = FiBlue.copy(alpha = 0.45f),
                disabledContentColor = Color.White.copy(alpha = 0.75f)
            )
        ) {
            Text(
                text = "NEXT",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        TextButton(
            onClick = onNoPanClick,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = "I don’t have a PAN",
                color = LinkPurple
            )

        }
    }
}

@Composable
private fun DobField(
    value: String,
    placeholder: String,
    modifier: Modifier,
    onValueChange: (String) -> Unit,
    imeAction: ImeAction,
    onDone: (() -> Unit)? = null
) {
    val focusManager = LocalFocusManager.current

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        singleLine = true,
        placeholder = { Text(placeholder) },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = imeAction
        ),
        keyboardActions = KeyboardActions(
            onNext = { focusManager.moveFocus(FocusDirection.Right) },
            onDone = { onDone?.invoke() }
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = FiPurple,
            cursorColor = FiPurple
        )
    )
}