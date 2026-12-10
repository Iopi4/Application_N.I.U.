package ru.netology.nmedia.Util

import android.content.Context
import android.view.View
import android.view.ViewTreeObserver
import android.view.inputmethod.InputMethodManager

/**
 * После сохранения поста нужно скрывать клавиатуру, поэтому мы написали
 * вспомогательную функцию, которая это делает.
 * Отвечает за это специальный системный сервис. Чтобы его получить,
 * нам нужен Context. И соответствующий метод позволяет скрыть клавиатуру.
 * Особой логики тут нет, кроме того, что это одна из частей API, которая
 * спроектирована ужасно
 */

object AndroidUtils {
    fun hideKeyboard(view: View){
        val imm = view.context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }

    fun showKeyboard(view: View){
        if (view.hasWindowFocus()){
            showKeyboardNow(view)
        } else {
            view.viewTreeObserver.addOnWindowFocusChangeListener(object : ViewTreeObserver.OnWindowFocusChangeListener {
                override fun onWindowFocusChanged(p0: Boolean) {
                    if (p0){
                        showKeyboardNow(view)
                        view.viewTreeObserver.removeOnWindowFocusChangeListener { this }
                    }
                }
            })
        }
    }

    private fun showKeyboardNow(view: View){
        if (!view.isFocused) return

        val imm = view.context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT )
    }
}