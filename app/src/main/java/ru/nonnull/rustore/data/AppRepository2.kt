package ru.nonnull.rustore.data

data class App(val name: String)

class AppRepository2 {
    fun get(): HashMap<String, ArrayList<ItemApplication>> = hashMapOf(
        Pair<String, ArrayList<ItemApplication>>("Для связи", arrayListOf<ItemApplication>(ItemApplication("VK", "==dadadwadadaw", "AAAAAAAAA", 5), ItemApplication("Telegram", "==dadadwadadaw", "AAAAAAAAA", 5))),
        Pair<String, ArrayList<ItemApplication>>("Шоппинг", arrayListOf<ItemApplication>(ItemApplication("Wildberries", "==dadadhwadadaw", "AAAAAAAAA", 5), ItemApplication("Ozon", "==dadadhwadadaw", "AAAAAAAAA", 5))),
        Pair<String, ArrayList<ItemApplication>>("Прочее", arrayListOf<ItemApplication>(ItemApplication("A", "==dadadwadadaw", "AAAAAAAAA", 5), ItemApplication("B", "==dadadwadadaw", "AAAAAAAAA", 5)))
    )
}