package com.example.vipian.core.constants

/**
 * Длительности анимаций в миллисекундах.
 * Вынесены сюда заранее: анимации кнопки подключения будем подгонять на практике,
 * и менять их удобно в одном месте.
 */
object AnimationConstants {
    const val THEME_SWITCH_MS = 300
    const val CONNECT_BUTTON_MS = 500
    const val PULSE_MS = 3200   // один «вдох» пульсации кнопки
    const val SPIN_MS = 900     // один полный оборот значка обновления пинга
    const val FADE_MS = 250
}
