package ru.netoligy.nmedia.dto

data class Post (
    val id: Long,
    val author: String,
    val published: String,
    val content: String,
    var likedByMe: Boolean,
    var likes: Int = 0, //У поста должны быть лайки
    var shares: Int = 0, //У поста должны быть ропосты
    var views: Int = 0, //У поста должны быть просмотры
)