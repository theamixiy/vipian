package com.example.vipian.ui.mainscreen

import androidx.lifecycle.ViewModel
import com.example.vipian.ui.navigation.AppTab
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

/**
 * ViewModel оболочки приложения.
 *
 * Хранит только выбранную вкладку. Состояние темы живёт в отдельном
 * MainViewModel, чтобы не смешивать навигацию и настройки.
 */
@HiltViewModel
class MainScreenViewModel @Inject constructor() : ViewModel() {

    private val _selectedTab = MutableStateFlow(AppTab.HOME)
    val selectedTab: StateFlow<AppTab> = _selectedTab.asStateFlow()

    fun onTabSelected(tab: AppTab) {
        _selectedTab.value = tab
    }
}
