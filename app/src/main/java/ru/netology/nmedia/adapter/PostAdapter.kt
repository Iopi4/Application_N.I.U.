package ru.netology.nmedia.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ru.netoligy.nmedia.dto.Post
import ru.netology.nmedia.databinding.CardPostBinding


/**
 * [typealias] это переобозначение типов.
 * (post: Post) -> Unit это лабмда выражение, которой в качестве аргумента должна быть передана функция
 * с параметрами Post, которая возвращает Unit, поэтому мы вводим псевдоним [OnLikeListener]
 */
typealias OnLikeListener = (post: Post) -> Unit     //тип для callback'a
typealias OnShareListener = (post: Post) -> Unit    //тип для callback'a

/**
 * Класс PostAdapter является наследником класса [RecyclerView] (generic класс), у которого параметр типизации, который
 * отвечает за представление View - Это [PostViewHolder]. это отдельгые классы ViewHolder
 *
 * RecyclerView — этот способ позволяет отображать данные «лимитировано».
 * recycling (переиспользование) существующих View */

class PostAdapter (
    private val onLikeListener: OnLikeListener,
    private val onShareListener: OnShareListener
) : RecyclerView.Adapter<PostViewHolder>() {


        //Формируем спсок со всеми постами
        var list = emptyList<Post>()
        set(value) {
            field = value
            notifyDataSetChanged() //данные (notifyDataSetChanged уведомляет RecyclerView об изменении данных)
        }

    //функция отвечающая за создание нового View
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        //создаем разметку
        val binding = CardPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        //созданную разметку мы помещаем в конструктор класса
        return PostViewHolder(
            binding, onLikeListener, onShareListener
        )
    }

    //Метод связывания, метод который заполняет разметку данными текущего поста
    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = list[position]
        holder.bind(post)
    }

    //Метод возвращения количества элементов, что бы адаптер знал сколько в нем элементов всего
    override fun getItemCount(): Int = list.size
}