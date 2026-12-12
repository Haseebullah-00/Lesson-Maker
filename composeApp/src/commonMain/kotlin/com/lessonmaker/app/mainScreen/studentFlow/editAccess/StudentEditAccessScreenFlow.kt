package com.lessonmaker.app.mainScreen.studentFlow.editAccess


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.Image
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.lessonmaker.app.base.BaseListWithRefresh
import com.lessonmaker.app.common.extensionFunctions.toDisplayDate
import com.lessonmaker.app.common.extensionFunctions.toDisplayDateWithTime
import com.lessonmaker.app.common.widgets.EmptyScreen
import com.lessonmaker.app.mainScreen.DashboardViewModel
import com.lessonmaker.app.mainScreen.studentFlow.EditRequestStatus
import com.lessonmaker.app.mainScreen.studentFlow.StudentEditCourse
import com.lessonmaker.app.mainScreen.studentFlow.StudentEditRequest
import com.lessonmaker.app.mainScreen.studentFlow.StudentEditStore
import com.lessonmaker.app.mainScreen.teacherFlow.profile.InitialsAvatar
import com.lessonmaker.app.models.student.editAccess.CourseAccessData
import com.lessonmaker.app.models.student.editAccess.EditRequestData
import com.lessonmaker.app.navigationControler.DashboardSubScreen
import com.lessonmaker.app.theme.BackgorundColor
import com.lessonmaker.app.theme.Regular
import com.lessonmaker.app.theme.TextSize12
import com.lessonmaker.app.theme.TextSize13
import com.lessonmaker.app.theme.TextSize14
import com.lessonmaker.app.theme.TextSize16
import com.lessonmaker.app.theme.White
import com.lessonmaker.app.theme.bgColor
import com.lessonmaker.app.theme.bold
import com.lessonmaker.app.theme.dataCellInfoBoxBg
import com.lessonmaker.app.theme.fieldBorder
import com.lessonmaker.app.theme.fieldCursor
import com.lessonmaker.app.theme.loginTabUnselectedTxtClr
import com.lessonmaker.app.theme.segmentTabBg
import com.lessonmaker.app.theme.semiBold
import com.lessonmaker.app.theme.statusApprovedBg
import com.lessonmaker.app.theme.statusApprovedText
import com.lessonmaker.app.theme.statusPendingBg
import com.lessonmaker.app.theme.statusPendingText
import com.lessonmaker.app.theme.statusRejectedBg
import com.lessonmaker.app.theme.statusRejectedText
import io.ktor.client.request.request
import lessonmaker.composeapp.generated.resources.Res
import lessonmaker.composeapp.generated.resources.ic_empty_courses
import lessonmaker.composeapp.generated.resources.ic_next
import lessonmaker.composeapp.generated.resources.lesson_ic
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun StudentEditAccessScreenFlow(
    dashboardViewModel: DashboardViewModel,
    dashboardRoutes: (String) -> Unit
) {
    val editAccessVM = koinViewModel<StudentEditAccessVM>()
    var tab by remember { mutableStateOf(0) }
    val studentId=dashboardViewModel.sharedPreferenceManager.getStudent()?.id?:0
    val editCoursesData by editAccessVM.courses.collectAsState()
    val editRequestsData by editAccessVM.requests.collectAsState()
    LaunchedEffect(Unit){
        editAccessVM.getAllCourses(studentId = studentId)
        editAccessVM.getAllRequests(studentId = studentId)

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgorundColor)

    )
    {
        EditAccessTabs(selected = tab,
            onSelect = {
            tab = it
               editAccessVM.getAllCourses(studentId = studentId)
                editAccessVM.getAllRequests(studentId = studentId)

            }
        )

        if(tab==0){
            Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
                BaseListWithRefresh(
                    viewModel = editAccessVM,
                    emptyView = {
                        if (editAccessVM.showEmptyScreen) {
                            EmptyScreen(
                                emptyImage = Res.drawable.ic_empty_courses,
                                message = "No Edit access courses  yet",
                                subHeading = " courses will appear here once your instructor access them.",
                                showHomeButton = false,
                                imgModifier = Modifier.size(128.dp)
                            ) {
                                dashboardRoutes.invoke(DashboardSubScreen.LaunchHomeScreenFlow.route)
                            }
                        }
                    },
                    refreshCall = {
                        editAccessVM.getAllCourses(studentId = studentId)
                    }
                ) {
                    LazyColumn(
                        modifier = Modifier,
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(editCoursesData) { courseAccessData ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                InitialsAvatar(name = courseAccessData?.teacherName?:"".replace("Dr. ", ""), size = 28.dp)
                                Spacer(Modifier.width(8.dp))
                                Text(text = courseAccessData?.teacherName?:"", color = bgColor, style = TextSize14().semiBold())
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            val courses = courseAccessData?.courses?:emptyList()
                            courses.forEach { course->
                                EditCourseCard(course) {
                                    dashboardRoutes.invoke(
                                        DashboardSubScreen.StudentEditCourseLessonsScreenFlow.createRoute(
                                            "${course?.courseId?:0}", course?.courseCode?:"", course?.courseName?:"",
                                            teacherId = "${courseAccessData?.teacherId?:0}",
                                            teacherName = courseAccessData?.teacherName?:""
                                        )
                                    )
                                }

                                Spacer(modifier=Modifier.height(10.dp))

                            }

                        }


                    }

                }
            }
        }
        else{
            Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
                BaseListWithRefresh(
                    viewModel = editAccessVM,
                    emptyView = {
                        if (editAccessVM.showRequestsEmptyScreen) {
                            EmptyScreen(
                                emptyImage = Res.drawable.ic_empty_courses,
                                message = "No Edit requests  yet",
                                subHeading = " Requests will appear here once you send any edit request.",
                                showHomeButton = false,
                                imgModifier = Modifier.size(128.dp)
                            ) {
                                dashboardRoutes.invoke(DashboardSubScreen.LaunchHomeScreenFlow.route)
                            }
                        }
                    },
                    refreshCall = {
                        editAccessVM.getAllRequests(studentId = studentId)
                    }
                ) {
                    LazyColumn(
                        modifier = Modifier,
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(editRequestsData){ request ->
                            RequestCard(request)

                        }

                    }
                }
            }
//            LazyColumn(
//                modifier = Modifier.weight(1f),
//                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
//                verticalArrangement = Arrangement.spacedBy(12.dp)
//            ) {
//                items(StudentEditStore.requests, key = { "r_${it.id}" }) { RequestCard(it) }
//
//            }
        }

    }

//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(BackgorundColor)
//    ) {
//
//
//        LazyColumn(
//            modifier = Modifier.weight(1f),
//            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
//            verticalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            if (tab == 0) {
//                val byTeacher = StudentEditStore.courses.groupBy { it.teacher }
//                byTeacher.forEach { (teacher, list) ->
//                    item(key = "t_$teacher") {
//                        Row(verticalAlignment = Alignment.CenterVertically) {
//                            InitialsAvatar(name = teacher.replace("Dr. ", ""), size = 28.dp)
//                            Spacer(Modifier.width(8.dp))
//                            Text(text = teacher, color = bgColor, style = TextSize14().semiBold())
//                        }
//                    }
//                    items(list, key = { "c_${it.id}" }) { course ->
//                        EditCourseCard(course) {
//                            dashboardRoutes.invoke(
//                                DashboardSubScreen.StudentEditCourseLessonsScreenFlow.createRoute(
//                                    course.id, course.code, course.title
//                                )
//                            )
//                        }
//                    }
//                }
//            } else {
//                items(StudentEditStore.requests, key = { "r_${it.id}" }) { RequestCard(it) }
//            }
//        }
//    }
}

@Composable
private fun EditAccessTabs(selected: Int, onSelect: (Int) -> Unit) {
    val outer = RoundedCornerShape(10.dp)
    val titles = listOf("Courses", "My Requests")
    Row(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .background(segmentTabBg, outer)
            .padding(4.dp)
    ) {
        titles.forEachIndexed { index, title ->
            val isSel = selected == index
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp)
                    .background(if (isSel) White else Transparent, RoundedCornerShape(8.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { onSelect(index) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = title,
                    color = if (isSel) bgColor else loginTabUnselectedTxtClr,
                    style = TextSize13().semiBold(),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun CodeChip(code: String) {
    Box(
        modifier = Modifier
            .background(dataCellInfoBoxBg, RoundedCornerShape(6.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) { Text(text = code, color = fieldCursor, style = TextSize12().bold()) }
}

@Composable
private fun EditCourseCard(course: CourseAccessData?, onClick: () -> Unit) {
    val shape = RoundedCornerShape(12.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(White, shape)
            .border(1.dp, fieldBorder, shape)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(16.dp)
    ) {
        CodeChip(course?.courseCode?:"")
        Spacer(Modifier.height(12.dp))
        Text(text = course?.courseName?:"", color = bgColor, style = TextSize16().bold())
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Edit access since ${course?.accessDate.toDisplayDate()}",
            color = loginTabUnselectedTxtClr,
            style = TextSize12().Regular()
        )
        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(Res.drawable.lesson_ic),
                    contentDescription = "",
                    modifier = Modifier.size(14.dp)
                )
                Spacer(Modifier.width(5.dp))
                Text(
                    text = "${course?.lessonCount?:0} Lecture Notes",
                    color = loginTabUnselectedTxtClr,
                    style = TextSize12().Regular()
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Edit Notes", color = fieldCursor, style = TextSize12().semiBold())
                Spacer(Modifier.width(4.dp))
                Image(
                    painter = painterResource(Res.drawable.ic_next),
                    contentDescription = "",
                    modifier = Modifier.size(9.dp),
                    colorFilter = ColorFilter.tint(fieldCursor)
                )
            }
        }
    }
}

@Composable
private fun RequestCard(req: EditRequestData?) {

    val shape = RoundedCornerShape(12.dp)

    val (chipBg, chipText, label) = when (req?.status?.trim() ?: "") {
        "Pending" -> Triple(statusPendingBg, statusPendingText, "Pending")
        "Approved" -> Triple(statusApprovedBg, statusApprovedText, "Approved")
        "Rejected" -> Triple(statusRejectedBg, statusRejectedText, "Rejected")
        else -> Triple(statusPendingBg, statusPendingText, req?.status ?: "")
    }

    val infoText = when (req?.status?.trim() ?: "") {
        "Approved" -> "Approved by ${req?.teacherName ?: ""} · ${req?.reviewedAt.toDisplayDateWithTime() ?: ""}"

        "Pending" -> "Sent to ${req?.teacherName ?: ""} · ${req?.requestAt.toDisplayDateWithTime() ?: ""}"

        "Rejected" -> "Rejected by ${req?.teacherName ?: ""} · ${req?.reviewedAt.toDisplayDateWithTime() ?: ""}"

        else -> ""
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(White, shape)
            .border(1.dp, fieldBorder, shape)
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CodeChip(req?.courseCode ?: "")

            Box(
                modifier = Modifier
                    .background(chipBg, RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = label,
                    color = chipText,
                    style = TextSize12().semiBold()
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        Text(
            text = req?.lessonTitle ?: "",
            color = bgColor,
            style = TextSize14().bold()
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = infoText,
            color = loginTabUnselectedTxtClr,
            style = TextSize12().Regular()
        )

        if (req?.status?.trim() == "Pending" || req?.status?.trim() == "Rejected") {

            Spacer(Modifier.height(6.dp))

            Text(
                text = if (req.status.trim() == "Rejected")
                    "Reason: ${req.comment ?: ""}"
                else
                    "Waiting for approval..",

                color = if (req.status.trim() == "Rejected")
                    statusRejectedText
                else
                    loginTabUnselectedTxtClr,

                style = TextSize12().Regular()
            )
        }
    }
}