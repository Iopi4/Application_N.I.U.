package ru.netology.nmedia.viewmodel

import androidx.lifecycle.ViewModel
import ru.netology.nmedia.repository.PostRepository
import ru.netology.nmedia.repository.PostRepositoryInMemoryImpl

class PostViewModel : ViewModel() {

    private val repository: PostRepository =
        PostRepositoryInMemoryImpl() //Наследуемся от PostRepository, Реализуем через PostRepositoryInMemory
    //private нужен, что бы только через ViewModel можно было взаимодействовать с методами get() и like()

    val data =
        repository.getAll() //подписались на изменение данных через репозиторий и кладем их в переменную data

    fun likeById(id: Long) { //вызываем метод like через репозиторий
        repository.likedById(id)
    }

    fun shareById(id: Long) { //вызываем метод share через репозиторий
        repository.shareById(id)
    }

    fun removeById(id: Long) { //вызываем метод remove через репозиторий
        repository.removeById(id)
    }

}