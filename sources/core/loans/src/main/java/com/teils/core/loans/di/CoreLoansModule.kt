package com.teils.core.loans.di

import com.teils.core.loans.domain.calculator.LoanCalculatorUseCase
import com.teils.core.loans.domain.calculator.LoanCalculatorUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CoreLoansModule {

    @Provides
    @Singleton
    fun provideLoanCalculatorUseCase(): LoanCalculatorUseCase = LoanCalculatorUseCaseImpl()
}