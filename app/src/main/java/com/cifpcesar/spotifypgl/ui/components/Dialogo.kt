package com.cifpcesar.spotifypgl.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cifpcesar.spotifypgl.ui.theme.SpotifyPGLTheme

/**
 * AlertDialog con información explicativa sobre SoundLab.
 * 
 * Ejemplifica el uso de AlertDialog de Material 3 para mostrar detalles didácticos.
 */
@Composable
fun Dialogo(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier
) {
    AlertDialog(
        modifier = modifier,
        onDismissRequest = onDismissRequest,
        icon = {
            Icon(
                imageVector = Icons.Default.GraphicEq,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        title = {
            Text(
                text = "Acerca de SoundLab",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column {
                Text(
                    text = "Un dialogo (ya lo hemos visto algunas veces).",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismissRequest) {
                Text("Entendido")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun DialogoPreview() {
    SpotifyPGLTheme {
        Dialogo(onDismissRequest = {})
    }
}
