package com.teils.feature.analytics.presentation.screens.analytics.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.teils.core.uikit.presentation.modifiers.shimmer
import com.teils.core.uikit.presentation.text.ProdUiText
import com.teils.feature.analytics.R
import com.teils.feature.analytics.domain.loangrades.LoanGrade

@Composable
internal fun AnalyticsLoanRiskGradesView(grades: Map<LoanGrade, Float>?) {
    grades?.let {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(32.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(vertical = 24.dp),
        ) {
            ProdUiText(
                text = stringResource(R.string.analytics_screen_loan_risks_title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 24.dp),
            )

            Spacer(Modifier.height(8.dp))

            ProdUiText(
                text = stringResource(R.string.analytics_screen_loan_risks_description),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 24.dp),
            )

            Spacer(Modifier.height(24.dp))

            grades[LoanGrade.HIGH_RISK]?.let { loanRate ->
                AnalyticsLoanRiskGradeItemView(
                    title = stringResource(R.string.analytics_screen_loan_risk_high),
                    loanRate = loanRate,
                    primaryColor = colorResource(R.color.analytics_loan_risk_grade_red),
                )
            }

            Spacer(Modifier.height(16.dp))

            grades[LoanGrade.MEDIUM_RISK]?.let { loanRate ->
                AnalyticsLoanRiskGradeItemView(
                    title = stringResource(R.string.analytics_screen_loan_risk_medium),
                    loanRate = loanRate,
                    primaryColor = colorResource(R.color.analytics_loan_risk_grade_yellow),
                )
            }

            Spacer(Modifier.height(16.dp))

            grades[LoanGrade.LOW_RISK]?.let { loanRate ->
                AnalyticsLoanRiskGradeItemView(
                    title = stringResource(R.string.analytics_screen_loan_risk_low),
                    loanRate = loanRate,
                    primaryColor = colorResource(R.color.analytics_loan_risk_grade_green),
                )
            }
        }
    } ?: AnalyticsLoanRiskGradesView()
}

@Composable
private fun AnalyticsLoanRiskGradeItemView(title: String, loanRate: Float, primaryColor: Color) {
    Row(
        modifier = Modifier.padding(horizontal = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(
            Modifier
                .height(80.dp)
                .width(2.dp)
                .clip(CircleShape)
                .background(primaryColor)
        )

        Spacer(Modifier.width(16.dp))

        Column {
            ProdUiText(
                text = stringResource(R.string.analytics_screen_loan_rate_percent, loanRate),
                style = MaterialTheme.typography.titleLarge,
                color = primaryColor,
            )

            Spacer(Modifier.height(8.dp))

            ProdUiText(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = primaryColor,
            )
        }
    }
}

@Composable
private fun AnalyticsLoanRiskGradesView() {
    Spacer(
        Modifier
            .fillMaxWidth()
            .height(380.dp)
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(32.dp))
            .shimmer()
    )
}