package com.example.foro.classes

sealed class UserClass (
    val name: String,
    val userName: String,
    val photo: String
) {
    object User1: UserClass("Juan Pablo", "Confleis", "https://picsum.photos/id/338/200/300")
    object User2: UserClass("Ana Karina", "Choka", "https://picsum.photos/id/342/200/300")
    object User3: UserClass("Luis Antonio", "Trokers", "https://picsum.photos/id/349/200/300")
    object User4: UserClass("Martin Alonso", "MARV", "https://picsum.photos/id/375/200/300")
    object User5: UserClass("Luis Roberto", "TheRobert", "https://picsum.photos/id/433/200/300")
}