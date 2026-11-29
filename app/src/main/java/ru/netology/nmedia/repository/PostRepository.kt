package ru.netology.nmedia.repository

import androidx.lifecycle.LiveData
import ru.netoligy.nmedia.dto.Post

interface PostRepository {
    fun get(): LiveData<Post>
    //LiveData — это интерфейс только для чтения.
    //Позволяет объектам использующим MutableLiveData подписаться на изменения в объектах класса Post.
    fun like()

    fun share()
    /**
     * PostRepository нужен, чтобы изменять данные можно было только через методы этого репозитория, например like()
     */
}