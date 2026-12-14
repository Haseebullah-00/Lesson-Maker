package com.lessonmaker.app.di


import com.lessonmaker.app.authFLow.AllBooksVM
import com.lessonmaker.app.authFLow.dataCell.dataCellUploadScreen.DataCellUploadVm
import com.russhwolf.settings.Settings
import com.lessonmaker.app.mainScreen.DashboardViewModel
import com.lessonmaker.app.mainScreen.studentFlow.editAccess.StudentEditAccessVM
import com.lessonmaker.app.mainScreen.studentFlow.editAccess.lessons.StudentEditCourseLessonVM
import com.lessonmaker.app.mainScreen.studentFlow.editAccess.lessons.editLesson.StudentEditLessonVM
import com.lessonmaker.app.mainScreen.studentFlow.myCourses.StudentMyCoursesVM
import com.lessonmaker.app.mainScreen.studentFlow.myCourses.lessons.StudentLessonVM
import com.lessonmaker.app.mainScreen.studentFlow.myCourses.lessons.lessonContent.StudentLessonContentVM
import com.lessonmaker.app.mainScreen.teacherFlow.myCourses.TeacherMyCoursesVM
import com.lessonmaker.app.mainScreen.teacherFlow.myCourses.lessons.TeacherLessonsVM
import com.lessonmaker.app.mainScreen.teacherFlow.myCourses.lessons.addLesson.TeacherAddLessonVM
import com.lessonmaker.app.mainScreen.teacherFlow.requests.TeacherRequestsVM
import com.lessonmaker.app.mainScreen.teacherFlow.requests.reviewEditRequestScreen.ReviewEditRequestVM
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.allowAccess.AllowAccessVM
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.allowedAccess.AllowedAccessVM
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.archived.TeacherArchivedCoursesVM
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.colleaguesCourses.addColleaguesCourses.AddColleaguesCoursesVM
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.colleaguesCourses.ColleaguesCoursesVM
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.notesApprovals.NotesApprovalsVM
import com.lessonmaker.app.network.ApiService
import com.lessonmaker.app.network.provideHttpClient
import com.picket.app.authFlow.screen.login.DataCellLoginVm
import com.picket.app.authFlow.screen.login.LoginVm
import org.koin.core.KoinApplication
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.KoinConfiguration
import org.koin.dsl.includes
import org.koin.dsl.koinConfiguration
import org.koin.dsl.module
import org.koin.mp.KoinPlatform.getKoin

expect fun nativeConfig(): KoinConfiguration

val koinConfig = koinConfiguration {
    includes(nativeConfig())
    modules(appModule)
    modules(commonNetworkModule)
    modules(authModule)
    modules(authSellerModule)
}

val appModule = module {
//    viewModelOf(::LogInViewModel)
    viewModelOf(::DashboardViewModel)
//    viewModelOf(::FAQListViewModel)
//    viewModelOf(::CMSViewModel)
//    viewModelOf(::OTPVerifyViewModelSingUp)
  //  viewModelOf(::RegisterViewModel)
    viewModelOf(::LoginVm)
    viewModelOf(::DataCellLoginVm)
    viewModelOf(::AllBooksVM)
    viewModelOf(::DataCellUploadVm)
    viewModelOf(::TeacherMyCoursesVM)
    viewModelOf(::TeacherLessonsVM)
    viewModelOf(::TeacherAddLessonVM)
    viewModelOf(::TeacherArchivedCoursesVM)
    viewModelOf(::AllowAccessVM)
    viewModelOf(:: AllowedAccessVM)
    viewModelOf(::StudentEditAccessVM)
    viewModelOf(::StudentEditCourseLessonVM)
    viewModelOf(::AddColleaguesCoursesVM)
    viewModelOf(::ColleaguesCoursesVM)
    viewModelOf(::TeacherRequestsVM)
    viewModelOf(::NotesApprovalsVM)
    viewModelOf(::ReviewEditRequestVM)



    viewModelOf(::StudentMyCoursesVM)
    viewModelOf(::StudentLessonVM)
    viewModelOf(::StudentLessonContentVM)
    viewModelOf(::StudentEditLessonVM)

}
val authModule = module {
}
val authSellerModule = module {

}

val commonNetworkModule = module {
    singleOf(::provideHttpClient)
    singleOf(::ApiService)
    singleOf(::CommonLoading)
    singleOf(::Settings)
    singleOf(::SharedPreferenceManager)
}

fun KoinApplication.Companion.isInitialized(): Boolean {
    return try {
        getKoin()
        true
    } catch (e: Exception) {
        false
    }
}