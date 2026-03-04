package com.app.shoesapp.model

object ProductRepository {

    fun returnShoeList(): List<Item> {
        val shoeList = mutableListOf<Item>()

        val shoeItem1 = Item(
            "Nike Air Max",
            "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400",
            99.99
        )
        shoeList.add(shoeItem1)

        val shoeItem2 = Item(
            "Adidas Ultraboost",
            "https://images.unsplash.com/photo-1587563871167-1ee9c731aefb?w=400",
            79.99
        )
        shoeList.add(shoeItem2)

        val shoeItem3 = Item(
            "Puma RS-X",
            "https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=400",
            149.99
        )
        shoeList.add(shoeItem3)

        val shoeItem4 = Item(
            "New Balance 574",
            "https://images.unsplash.com/photo-1551107696-a4b0c5a0d9a2?w=400",
            129.99
        )
        shoeList.add(shoeItem4)

        val shoeItem5 = Item(
            "Converse Chuck Taylor",
            "https://images.unsplash.com/photo-1607522370275-f14206abe5d3?w=400",
            109.99
        )
        shoeList.add(shoeItem5)

        val shoeItem6 = Item(
            "Vans Old Skool",
            "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?w=400",
            89.99
        )
        shoeList.add(shoeItem6)

        val shoeItem7 = Item(
            "Jordan Retro 1",
            "https://images.unsplash.com/photo-1552346154-21d32810aba3?w=400",
            199.99
        )
        shoeList.add(shoeItem7)

        val shoeItem8 = Item(
            "Reebok Classic",
            "https://images.unsplash.com/photo-1539185441755-769473a23570?w=400",
            169.99
        )
        shoeList.add(shoeItem8)

        val shoeItem9 = Item(
            "Asics Gel-Kayano",
            "https://images.unsplash.com/photo-1560769629-975ec94e6a86?w=400",
            119.99
        )
        shoeList.add(shoeItem9)

        val shoeItem10 = Item(
            "Fila Disruptor",
            "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?w=400",
            149.99
        )
        shoeList.add(shoeItem10)

        return shoeList
    }
}