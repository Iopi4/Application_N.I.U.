package ru.netology.nmedia.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ru.netoligy.nmedia.dto.Post


class PostRepositoryInMemory :
    PostRepository { //Натянули интерфейс PostRepository на класс PostRepositoryInMemory
    /**
     * 1. Нужно вернуть подписку на Post
     * 2. Нужно реализовать поведение функции Like
     *    Уведомлять подписчиков об изменении
     */

    //1. Подписываемся на Post. Создаем изменяемый объект нашего класса Post
    private var posts = listOf(
        Post(
            id = 1,
            author = "Нетология. Университет интернет профессий будущего",
            published = "18 мая в 18:35",
            content = "Российская образовательная онлайн‑платформа (входит в IT‑холдинг TalentTech).",
            likedByMe = false,
            likes = 100,
            shares = 999,
            views = 999_999,
        ),
        Post(
            id = 2,
            author = "Нетология. Университет интернет профессий будущего",
            published = "21 сентября в 12:05",
            content = "Привет, это новая Нетология! Когда-то Нетология начиналась с интенсива по онлайн-маркетингу. Затем появились курсы по дизайну, разработке, аналитике и управлению. Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов. Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, которая заставляет хотеть больше, целиться выше, бежать быстрее. Наша миссия — помочь встать на путь роста и начать цепочку перемен ·",
            likedByMe = true,
            likes = 1000,
            shares =1_000,
            views = 100_000,
        )
    )


    //Создадим объект реализующий LiveData, т.е. подпишемся на изменения в Post
    private val data = MutableLiveData(posts) // Изменяемая "коробка" с данными. метод

    override fun getAll(): LiveData<List<Post>> = data // Отдаем наружу данные из коробки "только для чтения"

    //2. Реализуем поведение функции Like
    override fun likedById(id: Long) {
        posts = posts.map {
            if (it.id != id) it else it.copy(likedByMe = !it.likedByMe, likes = if (!it.likedByMe) it.likes + 1 else it.likes -1)
        }
        data.value = posts
    }

    override fun shareById(id: Long) {
        posts = posts.map {
            if (it.id != id) it else it.copy(shares = it.shares + 1)
        }
        data.value = posts
        println("shares + 1")

    }

    /**
     * Как работает логика с LiveData (по шагам)
     * Внутри репозитория создан MutableLiveData(post)
     * Когда объект из экрана вызывает функцию repository.get(), она получает ссылку на этот объект
     * т.е. подписывается на изменения.
     *
     * Когда вызываем like(), срабатывает post = post.copy(...) — создается новый объект Post
     * data.value = post — в LiveData кладется новая ссылка. В этот момент LiveData автоматически уведомляет всех своих подписчиков, и они перерисовывают экран.
     */

}