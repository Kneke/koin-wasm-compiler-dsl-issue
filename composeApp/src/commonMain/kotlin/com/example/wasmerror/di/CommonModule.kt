package com.example.wasmerror.di

import com.example.wasmerror.GreetingRepository
import com.example.wasmerror.GreetingViewModelDirectly
import com.example.wasmerror.GreetingViewModelWithRepo
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single
import org.koin.plugin.module.dsl.viewModel

val commonModule = module {
    single<GreetingRepository>()

    // FIXME: Using Compiler Plugin DSL throws an error in the browser for WASM, but not for other Platform (even JS). The error is:
    //  "Uncaught runtime errors:
    //  ERROR
    //  WebAssembly.instantiateStreaming(): Compiling function #70212:"com.example.wasmerror.di.commonModule$lambda$la..." failed: call[1] expected type (ref null 24261), found block of type (ref null 13) @+10611818
    //  CompileError: WebAssembly.instantiateStreaming(): Compiling function #70212:"com.example.wasmerror.di.commonModule$lambda$la..." failed: call[1] expected type (ref null 24261), found block of type (ref null 13) @+10611818

    viewModel<GreetingViewModelWithRepo>()

    // Using Classic DSL works fine and doesn't throw an error
    viewModel { GreetingViewModelWithRepo(get()) }

    // This works fine, but it doesn't use the repository.
    viewModel<GreetingViewModelDirectly>()
}
