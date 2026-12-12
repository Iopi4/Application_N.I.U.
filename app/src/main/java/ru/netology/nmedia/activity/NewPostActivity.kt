package ru.netology.nmedia.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.netology.nmedia.activity.NewPostActivity.Companion.KEY_POST_TEXT
import ru.netology.nmedia.databinding.ActivityNewPostBinding

class NewPostActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val binding = ActivityNewPostBinding.inflate(layoutInflater)

        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        /**
         * Обработчик кнопки добавления
         */
        binding.ok.setOnClickListener{
            val text = binding.edit.text.toString()
            if (text.isBlank()){
              setResult(RESULT_CANCELED)
            } else {
                setResult(RESULT_OK, Intent().apply { putExtra(KEY_POST_TEXT, text) })
            }
            finish()
        }
    }


    companion object {
        const val KEY_POST_TEXT = "post_text"
    }
}

/**
 * Для создания Intent и обработки возвращаемого результата создадим
 * класс-посредник NewPostResultContract
 */
object NewPostResultContract: ActivityResultContract<Unit, String?>(){
    /*
    Unit (вход): означает, что при запуске этой Activity не нужно передавать никаких входных данных.
    В Kotlin, когда методу или классу не требуется входной параметр, принято использовать Unit для обозначения "пустого" значения.
    String (выход): означает, что после завершения этой Activity ожидается получение данных типа String в качестве результата.
     */

    //Отвечает за формирования Intent и запуска новой Активити
    override fun createIntent(context: Context, input: Unit): Intent =

        Intent(context, NewPostActivity::class.java)
    //через context методу передается окружение, оно необходимо для запуска Активит
    //Через input передаются входные данные в Intent


    //Метод получения результата из вызванной Активити и его обработка
    override fun parseResult(resultCode: Int, intent: Intent?): String? =
        intent?.getStringExtra(KEY_POST_TEXT)

}