package ru.netology.nmedia.repository

import androidx.lifecycle.LiveData
import org.w3c.dom.Text
import ru.netoligy.nmedia.dto.Post

interface PostRepository {
    fun getAll(): LiveData<List<Post>>

    //LiveData — это интерфейс только для чтения.
    //Позволяет объектам использующим MutableLiveData подписаться на изменения в объектах класса Post.
    fun likedById(id: Long)

    fun shareById(id: Long)

    fun removeById(id: Long) //Метод удаления выбранного поста

    fun save (post: Post) //метод сохранения поста

    fun playVideo(post: Post) //метод воспроизведения видео поста

    /**
     * PostRepository нужен, чтобы изменять данные можно было только через методы этого репозитория, например like()
     */
}