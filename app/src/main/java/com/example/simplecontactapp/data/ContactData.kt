package com.example.simplecontactapp.data

import com.example.simplecontactapp.model.Contact

object ContactData {
    val myProfile = Contact(
        id = 0,
        name = "Muhammad Abrar Rayva",
        phone = "0812-0000-1111",
        email = "abrar.rayva@yahoo.com",
    )

    val contacts = mutableListOf(
        Contact(
            id = 1,
            name = "Riski Fahrezi",
            phone = "0812-3456-7890",
            email = "riskifahrezi67@gmail.com",
        ),
        Contact(
            id = 2,
            name = "Naufal Hakim",
            phone = "0821-9876-5432",
            email = "nfl_hkm1989@yahoo.com",
        ),
        Contact(
            id = 3,
            name = "Fachri Akbar",
            phone = "0813-5555-6666",
            email = "fachriakbar@gmail.com",
        ),
        Contact(
            id = 4,
            name = "Reza Julian",
            phone = "0856-1234-5678",
            email = "rezajulian@gmail.com",
        ),
        Contact(
            id = 5,
            name = "Reggy Brando",
            phone = "0877-9999-8888",
            email = "reggybrando23@gmail.com",
        ),
        Contact(
            id = 6,
            name = "Teto Kasane",
            phone = "0898-7777-6666",
            email = "tetokasane01@outlook.com",
        ),
        Contact(
            id = 7,
            name = "Alia Khatira",
            phone = "0812-4444-3333",
            email = "aliakhatira@email.com",
        ),
        Contact(
            id = 8,
            name = "Annisa Rahmah",
            phone = "0821-2222-1111",
            email = "annisa.rahmah@gmail.com",
        ),
        Contact(
            id = 9,
            name = "Indah Permata",
            phone = "0813-9999-0000",
            email = "indahprm@gmail.com",
        ),
        Contact(
            id = 10,
            name = "Wahyu Putih",
            phone = "0856-8888-7777",
            email = "wahyu.putiha@email.com",
        )
    )

    fun getContactById(id: Int): Contact? {
        return contacts.find { it.id == id }
    }
}
