package com.teils.common.sdui.presentation.actions

/** События, присылаемые SDUI-компонентами в проекте*/
internal enum class SDUIComponentAction(
    val host: String,
    val queryParam: String
) {
    OPEN_LINK(host = "open_link", queryParam = "url"),
    SHARE(host = "share", queryParam = "text");

    companion object {
        fun fromHost(host: String?): SDUIComponentAction? = entries.firstOrNull { it.host == host }
    }
}