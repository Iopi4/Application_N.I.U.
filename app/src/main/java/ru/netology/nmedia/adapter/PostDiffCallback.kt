package ru.netology.nmedia.adapter

import androidx.recyclerview.widget.DiffUtil
import ru.netoligy.nmedia.dto.Post

/** [DiffUtil] сравнивает два объекта
 * [ItemCallback] Обратный вызов для вычисления разницы между двумя ненулевыми элементами в списке,
 * т.е. указываем объект сравнения,  внашем случае это [Post]
 */

object PostDiffCallback : DiffUtil.ItemCallback<Post>() {
    //переопределяем метод. Сравниваем id старого поста с новым постом.
    override fun areItemsTheSame(oldItem: Post, newItem: Post) = oldItem.id == newItem.id

    //переопределяем метод. Сравниваем содержимое старого поста и нового поста полностью
    override fun areContentsTheSame(oldItem: Post, newItem: Post) = oldItem == newItem
}