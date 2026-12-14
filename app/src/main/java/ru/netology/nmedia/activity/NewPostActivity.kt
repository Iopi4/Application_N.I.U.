package ru.netology.nmedia.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.netology.nmedia.Util.AndroidUtils
import ru.netology.nmedia.databinding.ActivityNewPostBinding

class NewPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNewPostBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityNewPostBinding.inflate(layoutInflater)

        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Читаем текст, переданный из MainActivity
        val initialText = intent?.getStringExtra(KEY_POST_TEXT)

        //Если считываемый текст не равен null, то показываем поле редактирования
        if (initialText != null){
            // Мы начали редактирование
            binding.groupEditPanel.visibility = View.VISIBLE
            // Вставляем текст, который был передан в MainActivity, в поле edit_text
            binding.editText.text = initialText
            //Устанавливаем текущий текст в поле ввода для редактирования
            binding.edit.setText(initialText)

            AndroidUtils.showKeyboard(binding.edit) //показываем клавиатуру
        } else {
            // Редактирование отменено или завершено
            binding.groupEditPanel.visibility = View.GONE
        }


        binding.editClose.setOnClickListener {
            /// Вызываем метод RESULT_CANCELED для выхода из NewActivity (аналогично кнопке "ok")
            setResult(RESULT_CANCELED)
            finish()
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
object NewPostResultContract: ActivityResultContract<String?, String?>(){
    //3.2 Нам надо в NewPostActivity передать текст поста. Замениим input: Unit на input: String
    /*
    Unit (вход): означает, что при запуске этой Activity не нужно передавать никаких входных данных.
    В Kotlin, когда методу или классу не требуется входной параметр, принято использовать Unit для обозначения "пустого" значения.
    String (выход): означает, что после завершения этой Activity ожидается получение данных типа String в качестве результата.
     */

    //Отвечает за формирования Intent и запуска новой Активити.
    override fun createIntent(context: Context, input: String?): Intent =
        //Указываем какую Активити запустить
        Intent(context, NewPostActivity::class.java).apply{
            //кладём переданный текст в Intent под ключом KEY_POST_TEXT
            putExtra(NewPostActivity.KEY_POST_TEXT, input)
        }
    //через context методу передается окружение, оно необходимо для запуска Активити
    //Через input передаются входные данные в Intent


    //Метод получения результата из вызванной Активити и его обработка.
    //Вызывается автоматически, когда Activity завершается (finish)
    override fun parseResult(resultCode: Int, intent: Intent?): String? {
        //БЫЛО: intent?.getStringExtra(KEY_POST_TEXT)

        if (resultCode != AppCompatActivity.RESULT_OK) return null
        //достаём текст из intent по ключу KEY_POST_TEXT и возвращаем его.
        return intent?.getStringExtra(NewPostActivity.KEY_POST_TEXT)
    }
}