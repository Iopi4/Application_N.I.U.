package ru.netology.nmedia

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.netology.nmedia.databinding.ActivityMainBinding
import ru.netology.nmedia.viewmodel.PostViewModel

class MainActivity : AppCompatActivity() {

    //создадим ссылку на ViewModel
    private val viewModel: PostViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() //Что бы вся поверхность экрана использовалась в приложении
        setContentView(R.layout.activity_main)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        val padding = resources.getDimensionPixelSize(R.dimen.common_spacing)

        setContentView(binding.root)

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
        viewModel.data.observe(this) { post ->
            //Для того, что бы часто не использовать binding можно поместить его в with()
            with(binding) {
                //Надо привязать текстовую информацию поста к нашим Вьюшкам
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
                //слушатель нажатия на кнопку iconLike
                iconLike.setOnClickListener {
                    viewModel.like() //Вызываем метод для работы с лайками в слушателе нажатий
                    iconLike.setImageResource(
                        if (post.likedByMe) {
                            R.drawable.ic_like_full
                        } else {
                            R.drawable.ic_like_border
                        }
                    )
                    countLike.text = formatCount(post.likes)
                }

                //слушатель нажатия на кнопку iconShare
                iconShare.setOnClickListener {
                    viewModel.share() //Вызываем метод для работы с репостами в слушателе нажатий
                }
            }

        }
    }
}