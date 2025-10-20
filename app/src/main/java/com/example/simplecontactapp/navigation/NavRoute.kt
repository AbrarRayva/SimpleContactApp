package com.example.simplecontactapp.navigation

sealed class NavRoute(val route: String) {
    object List: NavRoute("list")
    object Detail: NavRoute("detail"){
        const val CONTACT_ID = "contact_id"
        fun createRoute(contactId: Int) = "detail/$contactId"
    }
    object Add: NavRoute("add")
    object Profile: NavRoute("profile")
}