package com.naveenapps.expensemanager.ui

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.naveenapps.expensemanager.R

enum class HomeScreenBottomBarItems(
    @StringRes val labelResourceID: Int,
    @DrawableRes val iconResourceID: Int,
) {
    Analysis(R.string.analysis, R.drawable.ic_chart),
    Transaction(R.string.transaction, R.drawable.ic_transfer),
    Category(R.string.categories, R.drawable.ic_category),
}
