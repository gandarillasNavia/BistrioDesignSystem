package com.bistrio.ds.icons

import androidx.compose.ui.graphics.vector.ImageVector

object BistrioIcons {
    val Latte: ImageVector get() = categoryLatteIcon
    val Coffee: ImageVector get() = categoryCoffeeIcon
    val Pastry: ImageVector get() = categoryPastryIcon
    val Tea: ImageVector get() = categoryTeaIcon
    val Frappe: ImageVector get() = categoryFrappeIcon
    val Smoothies: ImageVector get() = categorySmoothiesIcon
    val Confectionery: ImageVector get() = categoryConfectioneryIcon
    val Other: ImageVector get() = categoryOtherIcon

    val Home: ImageVector get() = homeIcon
    val Products: ImageVector get() = productsIcon
    val Orders: ImageVector get() = ordersIcon

    fun isOriginalColors(icon: ImageVector): Boolean = icon === Latte
}
