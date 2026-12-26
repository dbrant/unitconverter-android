package com.defianttech.convertme

import kotlinx.serialization.Serializable

/*
 * Copyright (c) 2020 Dmitry Brant
 */
@Serializable
class CustomUnits {
    val version = 1
    val units = mutableListOf<CustomUnit>()

    @Serializable
    class CustomUnit(val id: Int, val categoryId: Int, var baseUnitId: Int, val offset: Double,
                     var multiplier: Double, var name: String)
}
