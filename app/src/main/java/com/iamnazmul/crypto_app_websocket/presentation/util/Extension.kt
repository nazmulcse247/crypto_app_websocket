package com.iamnazmul.crypto_app_websocket.presentation.util

import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.databinding.BindingAdapter
import com.bumptech.glide.Glide
import com.iamnazmul.crypto_app_websocket.R
import com.iamnazmul.crypto_app_websocket.presentation.util.AppConstants.ITEMS_PER_PAGE
import java.math.BigDecimal
import java.math.RoundingMode
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

// ---------------- IMAGE ----------------

@BindingAdapter("imageUrl")
fun ImageView.loadImage(url: String?) {
    if (!url.isNullOrEmpty()) {
        Glide.with(this.context)
            .load(url)
            .into(this)
    }
}

// ---------------- FORMATTED NUMBER (FIXED TYPE SAFETY) ----------------

@BindingAdapter(
    value = ["formattedNumber", "showSymbol", "maxDigits"],
    requireAll = false
)
fun TextView.setFormattedNumber(
    value: String?,
    showSymbol: Boolean?,
    maxDigits: Int?
) {
    val digits = maxDigits ?: 8
    val symbol = showSymbol ?: false

    text = value?.formatNumber(
        showSymbol = symbol,
        maxDigits = digits
    ) ?: ""
}

// ---------------- CHANGE ----------------

@BindingAdapter("formattedChange")
fun TextView.setFormattedChange(value: String?) {
    val change = value ?: "0"
    val formattedChange = change.formatNumber(maxDigits = 2)
    val doubleValue = formattedChange.toDoubleOrNull() ?: 0.0

    text = change.formatChange()

    val bgRes = when {
        doubleValue > 0 -> R.drawable.green_bg
        doubleValue < 0 -> R.drawable.red_bg
        else -> R.drawable.blue_bg
    }

    setBackgroundResource(bgRes)
}

// ---------------- EXTENSIONS ----------------

fun String.formatNumber(
    showSymbol: Boolean = false,
    symbol: String = "$",
    maxDigits: Int = 8
): String {
    val bd = BigDecimal(this)

    val rounded = bd.setScale(maxDigits, RoundingMode.HALF_UP)

    if (rounded.compareTo(BigDecimal.ZERO) == 0) {
        return if (showSymbol) "${symbol}0.00" else "0.00"
    }

    val symbols = DecimalFormatSymbols(Locale.US).apply {
        groupingSeparator = ','
        decimalSeparator = '.'
    }

    val fractionDigits = bd.stripTrailingZeros().scale()
        .coerceAtLeast(0)
        .coerceAtMost(maxDigits)

    val pattern = if (fractionDigits > 0) {
        "#,##0." + "0".repeat(fractionDigits)
    } else {
        "#,##0"
    }

    val formatter = DecimalFormat(pattern, symbols)
    val formatted = formatter.format(bd)

    val sign = if (formatted.startsWith("-")) "-" else ""
    val absFormatted = formatted.removePrefix("-")

    return if (showSymbol) "$sign$symbol$absFormatted" else formatted
}

fun Double.formatNumber(
    showSymbol: Boolean = false,
    symbol: String = "$",
    maxDigits: Int = 8
): String {
    return this.toString().formatNumber(
        showSymbol = showSymbol,
        symbol = symbol,
        maxDigits = maxDigits
    )
}

fun String.parseNumber(symbol: String = "$"): Double {
    val cleaned = this.replace(symbol, "")
        .replace(",", "")
        .trim()

    return cleaned.toDoubleOrNull() ?: 0.0
}

fun String.formatChange(maxDigits: Int = 2): String {
    val formatted = this.formatNumber(maxDigits = maxDigits)
    val value = formatted.toDoubleOrNull() ?: 0.0

    return if (value > 0) {
        "+$formatted%"
    } else {
        "$formatted%"
    }
}

// ---------------- UI HELPERS ----------------

fun View.clearFocusAndHideKeyboard() {
    setOnTouchListener { v, event ->
        if (event.action == MotionEvent.ACTION_DOWN) {
            v.clearFocus()
            v.hideKeyboard()
            v.performClick()
        }
        false
    }
}

fun View.hideKeyboard() {
    val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE)
            as InputMethodManager
    imm.hideSoftInputFromWindow(windowToken, 0)
}

// ---------------- LIST PAGINATION ----------------

fun <T> ArrayList<T>.parsedList(position: Int = 0): List<T> {
    val fromIndex = ITEMS_PER_PAGE * position
    val toIndex =
        if ((ITEMS_PER_PAGE * position) + ITEMS_PER_PAGE >= this.size) this.size else (ITEMS_PER_PAGE * position) + ITEMS_PER_PAGE
    return this.subList(fromIndex, toIndex)
}

fun TextView.shimmer(state: ShimmerState, duration: Long = 400L) {
    val colorRes = when (state) {
        ShimmerState.UP -> R.color.green
        ShimmerState.DOWN -> R.color.red
        ShimmerState.NOTR -> R.color.white
    }

    setColor(colorRes)

    if (state != ShimmerState.NOTR) {
        postDelayed({
            setColor(R.color.white)
        }, duration)
    }
}

fun TextView.setColor(color: Int) {
    this.setTextColor(
        ContextCompat.getColor(
            this.context,
            color
        )
    )
}