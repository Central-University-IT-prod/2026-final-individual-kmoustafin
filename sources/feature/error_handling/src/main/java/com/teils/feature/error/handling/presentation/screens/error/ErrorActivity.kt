package com.teils.feature.error.handling.presentation.screens.error

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.teils.core.uikit.presentation.theme.ProdUiTheme

/**
 * # ErrorActivity
 *
 * Activity, которая открывается, если происходит ошибка в MainActivity.
 * Позволяет удержать пользователя внутри жизненного цикла приложения
 * и вернуть его на основной клиентский путь.
 */
@SuppressLint("PublicNonAbstractClasses")
class ErrorActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            ProdUiTheme {
                ErrorView(
                    onTryAgainClick = {
                        val intent = packageManager.getLaunchIntentForPackage(packageName)
                        intent?.addFlags(
                            Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        )
                        startActivity(intent)
                    }
                )
            }
        }
    }
}