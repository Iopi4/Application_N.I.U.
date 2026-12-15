package ru.netology.nmedia.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import ru.netoligy.nmedia.dto.Post
import ru.netology.nmedia.repository.PostRepository
import ru.netology.nmedia.repository.PostRepositoryInMemoryImpl

private val empty = Post(
    id = 0,
    author = "",
    published = "",
    content = "",
    likedByMe = false,
    likes = 0,
    shares = 0,
    views = 0,
    video = null,
)


class PostViewModel : ViewModel() {

    private val repository: PostRepository =
        PostRepositoryInMemoryImpl() //Наследуемся от PostRepository, Реализуем через PostRepositoryInMemoryImpl
    //private нужен, что бы только через ViewModel можно было взаимодействовать с методами

    val edited = MutableLiveData(empty)

    val data = repository.getAll() //подписались на изменение данных через репозиторий и кладем их в переменную data

    fun likeById(id: Long) { //вызываем метод like через репозиторий
        repository.likedById(id)
    }

    fun shareById(id: Long) { //вызываем метод share через репозиторий
        repository.shareById(id)
    }

    fun removeById(id: Long) { //вызываем метод remove через репозиторий
        repository.removeById(id)
    }

    fun save(text: String){
        edited.value?.let {
            val content = text.trim() //Убирает символы пробелы в начале и в конце текста.
            if (content != it.content){
                repository.save(it.copy(content = content))
            }
        }
        edited.value = empty // Сбрасываем поле ввода после сохранения
    }

    fun edit(post: Post) {
        edited.value = post
    }

    fun cancelEdit(){
        edited.value = empty  // Сбрасываем поле ввода после сохранения
    }

}