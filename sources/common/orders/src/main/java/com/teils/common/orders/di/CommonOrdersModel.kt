package com.teils.common.orders.di

import com.teils.common.orders.data.repository.OrdersRepositoryImpl
import com.teils.common.orders.data.source.local.files.orders.OrderFilesSource
import com.teils.common.orders.domain.approvalchance.OrderApprovalChanceUseCase
import com.teils.common.orders.domain.approvalchance.OrderApprovalChanceUseCaseImpl
import com.teils.common.orders.domain.repository.OrdersRepository
import com.teils.core.database.data.source.local.room.tables.orders.OrdersDao
import com.teils.core.file.manager.data.source.local.files.FileManager
import com.teils.core.loans.domain.calculator.LoanCalculatorUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CommonOrdersModel {

    @Provides
    @Singleton
    fun provideOrderFilesSource(fileManager: FileManager) =
        OrderFilesSource(fileManager)

    @Provides
    @Singleton
    fun provideOrdersRepository(
        ordersDao: OrdersDao,
        orderFilesSource: OrderFilesSource,
    ): OrdersRepository = OrdersRepositoryImpl(ordersDao, orderFilesSource)

    @Provides
    @Singleton
    fun provideOrderApprovalChanceUseCase(
        loanCalculatorUseCase: LoanCalculatorUseCase
    ): OrderApprovalChanceUseCase = OrderApprovalChanceUseCaseImpl(loanCalculatorUseCase)
}