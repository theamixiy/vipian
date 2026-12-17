package com.example.vipian.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Tune
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.vipian.R

/**
 * Вкладки нижнего меню.
 *
 * Перечисление задаёт иконку и подпись каждой вкладки в одном месте,
 * чтобы нижнее меню и переключение экранов использовали один и тот же источник.
 */
enum class AppTab(
    val icon: ImageVector,
    @StringRes val labelRes: Int
) {
    HOME(Icons.Filled.Home, R.string.tab_home),
    LOGIN(Icons.Filled.Person, R.string.tab_login),
    SETTINGS(Icons.Filled.Tune, R.string.tab_settings)
}
