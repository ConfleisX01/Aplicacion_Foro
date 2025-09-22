package com.example.foro.classes

sealed class ForumPostClass (
    val user: UserClass,
    val title: String,
    val description: String,
    val topic: TopicsClass
) {
    object Post1 : ForumPostClass(
        UserClass.User1,
        "¿La mejor secuela?",
        "Helldivers 2 demuestra cómo una secuela puede superar al original en todos los aspectos.",
        TopicsClass.Action
    )

    object Post2 : ForumPostClass(
        UserClass.User2,
        "¿Juegos de terror que recomienden?",
        "Busco juegos que realmente den miedo. ¿Alguna joya oculta?",
        TopicsClass.Terror
    )

    object Post3 : ForumPostClass(
        UserClass.User3,
        "Sandbox infravalorados",
        "Muchos hablan de GTA, pero ¿qué opinan de Just Cause o Sleeping Dogs?",
        TopicsClass.Sandbox
    )

    object Post4 : ForumPostClass(
        UserClass.User4,
        "Mejores RPG de la década",
        "¿The Witcher 3 sigue siendo el rey o Baldur's Gate 3 lo supera?",
        TopicsClass.Rpg
    )

    object Post5 : ForumPostClass(
        UserClass.User5,
        "Juegos de aventura con buena historia",
        "Quiero una experiencia narrativa como Life is Strange o Firewatch. ¿Sugerencias?",
        TopicsClass.Adventure
    )

    companion object {
        val allPost = listOf(
            Post1,
            Post2,
            Post3,
            Post4,
            Post5
        )
    }
}