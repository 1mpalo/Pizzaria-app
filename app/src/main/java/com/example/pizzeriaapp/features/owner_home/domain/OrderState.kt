package com.example.pizzeriaapp.features.owner_home.domain

import com.example.pizzeriaapp.features.home.domain.ItemOfFood

data class OrderState (
    val orderId: String = "",
    val userUid: String,
    val name: String,
    val phoneNumber: String,
    val adress: String,
    val price: Int,
    val dishes: List<ItemOfFood>,
    val status: OrderStatus = OrderStatus.PENDING
){
    companion object {
        fun fromMap(map: Map<String, Any>): OrderState {
            return OrderState(
                orderId = map["orderId"] as? String ?: "",
                userUid = map["userUid"] as? String ?: "",
                name = map["name"] as? String ?: "",
                phoneNumber = map["phoneNumber"] as? String ?: "",
                adress = map["adress"] as? String ?: "",
                price = (map["price"] as? Long)?.toInt() ?: 0,
                dishes = (map["dishes"] as? List<Map<String, Any>>)?.map {
                    ItemOfFood.fromMap(it)
                } ?: emptyList(),
                status = OrderStatus.valueOf(map["status"] as? String ?: "PENDING")
            )
        }
    }
}