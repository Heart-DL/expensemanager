package com.naveenapps.expensemanager.feature.reminder

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.naveenapps.expensemanager.core.domain.usecase.settings.reminder.GetReminderStatusUseCase
import com.naveenapps.expensemanager.core.domain.usecase.settings.reminder.GetReminderTimeUseCase
import com.naveenapps.expensemanager.core.domain.usecase.settings.reminder.SaveReminderTimeUseCase
import com.naveenapps.expensemanager.core.domain.usecase.settings.reminder.UpdateReminderStatusUseCase
import com.naveenapps.expensemanager.core.navigation.AppComposeNavigator
import com.naveenapps.expensemanager.core.notification.NotificationScheduler
import com.naveenapps.expensemanager.core.repository.VersionCheckerRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class ReminderViewModel(
    getReminderTimeUseCase: GetReminderTimeUseCase,
    getReminderStatusUseCase: GetReminderStatusUseCase,
    versionCheckerRepository: VersionCheckerRepository,
    private val updateReminderStatusUseCase: UpdateReminderStatusUseCase,
    private val notificationScheduler: NotificationScheduler,
    private val appComposeNavigator: AppComposeNavigator,
    private val saveReminderTimeUseCase: SaveReminderTimeUseCase
) : ViewModel() {

    private val _event = Channel<ReminderEvent>()
    val event = _event.receiveAsFlow()

    private val _state = MutableStateFlow(ReminderState())
    val state = _state.asStateFlow()

    private fun closePage() {
        appComposeNavigator.popBackStack()
    }

    fun processAction(action: ReminderAction) {
        viewModelScope.launch {
            when (action) {
                ReminderAction.ClosePage -> closePage()
                else -> {
                    // All other actions are ignored to disable reminder functionality
                }
            }
        }
    }
}
