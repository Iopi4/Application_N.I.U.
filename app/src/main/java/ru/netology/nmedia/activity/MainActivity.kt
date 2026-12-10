package ru.netology.nmedia.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import ru.netology.nmedia.R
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

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val padding = resources.getDimensionPixelSize(R.dimen.common_spacing)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left + padding,
                systemBars.top + padding,
                systemBars.right + padding,
                systemBars.bottom + padding
            )
            insets
        }

        //Создадим адаптеры
        val adapter = PostAdapter(
            onLikeListener = { viewModel.likeById(it.id) },
            onShareListener = { viewModel.shareById(it.id) },
            onRemoveListener = {viewModel.removeById(it.id)}
        )
        //далее ссылаемся на разметку поста в виде списка List, который в свойю очередь ссылается на разметку card-post и передаем ему созданный нами adapter
        binding.List.adapter = adapter


        //Подписываемся на данные, вызываем функцию observe, в нее передадим то,что отслеживает жизненный цикл Activity, ее текущее значение это this
        viewModel.data.observe(this) { posts ->
            // новый метод submitList для обновления данных в список постов из LiveData
            adapter.submitList(posts)
        }
        /**
         * Получается, что у нас разметки [RecyclerView] , внутри него мы написали адаптер [PostAdapter], а внутри адаптера у нас [PostViewHolder]
         */
    }
}