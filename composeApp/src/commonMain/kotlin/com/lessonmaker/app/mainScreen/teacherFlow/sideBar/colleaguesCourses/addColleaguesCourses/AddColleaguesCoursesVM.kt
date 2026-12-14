package com.lessonmaker.app.mainScreen.teacherFlow.sideBar.colleaguesCourses.addColleaguesCourses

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
import com.lessonmaker.app.models.teacher.colleaguesCourse.GetAllColleaguesCoursesData

import com.lessonmaker.app.models.teacher.myCourses.TeacherCourseData
import com.lessonmaker.app.network.ApiService
import com.lessonmaker.app.network.getOnlySuccess
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.collections.emptyList


class AddColleaguesCoursesVM(
    private val sharedPreferenceManager: SharedPreferenceManager,
    private val apiService: ApiService,
    val commonLoading: CommonLoading
) : SharedBaseViewModel<AddColleaguesCoursesVM.ScreenInterface>() {

    var isLoading by mutableStateOf(false)
        private set

    var showEmptyScreen by mutableStateOf(false)



    private val _courses = MutableStateFlow<List<GetAllColleaguesCoursesData>>(emptyList())

    val courses: StateFlow<List<GetAllColleaguesCoursesData>> = _courses.asStateFlow()

    fun getAllColleagueCourses(teacherId:Int) {
        if (isLoading) return

        viewModelScope.launch {
            isLoading = true
            showEmptyScreen = false
            commonLoading.apiCall = UiState.Loading
            try {
                val response = apiService
                    .getAllColleaguesCoursesApi(teacherId = teacherId)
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
                isLoading = false
            }
        }
    }


    fun sendCourseRequest(
        teacherId: Int,
        courseId: Int,
        courseOwnerTeacherId: Int,
        callBack: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                commonLoading.apiCall = UiState.Loading

                val response = apiService.getSendColleaguesCourseRequestApi(
                    teacherId = teacherId,
                    courseId = courseId,
                    courseOwnerTeacherId=courseOwnerTeacherId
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