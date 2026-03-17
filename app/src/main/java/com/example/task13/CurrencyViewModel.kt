package com.example.task13

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

// Класс для хранения данных о курсе и его динамике
data class RateState(
    val currentRate: Double = 90.5,
    val previousRate: Double = 90.5
)

class CurrencyViewModel : ViewModel() {

    // MutableStateFlow для внутреннего управления состоянием курса
    private val _rateState = MutableStateFlow(RateState())
    // Экспонируем как StateFlow для UI, чтобы сохранить значение при повороте
    val rateState: StateFlow<RateState> = _rateState.asStateFlow()

    private var autoUpdateJob: Job? = null

    init {
        startAutoUpdate()
    }

    // Запуск корутины для обновления каждые 5 секунд
    private fun startAutoUpdate() {
        autoUpdateJob?.cancel()
        autoUpdateJob = viewModelScope.launch {
            while (true) {
                delay(5000) // Имитация обновления каждые 5 секунд
                generateNewRate()
            }
        }
    }

    // Принудительная генерация нового курса
    fun refreshRate() {
        // Перезапускаем таймер при ручном обновлении, чтобы отсчет 5 сек пошел заново
        startAutoUpdate()
        generateNewRate()
    }

    private fun generateNewRate() {
        val oldRate = _rateState.value.currentRate
        // Генерируем случайный курс в диапазоне 90.5 ± 2.0
        val newRate = 88.5 + Random.nextDouble() * 4.0
        _rateState.value = RateState(
            currentRate = newRate,
            previousRate = oldRate
        )
    }
}