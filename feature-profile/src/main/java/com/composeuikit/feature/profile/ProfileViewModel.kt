package com.composeuikit.feature.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.composeuikit.core.data.SampleDataGenerator
import com.composeuikit.core.data.repository.AuthRepository
import com.composeuikit.core.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    authRepository: AuthRepository,
) : ViewModel() {

    private val _user = MutableStateFlow(SampleDataGenerator.currentUser)
    val user: StateFlow<User> = _user.asStateFlow()

    init {
        viewModelScope.launch {
            authRepository.currentUser.collect { remote ->
                remote?.let { _user.value = it }
            }
        }
    }

    fun updateProfile(name: String, bio: String) {
        _user.value = _user.value.copy(name = name, bio = bio)
    }
}
