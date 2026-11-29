package ru.netology.nmedia

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.netoligy.nmedia.dto.Post
import ru.netology.nmedia.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() //Что бы вся поверхность экрана использовалась в приложении

        setContentView(R.layout.activity_main)

        val binding = ActivityMainBinding.inflate(layoutInflater)

        val like = binding.iconLike //вместо findViewById<ImageView>(R.id.icon_like)
        like.setOnClickListener {
            Log.d("MainActivity", "Click_like")
        }

        val padding = resources.getDimensionPixelSize(R.dimen.common_spacing)

        val post = Post(
            id = 1,
            author = "Нетология. Университет интернет профессий будущего",
            published = "21 мая в 18:35",
            content = "Привет, это новая Нетология! Когда-то Нетология начиналась с интенсива по онлайн-маркетингу. Затем появились курсы по дизайну, разработке, аналитике и управлению. Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов. Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, которая заставляет хотеть больше, целиться выше, бежать быстрее. Наша миссия — помочь встать на путь роста и начать цепочку перемен ·",
            likedByMe = false,
            likes = 999,
            shares = 63_999,
            views = 1_234_567,
        )

        setContentView(binding.root)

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
                post.likedByMe = !post.likedByMe //инвертируем значение true/false и наоборот
                post.likes += if (post.likedByMe) 1 else -1 //меняем счётчик ±1 при нажатии на лайк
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
                post.shares += 1
                countShare.text = formatCount(post.shares)

                println(post.shares) //Для проверки суммирования репостов в LogCat
            }
        }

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
    }
}