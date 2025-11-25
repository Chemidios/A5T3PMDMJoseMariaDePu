package com.example.camisasapp.di

import com.example.camisasapp.data.CamisasApi
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideCamisasApi(): CamisasApi {
        return Retrofit.Builder()
            .baseUrl(CamisasApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CamisasApi::class.java)
    }
}
