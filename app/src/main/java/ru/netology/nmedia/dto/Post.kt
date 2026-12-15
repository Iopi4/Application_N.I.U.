package ru.netoligy.nmedia.dto

data class Post (
    val id: Long,
    val author: String,
    val published: String,
    val content: String,
    val likedByMe: Boolean,
    val likes: Int = 0, //У поста должны быть лайки
    val shares: Int = 0, //У поста должны быть ропосты
    val views: Int = 0, //У поста должны быть просмотры
    val video: String? = null, //Ссылка на видео
)