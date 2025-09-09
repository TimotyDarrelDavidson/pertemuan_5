package com.example.pertemuan5

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Pegawai(
    val NIP : Int,
    val Nama : String?,
    val Dept : String?
) : Parcelable
