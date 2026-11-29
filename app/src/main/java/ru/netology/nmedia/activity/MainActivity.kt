package ru.netology.nmedia.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.netology.nmedia.Components.formatCount
import ru.netology.nmedia.R
import ru.netology.nmedia.databinding.ActivityMainBinding
import ru.netology.nmedia.databinding.CardPostBinding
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

        //Подписываемся на данные, вызываем функцию observe, в нее передадим то,что отслеживает жизненный цикл Activity, ее текущее значение это this
        viewModel.data.observe(this) { posts ->
            // 1. Очищаем контейнер перед обновлением (чтобы не дублировать карточки)
            binding.container.removeAllViews()
            // 2. Проходимся по каждому посту
            posts.forEach { post ->
                CardPostBinding.inflate(layoutInflater, binding.container, true).apply {
                    author.text = post.author
                    published.text = post.published
                    content.text = post.content
                    countLike.text = formatCount(post.likes)
                    countShare.text = formatCount(post.shares)
                    countView.text = formatCount(post.views)

                    iconLike.setImageResource(
                        if (post.likedByMe) {
                            R.drawable.ic_like_full
                        } else {
                            R.drawable.ic_like_border
                        }
                    )
                    iconLike.setOnClickListener {
                        viewModel.likeById(post.id)
                    }

                    iconShare.setOnClickListener {
                        viewModel.shareById(post.id)
                    }
                }
            }
        }
    }
}