package com.lessonmaker.app.mainScreen.teacherFlow.requests.reviewEditRequestScreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.lessonmaker.app.base.ShareViewModelInterface
import com.lessonmaker.app.base.SharedBaseViewModel
import com.lessonmaker.app.common.dialogue.UiState
import com.lessonmaker.app.di.CommonLoading
import com.lessonmaker.app.di.SharedPreferenceManager
import com.lessonmaker.app.extensionFunctions.checkForSuccess
import com.lessonmaker.app.models.student.editAccess.EditCourseAccessData
import com.lessonmaker.app.models.teacher.editLessonRequests.EditLessonRequestsData
import com.lessonmaker.app.network.ApiService
import com.lessonmaker.app.network.getOnlySuccess
import io.ktor.websocket.CloseReason
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ReviewEditRequestVM(
    private val sharedPreferenceManager: SharedPreferenceManager,
    private val apiService: ApiService,
    val commonLoading: CommonLoading
) : SharedBaseViewModel<ReviewEditRequestVM.ScreenInterface>() {


    fun rejectEditRequest(id: Int,  reason: String, callBack: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                commonLoading.apiCall = UiState.Loading

                val response = apiService.getRejectEditRequestApi(
                    editRequestId = id,
                    reason = reason
                ).getOnlySuccess()

                commonLoading.apiCall = UiState.Success(response!!)

                if (response.status.checkForSuccess()) {
                    commonLoading.alertMessage = response.message ?: ""
                    callBack()
                } else {
                    commonLoading.alertMessage = response.message ?: ""
                }
            } catch (e: Exception) {
                println("Add Address Catch Error ${e.message}")
                e.printStackTrace()
                commonLoading.alertMessage = e.message ?: "Network error occurred"
            }
        }
    }


    fun acceptEditRequest(editRequestId: Int, teacherId: Int, studentId: Int, callBack: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                commonLoading.apiCall = UiState.Loading

                val response = apiService.getAcceptEditRequestApi(
                    editRequestId = editRequestId,
                    studentId = studentId,
                    teacherId = teacherId
                ).getOnlySuccess()

                commonLoading.apiCall = UiState.Success(response!!)

                if (response.status.checkForSuccess()) {
                    commonLoading.alertMessage = response.message ?: ""
                    callBack()
                } else {
                    commonLoading.alertMessage = response.message ?: ""
                }
            } catch (e: Exception) {
                println("Add Address Catch Error ${e.message}")
                e.printStackTrace()
                commonLoading.alertMessage = e.message ?: "Network error occurred"
            }
        }
    }

    interface ScreenInterface : ShareViewModelInterface
}