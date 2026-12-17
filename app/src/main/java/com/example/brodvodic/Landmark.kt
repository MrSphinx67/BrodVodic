package com.example.brodvodic

data class Landmark(
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val visited: Boolean = false
)

val allLandmarks = listOf(
    Landmark(1, "Tvrđava Brod", "Povijest", "Barokna utvrda iz 18. stoljeća"),
    Landmark(2, "Franjevački samostan", "Povijest", "Samostan i crkva u središtu grada"),
    Landmark(3, "Muzej Brodskog Posavlja", "Kultura", "Povijest i baština brodskog kraja"),
    Landmark(4, "Galerija Ružić", "Kultura", "Galerija umjetnina unutar tvrđave"),
    Landmark(5, "Kuća Brlić", "Kultura", "Kuća obitelji Brlić, dom Ivane Brlić-Mažuranić"),
    Landmark(6, "Korzo", "Kultura", "Glavni gradski trg i šetalište"),
    Landmark(7, "Šetnica uz Savu", "Priroda", "Šetnica uz rijeku Savu"),
    Landmark(8, "Poloj", "Priroda", "Gradska plaža na Savi")
)
