package com.mendoxy.h52pruebatecnica.ui.presentation.formScreen

import android.net.Uri
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import com.mendoxy.h52pruebatecnica.data.local.entity.FormEntity
import com.mendoxy.h52pruebatecnica.domain.model.FormModel
import com.mendoxy.h52pruebatecnica.domain.repository.FormRepository
import com.mendoxy.h52pruebatecnica.domain.useCase.FormUseCase
import com.mendoxy.h52pruebatecnica.utils.BerryType
import com.mendoxy.h52pruebatecnica.utils.SyncWorker
import com.mendoxy.picksyproyect.navigation.NavigationWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FormViewModel @Inject constructor(
    private val useCase: FormUseCase
): ViewModel() {

    private val _formState = MutableStateFlow(FormState())
    val formState = _formState

    init{

    }

    fun onEvent(event: FormEvent){
        when(event){
            FormEvent.Save -> {
                viewModelScope.launch {
                    useCase.saveForm(
                        FormModel(
                            id = _formState.value.id.toLong(),
                            type = _formState.value.type,
                            quality = _formState.value.quality,
                            photo = _formState.value.image!!,
                            comment = _formState.value.comments,
                            isSynced = false
                        )
                    )
                }
            }
            is FormEvent.EditComment -> {
                _formState.value = _formState.value.copy(
                    comments = event.comment
                )
            }
            is FormEvent.EditId -> {
                _formState.value = _formState.value.copy(
                    id = event.id
                )
            }
            is FormEvent.EditQuality -> {
                _formState.value = _formState.value.copy(
                    quality = event.quality
                )
            }
            is FormEvent.EditType -> {
                _formState.update { state ->
                    state.copy(type = event.type)
                }
            }
            is FormEvent.EditUri -> {
                _formState.value = _formState.value.copy(
                    image = event.uri
                )
            }
        }
    }


}

sealed class FormEvent{
    data class EditId(val id: String): FormEvent()
    data class EditType(val type: BerryType): FormEvent()
    data class EditQuality(val quality: Int): FormEvent()
    data class EditUri(val uri: Uri): FormEvent()
    data class EditComment(val comment: String): FormEvent()
    data object Save: FormEvent()
}

data class FormState(
    val id: String = "",
    val type: BerryType = BerryType.ARANDANO,
    val quality: Int = 1,
    val image: Uri? = null,
    val comments: String = ""
)

