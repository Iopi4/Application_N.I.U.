package ru.netology.nmedia.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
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
typealias OnRemoveListener = (post: Post) -> Unit   //тип для callback'a

/**
 * Класс PostAdapter является наследником класса [RecyclerView] (generic класс), у которого параметр типизации, который
 * отвечает за представление View - Это [PostViewHolder]. это отдельгые классы ViewHolder
 *
 * RecyclerView — этот способ позволяет отображать данные «лимитировано».
 * recycling (переиспользование) существующих View */

class PostAdapter(
    private val onLikeListener: OnLikeListener,
    private val onShareListener: OnShareListener,
    private val onRemoveListener: OnRemoveListener,
    //наследуемся от [ListAdapter] передаем ему два параметра
    // - <T> — тип элементов списка, с которыми будет работать этот адаптер.
    // - <VH> — класс, расширяющий ViewHolder, который будет использоваться адаптером.
    //в Аргумент конструктора передаем [PostDiffCallback]

) : ListAdapter<Post, PostViewHolder>(PostDiffCallback) {

    //функция отвечающая за создание нового View
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        //создаем разметку
        val binding = CardPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        //созданную разметку мы помещаем в конструктор класса
        return PostViewHolder(
            binding, onLikeListener, onShareListener, onRemoveListener
        )
    }

    //Метод связывания, метод который заполняет разметку данными текущего поста
    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = getItem(position)
        holder.bind(post)
    }
}