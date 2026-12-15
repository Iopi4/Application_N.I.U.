package ru.netology.nmedia.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ru.netoligy.nmedia.dto.Post


class PostRepositoryInMemoryImpl :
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
            published = "18 мая 2025 в 18:35",
            content = "Российская образовательная онлайн‑платформа (входит в IT‑холдинг TalentTech).",
            likedByMe = false,
            likes = 100,
            shares = 999,
            views = 999_999,
        ),
        Post(
            id = 2,
            author = "Нетология. Университет интернет профессий будущего",
            published = "21 сентября 2025 в 12:05",
            content = "Привет, это новая Нетология! Когда-то Нетология начиналась с интенсива по онлайн-маркетингу. Затем появились курсы по дизайну, разработке, аналитике и управлению. Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов. Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, которая заставляет хотеть больше, целиться выше, бежать быстрее. Наша миссия — помочь встать на путь роста и начать цепочку перемен ·",
            likedByMe = false,
            likes = 1000,
            shares = 999,
            views = 100_000,
        ),
        Post(
            id = 3,
            author = "Нетология. Университет интернет профессий будущего",
            published = "23 октября 2025",
            content = "10 бесплатных курсов по программированию для начинающих",
            likedByMe = false,
            likes = 100,
            shares = 999,
            views = 999_999,
        ),
        Post(
            id = 4,
            author = "Нетология. Университет интернет профессий будущего",
            published = "14 ноября 2025 в 00:05",
            content = "14 бесплатных курсов и занятий по ИИ и нейросетям",
            likedByMe = false,
            likes = 99,
            shares = 100,
            views = 1234,
        ),
        Post(
            id = 5,
            author = "Нетология. Университет интернет профессий будущего",
            published = "03 октября 2025",
            content = "15 бесплатных курсов и занятий по дизайну разных направлений.",
            likedByMe = false,
            likes = 99,
            shares = 100,
            views = 1234,
        ),
        Post(
            id = 6,
            author = "Нетология. Университет интернет профессий будущего",
            published = "21 сентября в 12:05",
            content = "75% молодых предпринимателей уверены: высшее образование — драйвер для бизнеса",
            likedByMe = false,
            likes = 1000,
            shares = 999,
            views = 100_000,
        ),
        Post(
            id = 7,
            author = "Нетология. Университет интернет профессий будущего",
            published = "18 мая в 18:35",
            content = "Российская образовательная онлайн‑платформа (входит в IT‑холдинг TalentTech).",
            likedByMe = false,
            likes = 99,
            shares = 100,
            views = 1234,
            video = "https://rutube.ru/video/6550a91e7e523f9503bed47e4c46d0cb"
        ),
        Post(
            id = 8,
            author = "Нетология. Университет интернет профессий будущего",
            published = "21 сентября в 12:05",
            content = "Привет, это новая Нетология! Когда-то Нетология начиналась с интенсива по онлайн-маркетингу. Затем появились курсы по дизайну, разработке, аналитике и управлению. Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов. Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, которая заставляет хотеть больше, целиться выше, бежать быстрее. Наша миссия — помочь встать на путь роста и начать цепочку перемен ·",
            likedByMe = false,
            likes = 1000,
            shares = 999,
            views = 100_000,
            video = "https://rutube.ru/video/6550a91e7e523f9503bed47e4c46d0cb"
        ),
    ).reversed()


    /**
    Первый новый пост получит id = 1, но пост с id = 1 уже есть в списке.
    likeById, removeById, edit — они будут менять/удалять сразу оба поста с одинаковым ID.
    Присовим nextId максимальным существующим ID:
     */
    private var nextId: Long = posts.maxOfOrNull { it.id } ?:0L

    //Создадим объект реализующий LiveData, т.е. подпишемся на изменения в Post
    private val data = MutableLiveData(posts) // Изменяемая "коробка" с данными.

    override fun getAll(): LiveData<List<Post>> =
        data // Отдаем наружу данные из коробки "только для чтения"

    /**
     * Разбор выражения it.id != id
     * it — это очередной объект Post из списка posts (обезличенный объект поста).
     * it.id — свойство id текущего поста (тип Long).
     * Если ID текущего поста не совпадает с переданным id — вернуть пост без изменений (it).
     * Иначе (если совпадает) — вернуть изменённую копию поста (it.copy(...)), где мы вносим изменения.
     */

    //2. Реализуем поведение функции Like
    override fun likedById(id: Long) {
        posts = posts.map {
            if (it.id != id) it else it.copy(
                likedByMe = !it.likedByMe,
                likes = if (!it.likedByMe) it.likes + 1 else it.likes - 1
            )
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
    //Метод удаления поста
    override fun removeById(id: Long) {
        posts = posts.filter { it.id != id } //условие: «оставить пост, если его id не равен переданному id».
        data.value = posts
    }
    //Метод сохранения нового поста
    override fun save(post: Post) {
       if (post.id == 0L){
           posts =listOf(post.copy(id = ++nextId, author = "Me", published = "Today")
           ) + posts
           data.value = posts
           return
       }

        posts = posts.map {
            //Если id поста который нам попался не равен id поста, который мы редактируем, то
            //оставляем без изменений, либо заменяем содержимое content
            //3.2 Добавлено сохранение видео, иначе после редактирования поста, видео не сохраняется.
            if (it.id != post.id) it else it.copy(content = post.content, video = post.video)

        }
        data.value = posts // Обязательно уведомляем LiveData
    }

    /**
     * Как работает логика с LiveData (по шагам)
     * Внутри репозитория создан MutableLiveData(post)
     * Когда объект из экрана вызывает функцию repository.get(), она получает ссылку на этот объект
     * т.е. подписывается на изменения.
     *
     * Когда вызываем like() или любой другой метож, срабатывает post = post.map{...} — создается новый объект Post
     * data.value = post — в LiveData кладется новая ссылка. В этот момент LiveData автоматически уведомляет всех своих подписчиков, и они перерисовывают экран.
     */

}