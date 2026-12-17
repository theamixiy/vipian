package com.example.vipian.data.source

import com.example.vipian.BuildConfig
import com.example.vipian.data.vless.VlessLinkParser
import com.example.vipian.domain.model.VlessConfig
import javax.inject.Inject

/** Временный источник: читает тестовую ссылку из local.properties через BuildConfig. */
class TestVlessSource @Inject constructor(
    private val parser: VlessLinkParser
) {

    fun getConfig(): Result<VlessConfig> {
        val link = BuildConfig.VLESS_TEST_LINK

        if (link.isBlank()) {
            return Result.failure(
                IllegalStateException("В local.properties не задана VLESS_TEST_LINK")
            )
        }
        return parser.parse(link)
    }
}
