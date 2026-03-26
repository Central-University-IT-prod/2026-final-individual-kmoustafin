package com.teils.loans.presentation

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.teils.core.uikit.presentation.theme.ProdUiTheme
import com.teils.core.vibration.presentation.ProdVibrator
import com.teils.core.vibration.presentation.provider.ProdVibratorProvider
import com.teils.feature.navigation.presentation.BaseNavHost
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@SuppressLint("PublicNonAbstractClasses")
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var vibrator: ProdVibrator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            ProdVibratorProvider(vibrator) {
                ProdUiTheme {
                    BaseNavHost()
                }
            }
        }
    }
}