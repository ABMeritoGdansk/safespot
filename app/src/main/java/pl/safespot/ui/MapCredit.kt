package pl.safespot.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import pl.safespot.R

@Composable
fun OpenStreetMapCredit(modifier: Modifier = Modifier) {
    val credit = buildAnnotatedString {
        withLink(
            LinkAnnotation.Url(
                stringResource(R.string.osm_credit_url),
                TextLinkStyles(SpanStyle(color = Color(0xFF1565C0))),
            ),
        ) {
            append(stringResource(R.string.osm_credit))
        }
    }
    Surface(
        modifier = modifier,
        color = Color.White.copy(alpha = 0.92f),
        shape = MaterialTheme.shapes.extraSmall,
    ) {
        Text(
            text = credit,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            style = MaterialTheme.typography.labelSmall,
        )
    }
}
