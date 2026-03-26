package com.teils.common.suggestions.data.source.remote.suggestionsapi

internal enum class SuggestionsApiFeature(val url: String) {
    NAME("/fio"),
    ADDRESS("/address"),
    EMAIL("/email"),
    PARTY("/party"),
    FMS_UNIT("/fms_unit"),
    POSTAL_UNIT("/postal_unit"),
    CAR_BRAND("/car_brand"),
}