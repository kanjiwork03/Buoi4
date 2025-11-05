package com.example.buoi4_homework

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Folder(
    var name: String,
    var description: String
) : Parcelable


