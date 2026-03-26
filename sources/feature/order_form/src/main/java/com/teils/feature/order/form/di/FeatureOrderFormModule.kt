package com.teils.feature.order.form.di

import com.teils.common.loans.domain.repository.LoansRepository
import com.teils.common.orders.domain.repository.OrdersRepository
import com.teils.core.vibration.presentation.ProdVibrator
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenActor
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenReducer
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object FeatureOrderFormModule {
    @Provides
    @Singleton
    fun provideOrderFormScreenActor(
        loansRepository: LoansRepository,
        ordersRepository: OrdersRepository,
        prodVibrator: ProdVibrator,
    ) = OrderFormScreenActor(loansRepository, ordersRepository, prodVibrator)

    @Provides
    @Singleton
    fun provideOrderFormScreenReducer() = OrderFormScreenReducer()
}