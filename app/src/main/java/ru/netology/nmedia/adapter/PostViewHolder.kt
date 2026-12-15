package ru.netology.nmedia.adapter

import android.view.View
import androidx.appcompat.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import ru.netoligy.nmedia.dto.Post
import ru.netology.nmedia.Components.formatCount
import ru.netology.nmedia.R
import ru.netology.nmedia.databinding.CardPostBinding

/**
 * Класс [PostViewHolder] который хранит уже информацию от View.
 * Он наследуется от стандартного класса [androidx.recyclerview.widget.RecyclerView.ViewHolder]
 * и передаем ему разметку [ru.netology.nmedia.databinding.CardPostBinding] и слушатели нажатий [OnLikeListener] [OnShareListener]
 *
 * Ключевые моменты:
 * 1. При увеличении количества элементов в списке количество создаваемых
 * ViewHolder’ов будет меньше, чем размер списка.
 * 2. В Java и Kotlin внутри интерфейсов и классов можно объявлять другие
 * интерфейсы и классы. Доступ к именам подобных классов осуществляется
 * через точку: RecyclerView.Adapter (смотри [PostAdapter])
 *
 * Важно: всегда в bind переназначайте все поля, а не только те, которые отличаются
 * от значения по умолчанию (иначе получите «предыдущую» версию View).
 */


class PostViewHolder(
    private val binding: CardPostBinding,
    private val OnInteractionListener: OnInteractionListener

    //передадим разметку binding родительскому (базовому) классу
) : RecyclerView.ViewHolder(binding.root) {
    //Метод связывания fun bind (post: Post) у которого аргументом является конкретный тип данных и
    //мы разметку binding заполняем этими данными
    fun bind(post: Post) {
        binding.apply {
            author.text = post.author
            published.text = post.published
            content.text = post.content
            iconLike.text = formatCount(post.likes)
            iconShare.text = formatCount(post.shares)
            iconView.text = formatCount(post.views)


            //У кнопки iconLike вызовем метод isChecked, и будем присваивать ему значение из метода likedByMe
            iconLike.isChecked = post.likedByMe

            iconLike.setOnClickListener {
                OnInteractionListener.like(post)
            }

            iconShare.setOnClickListener {
                OnInteractionListener.share(post)
            }
            menu.setOnClickListener {
                /*
                 * Конструктор PopupMenu для создания нового всплывающего меню, привязанного к определённому элементу (view).
                 * Параметры:
                 * context — контекст, в котором работает всплывающее меню; через него осуществляется доступ к текущей теме, ресурсам и т. д.
                 * anchor — элемент (view), к которому привязывается всплывающее меню. Меню появится под этим элементом, если там достаточно места, в противном случае — над ним.
                 */
                PopupMenu(it.context, it).apply { //создается всплывающее окно. it здесь — это кнопка
                    inflate(R.menu.options_post) //Подгружаются пункты меню из созданного XML-файла ресурсов в папке menu.
                    setOnMenuItemClickListener { item ->
                        //Обработчик клика
                        when(item.itemId) { //проверяем, какой именно пункт нажали.

                            R.id.menu_post_edit -> {
                                OnInteractionListener.edit(post)
                                true
                            }

                            R.id.menu_post_remove -> {
                                OnInteractionListener.remove(post) //если нажали "Удалить", вызывается onRemoveListener(post)
                                true
                            }
                            else -> false
                        }
                    }

                }.show() //Показать меню на экране
            }

            //ОБРАБОТЧИК ВИДЕО
            val hasVideo = !post.video.isNullOrBlank()
            videoGroup.visibility = if (hasVideo) View.VISIBLE else View.GONE

            if (hasVideo) {
                textVideo.text = post.video
                val openVideo = View.OnClickListener { OnInteractionListener.playVideo(post) }
                iconPlay.setOnClickListener(openVideo)
                imageVideo.setOnClickListener(openVideo)
            } else {
                iconPlay.setOnClickListener(null)
                imageVideo.setOnClickListener(null)
            }
        }
    }
}