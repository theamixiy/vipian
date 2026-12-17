package com.example.vipian.core.constants

import androidx.compose.ui.unit.dp

/**
 * Все размеры приложения в одном месте.
 *
 * Дашборд нарисован в больших числах (круг 742, меню 1240 и т.д.). Это пиксели
 * макета, их нельзя ставить в dp напрямую, иначе всё будет огромным.
 * Мы пересчитываем их через ОДИН коэффициент FIGMA_SCALE.
 *
 * ПРЕДПОЛОЖЕНИЕ: макет шириной 1440 px, целевой экран 390 dp.
 * Если на телефоне всё окажется крупнее или мельче, меняем только число 1440
 * (общий масштаб поменяется сразу везде).
 */
object Dimens {

    private const val DESIGN_WIDTH_PX = 1440f
    private const val TARGET_WIDTH_DP = 390f
    private const val FIGMA_SCALE = TARGET_WIDTH_DP / DESIGN_WIDTH_PX

    /** Переводит размер из макета в dp. */
    private fun fromDesign(px: Int) = (px * FIGMA_SCALE).dp

    // --- Круги кнопки подключения ---
    val FirstCircle = fromDesign(742)
    val SecondCircle = fromDesign(928)
    val ThirdCircle = fromDesign(1100)

    // --- Иконка Wi-Fi внутри кнопки ---
    val WifiIconWidth = fromDesign(437)
    val WifiIconHeight = fromDesign(350)

    // --- Нижнее меню ---
    val BottomBarWidth = fromDesign(1240)
    val BottomBarHeight = fromDesign(242)
    val BottomBarRadius = fromDesign(26)
    val NavIconSize = fromDesign(100)

    // --- Кнопка «Войти» ---
    val EnterButtonWidth = fromDesign(835)
    val EnterButtonHeight = fromDesign(130)
    val EnterButtonRadius = fromDesign(40)

    // --- Карточка IP ---
    val IpCardHeight = fromDesign(243)
    val IpCardRadius = fromDesign(26)
    val IpIconWidth = fromDesign(178)
    val IpIconHeight = fromDesign(113)

    // --- Общие отступы (стандартная сетка кратна 4 dp) ---
    val SpacingXs = 4.dp
    val SpacingS = 8.dp
    val SpacingM = 16.dp
    val SpacingL = 24.dp
    val SpacingXl = 32.dp
    val ScreenPadding = 20.dp

    // --- Блок "карточка IP + пинг" ---
    // Блок стоит в конце: размеры считаются через BottomBarWidth и SpacingS,
    // а Kotlin создаёт свойства объекта по порядку.
    val IpPingGap = SpacingS
    val IpCardWidth = (BottomBarWidth - IpPingGap) * 0.56f
    val PingBadgeWidth = BottomBarWidth - IpPingGap - IpCardWidth
    val ActionIconSize = 20.dp

    // --- Сообщения об ошибках и статистика под статусом подключения ---
    val ErrorMessageHeight = 40.dp
    val StatusDetailsHeight = 72.dp
}
