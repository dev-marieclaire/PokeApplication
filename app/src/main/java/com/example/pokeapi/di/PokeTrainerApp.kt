package com.example.pokeapi.di

import android.app.Application
// Página 19
class PokeTrainerApp : Application()
{
    lateinit var container: AppContainer
    override fun onCreate()
    {
        super.onCreate()
        container = AppContainer(this)
    }
}