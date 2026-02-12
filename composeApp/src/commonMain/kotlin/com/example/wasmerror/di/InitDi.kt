package com.example.wasmerror.di

import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.includes

/**
 * Initializes the dependency injection framework.
 *
 * @param config Optional Koin application declaration for additional configuration.
 * @return The initialized Koin application.
 */
fun initDi(config: KoinAppDeclaration? = null): KoinApplication = startKoin {
    includes(config)
    modules(
        commonModule,
        platformModule,
    )
}

expect val platformModule: Module
