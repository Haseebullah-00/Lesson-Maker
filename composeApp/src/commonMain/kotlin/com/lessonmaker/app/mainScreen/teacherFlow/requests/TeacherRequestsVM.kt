package com.lessonmaker.app.mainScreen.teacherFlow.requests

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
import com.lessonmaker.app.models.teacher.colleaguesCourse.ColleaguesCourseRequestsData
import com.lessonmaker.app.models.teacher.editLessonRequests.EditLessonRequestsData
import com.lessonmaker.app.models.teacher.myCourses.TeacherCourseData
import com.lessonmaker.app.network.ApiService
import com.lessonmaker.app.network.getOnlySuccess
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class TeacherRequestsVM(
    private val sharedPreferenceManager: SharedPreferenceManager,
    private val apiService: ApiService,
    val commonLoading: CommonLoading
) : SharedBaseViewModel<TeacherRequestsVM.ScreenInterface>() {

    var isCoursesLoading by mutableStateOf(false)
        private set

    var isEditRequestsLoading by mutableStateOf(false)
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

    var showEditRequestsEmptyScreen by mutableStateOf(false)

    private val _editRequests = MutableStateFlow<List<EditLessonRequestsData>>(emptyList())

    val editRequests: StateFlow<List<EditLessonRequestsData>> = _editRequests.asStateFlow()

    fun getAllEditRequests(teacherId:Int) {
        if (isEditRequestsLoading) return

        viewModelScope.launch {
            isEditRequestsLoading = true
          showEditRequestsEmptyScreen = false
            commonLoading.apiCall = UiState.Loading
            try {
                val response = apiService
                    .getMyLessonsEditRequestsApi(teacherId = teacherId)
                    .getOnlySuccess()

                commonLoading.apiCall = UiState.Success(response!!)

                if (response.status.checkForSuccess()) {
                    val courses = response.data?:emptyList()
                    _editRequests.value = courses
                    showEditRequestsEmptyScreen = courses.isEmpty()
                } else {
                    _editRequests.value = emptyList()
                    showEditRequestsEmptyScreen = true
                }
            } catch (e: Exception) {
                _editRequests.value = emptyList()
                showEditRequestsEmptyScreen= true
            } finally {
                isEditRequestsLoading = false
            }
        }
    }

    fun moveRequestToApproval(id: Int, callBack: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                commonLoading.apiCall = UiState.Loading

                val response = apiService.getEditRequestToApprovalApi(
                    editRequestId = id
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


    var isCourseRequestsLoading by mutableStateOf(false)
        private set
    var showCourseRequestsEmptyScreen by mutableStateOf(false)

    private val _courseRequests = MutableStateFlow<List<ColleaguesCourseRequestsData>>(emptyList())

    val courseRequests: StateFlow<List<ColleaguesCourseRequestsData>> = _courseRequests.asStateFlow()


    fun getAllCourseRequests(teacherId: Int) {

        if (isCourseRequestsLoading) return

        viewModelScope.launch {

            isCourseRequestsLoading = true
            showCourseRequestsEmptyScreen = false

            commonLoading.apiCall = UiState.Loading

            try {

                val response = apiService
                    .getColleaguesCourseRequestApi(teacherId = teacherId)
                    .getOnlySuccess()

                commonLoading.apiCall = UiState.Success(response!!)

                if (response.status.checkForSuccess()) {

                    val courses = response.data ?: emptyList()

                    _courseRequests.value = courses

                    showCourseRequestsEmptyScreen = courses.isEmpty()

                } else {

                    _courseRequests.value = emptyList()
                    showCourseRequestsEmptyScreen = true
                }

            } catch (e: Exception) {

                _courseRequests.value = emptyList()
                showCourseRequestsEmptyScreen = true

                println("Course Requests Error: ${e.message}")
                e.printStackTrace()

            } finally {

                isCourseRequestsLoading = false
            }
        }
    }


    fun acceptRequest(
        teacherId: Int,
        requestId: Int,
        callBack: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                commonLoading.apiCall = UiState.Loading

                val response = apiService.getAcceptColleaguesCourseRequestApi(
                    teacherId = teacherId,
                    requestId = requestId
                ).getOnlySuccess()
                commonLoading.apiCall = UiState.Success(response!!)

                if (response.status.checkForSuccess()) {
                    commonLoading.alertMessage=response.message?:""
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


    fun rejectRequest(
        teacherId: Int,
        requestId: Int,
        callBack: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                commonLoading.apiCall = UiState.Loading

                val response = apiService.getRejectColleaguesCourseRequestApi(
                    teacherId = teacherId,
                    requestId = requestId
                ).getOnlySuccess()
                commonLoading.apiCall = UiState.Success(response!!)

                if (response.status.checkForSuccess()) {
                    commonLoading.alertMessage=response.message?:""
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