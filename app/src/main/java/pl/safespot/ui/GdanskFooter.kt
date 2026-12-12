package pl.safespot.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import pl.safespot.R
import pl.safespot.data.DailyFooter

@Composable
fun GdanskFooter(grantName: String?, modifier: Modifier = Modifier) {
    val dailyLines = stringArrayResource(R.array.footer_daily_lines)
    val cleanGrantName = DailyFooter.cleanGrantName(grantName)
    val footerText = if (cleanGrantName != null) {
        stringResource(R.string.footer_grant, cleanGrantName)
    } else {
        val todayIndex = DailyFooter.lineIndex(
            DailyFooter.warsawEpochDay(System.currentTimeMillis()),
            dailyLines.size,
        )
        dailyLines[todayIndex]
    }
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.primaryContainer,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.footer_city_sign),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = footerText,
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}
