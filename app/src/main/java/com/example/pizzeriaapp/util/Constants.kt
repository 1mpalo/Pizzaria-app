package com.example.pizzeriaapp.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.home.domain.ItemOfFood

object Constants {
    @Composable
    fun getGradientColors() : List<Color> {
        val color1 = colorResource(R.color.firstGradientColor)
        val color2 = colorResource(R.color.secondGradientColor)
        val color3 = colorResource(R.color.thirdGradientColor)
        return listOf(color1,color2,color3)
    }

    const val DATA_STORE = "data-store"

    //Core State
    const val USERNAME = "username"
    const val EMAIL = "email"
    const val USER_ID = "userID"
    const val NAME = "name"
    const val ADRESS = "adress"

    const val EXPAND_SCALE_TIME = 250
    const val SCALE_BUTTON_TIME = 70

    const val OWNER_EMAIL = "furnella@gmail.com"
    const val OWNER_UID = "fxq7ODbnyKZFBTv0qXeKQEbMvvm1"

    const val FIRESTORE_ORDERS_COLLECTION = "Orders"
    const val FIRESTORE_USERS_COLLECTION = "Users"

    //Users fields
    const val FCM_TOKEN = "fcmToken"
    const val PHONE_NUMBER = "phoneNumber"
    const val IS_PHONE_NUMBER_VERIFIED = "phoneNumberVerified"

    @Composable
    fun getMenu() : List<ItemOfFood> {
        val context = LocalContext.current
        return listOf(
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.italian_pizza_image),
                name = "Итальянский квартал",
                description = "Классическая итальянская пицца с ароматными травами, свежими томатами и нежным сыром моцарелла.",
                price = 190,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.mexican_pizza_image),
                name = "Мексиканская",
                description = "Острая пицца с сочным фаршем, перцем халапеньо, кукурузой и сыром — для любителей пикантного вкуса.",
                price = 125,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.tonno_pizza_image),
                name = "Тонно",
                description = "Пицца с тунцом, красным луком и сыром моцарелла — лёгкий и насыщенный морской вкус.",
                price = 125,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.liguria_pizza_image),
                name = "Лигурия",
                description = "Нежный соус песто, сыр и запечённые овощи — пицца с истинным вкусом итальянского побережья.",
                price = 150,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.tonicipolla_pizza_image),
                name = "Тонночипола",
                description = "Тунец, маринованный лук, сыр и фирменный соус — гармония морского вкуса и лёгкой кислинки.",
                price = 150,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.caneliano_pizza_image),
                name = "Канельяно",
                description = "Сыр, ветчина, грибы и фирменные специи — универсальная пицца для любого случая.",
                price = 150,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.pepperoni_pizza_image),
                name = "Пепперони",
                description = "Классика: много пикантной пепперони и расплавленного сыра. Всегда в топе заказов.",
                price = 150,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.napoli_pizza_image),
                name = "Наполи",
                description = "Традиционная пицца с анчоусами, каперсами, оливками и ароматным томатным соусом.",
                price = 150,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.madjore_pizza_image),
                name = "Маджоре",
                description = "Ветчина, грибы, сыр и фирменный соус — простой, но идеально сбалансированный вкус.",
                price = 140,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.bonna_pizza_image),
                name = "Бонна пицца",
                description = "Нежный сыр, ветчина и свежие томаты — лёгкая и мягкая пицца для всей семьи.",
                price = 115,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.quatro_cheese_pizza_image),
                name = "Четыре сыра",
                description = "Комбинация моцареллы, дорблю, чеддера и пармезана — сливочный рай для любителей сыра.",
                price = 140,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.bianka_pizza_image),
                name = "Бьянка",
                description = "Белая пицца без томатного соуса: сливочная основа, моцарелла, курица и орегано.",
                price = 150,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.polo_pizza_image),
                name = "Полло",
                description = "Сочная курица, сыр, сладкий перец и фирменный соус — вкусно и сытно.",
                price = 125,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.furnella_pizza_image),
                name = "Фурнелла",
                description = "Фирменная пицца ресторана: сочные колбаски, бекон, сыр, овощи и секретный соус.",
                price = 200,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.hot_dog_pizza_image),
                name = "Хот дог",
                description = "Пицца со вкусом хот-дога: сосиски, сыр, маринованные огурчики и горчичный соус.",
                price = 195,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.quatro_statei_pizza_image),
                name = "Кватро Статей",
                description = "Пицца, разделённая на 4 вкуса: мясная, грибная, овощная и сырная — для тех, кто хочет всё сразу.",
                price = 190,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.mona_lisa_pizza_image),
                name = "Мона Лиза",
                description = "Нежный сыр, ветчина, шампиньоны и оливки — тонкий изысканный вкус, как настоящее искусство.",
                price = 150,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.cheese_sail_pizza_image),
                name = "Сырный Парус",
                description = "Пицца с двойной порцией сыра, сливочным соусом и тягучей моцареллой — идеал для сыроманов.",
                price = 150,
            ),
            ItemOfFood(
                painter = context.resources.getResourceEntryName(R.drawable.bacon_pizza_image),
                name = "Бекон",
                description = "Много хрустящего бекона, сыр и дымный аромат — пицца для настоящих мясоедов.",
                price = 150,
            )
        )
    }
}