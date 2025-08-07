package com.jetbrains.instructionaldesignpro.di

import com.jetbrains.instructionaldesignpro.data.InMemoryMuseumStorage
import com.jetbrains.instructionaldesignpro.data.KtorMuseumApi
import com.jetbrains.instructionaldesignpro.data.MuseumApi
import com.jetbrains.instructionaldesignpro.data.MuseumRepository
import com.jetbrains.instructionaldesignpro.data.MuseumStorage
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val dataModule = module {
    single {
        val json = Json { ignoreUnknownKeys = true }
        HttpClient {
            install(ContentNegotiation) {
                // TODO Fix API so it serves application/json
                json(json, contentType = ContentType.Any)
            }
        }
    }

    single<MuseumApi> { KtorMuseumApi(get()) }
    single<MuseumStorage> { InMemoryMuseumStorage() }
    single {
        MuseumRepository(get(), get()).apply {
            initialize()
        }
    }
}

fun initKoin() {
    startKoin {
        modules(
            dataModule
        )
    }
}
