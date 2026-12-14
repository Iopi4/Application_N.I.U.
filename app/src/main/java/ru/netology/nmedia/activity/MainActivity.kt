package ru.netology.nmedia.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.launch
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import ru.netoligy.nmedia.dto.Post
import ru.netology.nmedia.R
import ru.netology.nmedia.adapter.OnInteractionListener
import ru.netology.nmedia.adapter.PostAdapter
import ru.netology.nmedia.adapter.PostViewHolder
import ru.netology.nmedia.databinding.ActivityMainBinding
import ru.netology.nmedia.viewmodel.PostViewModel

class MainActivity : AppCompatActivity() {

    //создадим ссылку на ViewModel
    private val viewModel: PostViewModel by viewModels()
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge() //Что бы вся поверхность экрана использовалась в приложении

        // Принудительно включаем adjustResize для современных Android (API 30+)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val padding = resources.getDimensionPixelSize(R.dimen.common_spacing)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            //Добавлено, что бы разметка экрана учитывала размер всплывающей клавиатуры.
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime()) //Получаем размер клавиатуры
            v.setPadding(
                systemBars.left + padding,
                systemBars.top + padding,
                systemBars.right + padding,
                maxOf(systemBars.bottom, ime.bottom) + padding //Выбираем нижний отступ
            )
            insets
        }

        //Создадим единый адаптер через объект интерфейса OnInteractionListener и получим ссылки на его методы
        val adapter = PostAdapter(object : OnInteractionListener {
            override fun like(post: Post) {
                viewModel.likeById(post.id)
            }
            //3.1 Переопределим метод для возможности отправки текста поста в другое приложение
            override fun share(post: Post) {
                viewModel.shareById(post.id)
                //1. Создаётся intent на отправку текста (копируем текст поста)
                val intent = Intent().apply { //apply - одновременное обращение к свойствам объекта вместе с его созданием
                    action = Intent.ACTION_SEND
                    putExtra(Intent.EXTRA_TEXT, post.content)
                    //Intent.EXTRA_TEXT - это специальная константа по которой любое приложение получит данные из интента
                    type = "text/plain"
                }
                //2. Создаётся intent на показ Chooser'а (меню выбора)
                val shareIntent = Intent.createChooser(intent, getString(R.string.chooser_share_post))
                //3. startActivity приводит к запуску компонента Activity через выбор
                startActivity(shareIntent)
            }

            override fun edit(post: Post) {
                viewModel.edit(post)
            }

            override fun remove(post: Post) {
                viewModel.removeById(post.id)
            }
        }
        )
        //далее ссылаемся на разметку поста в виде списка List, который в свойю очередь ссылается на разметку card-post и передаем ему созданный нами adapter
        binding.List.adapter = adapter


        //Подписываемся на данные, вызываем функцию observe, в нее передадим то,что отслеживает жизненный цикл Activity, ее текущее значение это this
        viewModel.data.observe(this) { posts ->
            // новый метод submitList для обновления данных в список постов из LiveData в отдельном потоке
            // и с небольшой задержкой
            val newPost = posts.size > adapter.currentList.size && adapter.currentList.isNotEmpty()
            //adapter.currentList.isNotEmpty() - это проверка на то, что поле постов не пустое, что бы сохранить положение экрана при повороте


            adapter.submitList(posts) { //Для того, что бы скроллинг попадал сразу в список последнего поста,
                if (newPost){
                    // то надо добавить лямбда выражение сразу после обновления поста
                    binding.List.smoothScrollToPosition(0)
                }
            }
        }

        /**
         * Здесь мы создаём Explicit Intent, указывая, объект какого класса его должен
         * обрабатывать. И мы не только запускаем Activity, мы ещё запускаем его
         * с требованием вернуть нам назад результат (то есть тот текст, который введёт
         * пользователь)
         */
        //3.1 Зарегистрируем функцию, которая будет вызвана при завершении NewPostActivity
        //1. аргумент NewPostResultContract - это контракт, который мы регистрируем
        //2. аргумент result - это обработчик результата (текста), которые из NewPostActivity нам вернуться
        val postContract = registerForActivityResult(NewPostResultContract) { result ->
            result ?:return@registerForActivityResult //проверка на null
            viewModel.save(result) //вызываем метод сохранения
        }

        //3.1 Для UI мы задействуем специальный компонент, который называется FAB (Floating Action Button):
        binding.add.setOnClickListener{
            viewModel.cancelEdit() // <--- СБРАСЫВАЕМ РЕДАКТИРОВАНИЕ ПЕРЕД ОТКРЫТИЕМ
            postContract.launch() //Вызов зарегистрированной функции, не принимающей аргументов. Передавать `Unit` не требуется.
        }

        /**
         * Получается, что у нас разметки [RecyclerView] , внутри него мы написали адаптер [PostAdapter], а внутри адаптера у нас [PostViewHolder]
        Код задания 2.4 CRUD
        //Что бы текст редактируемого поста показать, надо подписаться на LiveData поля редактирования из разметки
        viewModel.edited.observe(this) { post ->
            //Проверяем, что если id поста не равен 0,значит мы редактируем содержимое поста.
            if (post.id != 0L){
                // Мы начали редактирование
                binding.groupEditPanel.visibility = View.VISIBLE
                // Вставляем текст, который был в посте, в поле edit_text
                binding.editText.text = post.content
                //Устанавливаем текущий текст в поле ввода для редактирования
                binding.content.setText(post.content)

                AndroidUtils.showKeyboard(binding.content) //показываем клавиатуру
            } else {
                // Редактирование отменено или завершено
                binding.groupEditPanel.visibility = View.GONE
            }
        }

        binding.save.setOnClickListener { //вызываем слушатель нажатий на кнопку save
           //получаем текст который ввели в поле
            val text = binding.content.text.toString() //вызываем область текста поста "content", в ней вызываем text и забираем его через метод toString
            if (text.isBlank()) {
                Toast.makeText(
                    this,
                    R.string.error_empty_content,
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            viewModel.save(text)

            AndroidUtils.hideKeyboard(it) //закрываем клавиатуру после отправки поста
            binding.content.setText("") //Сбрасываем поле ввода
            binding.content.clearFocus() //Убираем мигающий курсор
        }

        binding.editClose.setOnClickListener {
            /// Вызываем метод cancelEdit из PostViewModel, который сбросит edited до empty
            viewModel.cancelEdit()
            AndroidUtils.hideKeyboard(it) //закрываем клавиатуру после отправки поста
            binding.content.setText("") //Сбрасываем поле ввода
            binding.content.clearFocus() //Убираем мигающий курсор
        }
         */


        /*
        Итоговый чек-лист:
        В NewPostResultContract.parseResult заменить Intent.EXTRA_TEXT на NewPostActivity.KEY_POST_TEXT и добавить проверку resultCode == AppCompatActivity.RESULT_OK.

        В MainActivity.binding.add.setOnClickListener добавить viewModel.cancelEdit() перед postContract.launch().

        В PostRepositoryInMemoryImpl изменить стартовое значение nextId, чтобы новые посты не пересекались по ID со старыми.

        Добавить app:layout_anchor (из вашего предыдущего вопроса)! Убедитесь, что корневой элемент вашей разметки для MainActivity — это CoordinatorLayout, иначе кнопка "Добавить" (binding.add) может просто не отображаться на экране или находиться за пределами видимости, и вы физически не сможете на нее нажать.

         Вернуть функциональность редактирования постов, что бы это работало на нескольких Активити.
         Редактирование в томже классе что и создание постов, при редактировании передать текс редактируемого поста в NewPostActivity
         Во воью модели вызвать метод Eliot, что бы он заполнил пост который редактируется
         Текст поста передавать через контракт. У конттракта указать тип данных и в креатинтент пололжить

         */

    }
}