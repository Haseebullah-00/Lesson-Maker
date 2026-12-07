package com.lessonmaker.app.mainScreen.studentFlow.editAccess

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
import com.lessonmaker.app.models.student.StudentCoursesData
import com.lessonmaker.app.models.student.editAccess.EditCourseAccessData
import com.lessonmaker.app.models.student.editAccess.EditRequestData
import com.lessonmaker.app.models.teacher.myCourses.TeacherCourseData
import com.lessonmaker.app.network.ApiService
import com.lessonmaker.app.network.getOnlySuccess
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class StudentEditAccessVM(
    private val sharedPreferenceManager: SharedPreferenceManager,
    private val apiService: ApiService,
    val commonLoading: CommonLoading
) : SharedBaseViewModel<StudentEditAccessVM.ScreenInterface>() {

    var isCoursesLoading by mutableStateOf(false)
        private set

    var isRequestsLoading by mutableStateOf(false)
        private set

    var showEmptyScreen by mutableStateOf(false)

    private val _courses = MutableStateFlow<List<EditCourseAccessData>>(emptyList())

    val courses: StateFlow<List<EditCourseAccessData>> = _courses.asStateFlow()

    fun getAllCourses(studentId:Int) {
        if (isCoursesLoading) return

        viewModelScope.launch {
            isCoursesLoading= true
            showEmptyScreen = false
            commonLoading.apiCall = UiState.Loading
            try {
                val response = apiService
                    .getStudentEditAccessCoursesApi(studentId = studentId)
                    .getOnlySuccess()

                commonLoading.apiCall = UiState.Success(response!!)

                if (response.status.checkForSuccess()) {
                    val courses = response.data?:emptyList()

                    _courses.value = courses
                    showEmptyScreen = courses.isEmpty()
                } else {
                    _courses.value = emptyList()
                    showEmptyScreen = true
                }
            } catch (e: Exception) {
                _courses.value = emptyList()
                showEmptyScreen = true
            } finally {
               isCoursesLoading = false
            }
        }
    }

    var showRequestsEmptyScreen by mutableStateOf(false)

    private val _requests = MutableStateFlow<List<EditRequestData>>(emptyList())

    val requests: StateFlow<List<EditRequestData>> = _requests.asStateFlow()

    fun getAllRequests(studentId:Int) {
        if (isRequestsLoading) return

        viewModelScope.launch {
            isRequestsLoading = true
            showEmptyScreen = false
            commonLoading.apiCall = UiState.Loading
            try {
                val response = apiService
                    .getMyEditRequestsApi(studentId = studentId)
                    .getOnlySuccess()

                commonLoading.apiCall = UiState.Success(response!!)

                if (response.status.checkForSuccess()) {
                    val courses = response.data?:emptyList()

                    _requests.value = courses
                    showRequestsEmptyScreen = courses.isEmpty()
                } else {
                    _requests.value = emptyList()
                    showRequestsEmptyScreen = true
                }
            } catch (e: Exception) {
                _requests.value = emptyList()
                showRequestsEmptyScreen= true
            } finally {
                isRequestsLoading = false
            }
        }
    }

    interface ScreenInterface : ShareViewModelInterface
}