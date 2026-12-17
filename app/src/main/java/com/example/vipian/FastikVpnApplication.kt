package com.example.vipian

import android.app.Application
import android.util.Log
import com.example.vipian.data.source.TestVlessSource
import com.example.vipian.vpn.XrayVersionProvider
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

/**
 * Класс приложения. Android создаёт его ОДИН раз при запуске процесса,
 * раньше любой Activity. @HiltAndroidApp запускает контейнер зависимостей Hilt.
 */
@HiltAndroidApp
class FastikVpnApplication : Application() {

    @Inject lateinit var xrayVersionProvider: XrayVersionProvider
    @Inject lateinit var testVlessSource: TestVlessSource

    override fun onCreate() {
        super.onCreate()

        // Проверку делаем только в отладочной сборке.
        if (BuildConfig.DEBUG) {
            logCoreSmokeTest()
        }
    }

    // "Дымовой тест": библиотека подключена, а ссылка разбирается.
    // Саму ссылку и секреты в лог не пишем: toString модели их скрывает.
    private fun logCoreSmokeTest() {
        Log.i(TAG, "Версия Xray: ${xrayVersionProvider.getVersion()}")

        testVlessSource.getConfig()
            .onSuccess { Log.i(TAG, "Сервер разобран: $it") }
            .onFailure { Log.w(TAG, "Не удалось разобрать ссылку: ${it.message}") }
    }

    private companion object {
        const val TAG = "FastikVPN"
    }
}
