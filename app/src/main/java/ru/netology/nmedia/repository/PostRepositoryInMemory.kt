package ru.netology.nmedia.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ru.netoligy.nmedia.dto.Post
import ru.netology.nmedia.formatCount


class PostRepositoryInMemory :
    PostRepository { //Натянули интерфейс PostRepository на класс PostRepositoryInMemory
    /**
     * 1. Нужно вернуть подписку на Post
     * 2. Нужно реализовать поведение функции Like
     *    Уведомлять подписчиков об изменении
     */

    //1. Подписываемся на Post. Создаем изменяемый объект нашего класса Post
    private var post = Post(
        id = 1,
        author = "Нетология. Университет интернет профессий будущего",
        published = "21 мая в 18:35",
        content = "Привет, это новая Нетология! Когда-то Нетология начиналась с интенсива по онлайн-маркетингу. Затем появились курсы по дизайну, разработке, аналитике и управлению. Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов. Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, которая заставляет хотеть больше, целиться выше, бежать быстрее. Наша миссия — помочь встать на путь роста и начать цепочку перемен ·",
        likedByMe = false,
        likes = 999,
        shares = 6399,
        views = 1_234_567,
    )

    //Создадим объект реализующий LiveData, т.е. подпишемся на изменения в Post
    private val data = MutableLiveData(post) // Изменяемая "коробка" с данными. метод

    override fun get(): LiveData<Post> = data // Отдаем наружу данные из коробки "только для чтения"

    //2. Реализуем поведение функции Like
    override fun like() {
        val isLiked = post.likedByMe //При вызове функции Like мы сохраняем существующее значение
        post = post.copy(
            likedByMe = !isLiked, //Записываем новое инвертированное значение
            likes = if (!post.likedByMe) post.likes + 1 else post.likes - 1 //меняем счётчик ±1 при нажатии на лайк
        )
        //3. Уведомим подписчиков об изменеии
        data.value =
            post //value нужен чтобы положить туда новые данные. (Содержимое MutableLiveData) обратно в Post. Подписанная data получит эти изменения.
    }

    override fun share() {
        val isShares = post.shares //Сохраним существующее количество репостов
        post = post.copy(
            shares = isShares + 1, //Записываем новое значение +1
        )
        //3. Уведомим подписчиков об изменеии
        data.value =
            post //value нужен чтобы положить туда новые данные. (Содержимое MutableLiveData) обратно в Post. Подписанная data получит эти изменения.

        println(post.shares) //Для проверки суммирования репостов в LogCat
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