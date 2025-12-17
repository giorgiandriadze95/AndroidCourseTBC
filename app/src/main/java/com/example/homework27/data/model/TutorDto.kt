package com.example.homework27.data.model

import TutorEntity
import com.google.firebase.firestore.PropertyName

data class TutorDto(
    @get:PropertyName("სახელი")
    @set:PropertyName("სახელი")
    var name: String? = null,

    @get:PropertyName("საგანი")
    @set:PropertyName("საგანი")
    var subject: String? = null,

    @get:PropertyName("მისამართი")
    @set:PropertyName("მისამართი")
    var location: String? = null,

    @get:PropertyName("ღირებულება")
    @set:PropertyName("ღირებულება")
    var priceMonth: Double? = null,

    @get:PropertyName("ფოტო_URL")
    @set:PropertyName("ფოტო_URL")
    var imageUrl: String? = null
)