package ru.netology.nmedia.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import ru.netology.nmedia.R
import ru.netology.nmedia.databinding.ActivityIntentHandlerBinding

class IntentHandlerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityIntentHandlerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityIntentHandlerBinding.inflate(layoutInflater)


        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //3. Создадим обработку входящего интент через безопасный метод с "?" и isNullOrBlank
        intent?.let{
            if (it.action != Intent.ACTION_SEND){//Если этот action не равен интенту
                return@let //Из лябмды выражения выхода нет, поэтому нужно указываеть метку, если сотавить return, то
                //это будет выход из onCreate, а не из лямбды выражения
            }
            val textIntent = it.getStringExtra(Intent.EXTRA_TEXT) //Intent.EXTRA_TEXT - это ключ записи текста

            //Проверка по условию, что intent плохой, пустой или только из пробелов.
            if (textIntent.isNullOrBlank()) {
                //вызываем Snackbar. Но ему нужен view для отображения, поэтому он создан через binding
               Snackbar.make(binding.root, R.string.error_empty_content, Snackbar.LENGTH_INDEFINITE)
                    //Назначаем кнопку с подписью
                   .setAction(android.R.string.ok) {
                       finish() //Закрываем активити после нажатия кнопки ok
                   }.show()
            }
        }
    }
}