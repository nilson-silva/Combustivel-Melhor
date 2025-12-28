package br.edu.utfpr.combustivel_melhor

import  android.os.Parcelable
import  kotlinx.parcelize.Parcelize

@Parcelize
data class Fuel1(val name: String, val consume: Double) : Parcelable
