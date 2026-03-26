package com.teils.feature.order.form.presentation.screens.orderform.logic

import com.teils.common.loans.utils.loan.LoanType
import com.teils.core.mvi.presentation.MviViewModel
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenCommand as Command
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenEffect as Effect
import com.teils.feature.order.form.presentation.screens.orderform.logic.OrderFormScreenEvent as Event
import com.teils.feature.order.form.presentation.screens.orderform.logic.state.OrderFormScreenState as State

@HiltViewModel(assistedFactory = OrderFormScreenViewModel.Factory::class)
internal class OrderFormScreenViewModel @AssistedInject constructor(
    @Assisted private val loanType: LoanType,
    override val reducer: OrderFormScreenReducer,
    override val actor: OrderFormScreenActor,
) : MviViewModel<State, Command, Event, Effect>(initialState = State()) {

    @AssistedFactory
    interface Factory {
        fun create(loanType: LoanType): OrderFormScreenViewModel
    }

    init {
        handle(Command.SetLoanType(loanType))
    }
}