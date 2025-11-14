package com.crypto.exchange.androidnativetakehomeassignment

import android.app.Application
import com.crypto.exchange.androidnativetakehomeassignment.core.di.CoreModule
import com.crypto.exchange.androidnativetakehomeassignment.data.di.DataModule
import com.crypto.exchange.androidnativetakehomeassignment.di.AppModule
import com.crypto.exchange.androidnativetakehomeassignment.domain.di.DomainModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.koin.ksp.generated.module

class HobbiesApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        
        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@HobbiesApplication)
            modules(
                AppModule().module,
                CoreModule().module,
                DataModule().module,
                DomainModule().module
            )
        }
    }
}

