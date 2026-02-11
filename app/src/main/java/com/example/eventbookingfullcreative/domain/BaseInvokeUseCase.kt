package com.example.eventbookingfullcreative.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout
import kotlin.time.Duration.Companion.minutes

abstract class BaseInvokeUseCase<in P, R> {
    operator fun invoke(params: P): Flow<R> {
        return flow {
            withTimeout(defaultTimeoutMs) {
                emit(doWork(params))
            }
        }
    }

    protected abstract suspend fun doWork(params: P): R

    companion object {
        private val defaultTimeoutMs: Long = 5.minutes.inWholeMilliseconds

    }
}