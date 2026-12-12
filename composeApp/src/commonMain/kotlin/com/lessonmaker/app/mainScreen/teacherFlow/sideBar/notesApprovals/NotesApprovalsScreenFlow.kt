package com.lessonmaker.app.mainScreen.teacherFlow.sideBar.notesApprovals

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lessonmaker.app.base.BaseListWithRefresh
import com.lessonmaker.app.common.ActionButtonStyle
import com.lessonmaker.app.common.TeacherActionButton
import com.lessonmaker.app.common.widgets.EmptyScreen
import com.lessonmaker.app.mainScreen.DashboardViewModel
import com.lessonmaker.app.mainScreen.teacherFlow.profile.InitialsAvatar

import com.lessonmaker.app.mainScreen.teacherFlow.requests.EditSuggestionRequest
import com.lessonmaker.app.models.teacher.editLessonRequests.EditLessonRequestsData
import com.lessonmaker.app.navigationControler.DashboardSubScreen
import com.lessonmaker.app.shared.textkit.editor.core.transactions.models.TextEditorTransactionType
import com.lessonmaker.app.theme.Regular
import com.lessonmaker.app.theme.TextSize10
import com.lessonmaker.app.theme.TextSize11
import com.lessonmaker.app.theme.TextSize13
import com.lessonmaker.app.theme.TextSize14
import com.lessonmaker.app.theme.White
import com.lessonmaker.app.theme.bgColor
import com.lessonmaker.app.theme.bold
import com.lessonmaker.app.theme.dataCellInfoBoxBg
import com.lessonmaker.app.theme.fieldBorder
import com.lessonmaker.app.theme.fieldCursor
import com.lessonmaker.app.theme.loginTabUnselectedTxtClr
import lessonmaker.composeapp.generated.resources.Res
import lessonmaker.composeapp.generated.resources.ic_empty_courses
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NotesApprovalsScreenFlow(
    dashboardViewModel: DashboardViewModel,
    dashboardRoutes: (String) -> Unit
) {
    val notesApprovalsVM = koinViewModel<NotesApprovalsVM>()
    val teacherId = dashboardViewModel.sharedPreferenceManager.getTeacher()?.id?:0

    LaunchedEffect(Unit){
        notesApprovalsVM.getAllNotesForApprovals(teacherId = teacherId)

    }
    val notes by notesApprovalsVM.notes.collectAsState()



    Column(Modifier.fillMaxSize().background(White)) {
        Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
            BaseListWithRefresh(
                viewModel = notesApprovalsVM,
                emptyView = {
                    if (notesApprovalsVM.showEmptyScreen) {
                        EmptyScreen(
                            emptyImage = Res.drawable.ic_empty_courses,
                            message = "No notes for approvals yet",
                            subHeading = "Notes will appear here once you move the edit request to approval",
                            showHomeButton = false,
                            imgModifier = Modifier.size(128.dp)
                        ) {
                            dashboardRoutes.invoke(DashboardSubScreen.LaunchHomeScreenFlow.route)
                        }
                    }
                },
                refreshCall = {
                    notesApprovalsVM.getAllNotesForApprovals(teacherId = teacherId)
                }
            ) {
                LazyColumn(
                    modifier = Modifier,
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(notes) { request ->
                        EditRequestCard(
                            request = request,
                            onReview = {
                                dashboardRoutes.invoke(
                                    DashboardSubScreen.ReviewEditRequestScreenFlow.createRoute(
                                        "${request?.requestId?:0}", lessonId = "${request?.lessonId?:0}",
                                        courseCode = request?.courseCode?:"", lessonTitle = request?.lessonTitle?:"",
                                        studentId = "${request?.studentId?:0}")
                                )
                            }
                        )
                    }


                }

            }
        }

    }
}

@Composable
private fun EditRequestCard(
    request: EditLessonRequestsData?,
    onReview: () -> Unit
) {
    RequestCardContainer {
        Row(verticalAlignment = Alignment.CenterVertically) {
            InitialsAvatar(name = request?.studentName?:"", size = 28.dp)
            Spacer(Modifier.width(8.dp))
            Column {
                Text(
                    text = request?.studentName?:"",
                    color = bgColor,
                    style = TextSize13().bold()
                )
                Text(
                    text = "${request?.aridNo?:""}",
                    color = loginTabUnselectedTxtClr,
                    style = TextSize10().Regular()
                )
            }
        }

        Spacer(Modifier.height(10.dp))
        Text(
            text = "Requested an edit in",
            color = loginTabUnselectedTxtClr,
            style = TextSize11().Regular()
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = request?.lessonTitle?:"",
            color = bgColor,
            style = TextSize14().bold()
        )
        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .background(dataCellInfoBoxBg, RoundedCornerShape(4.dp))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(
                    text = request?.courseCode?:"",
                    color = fieldCursor,
                    style = TextSize10().bold()
                )
            }
            Spacer(Modifier.width(6.dp))
            Text(
                text = request?.courseName?:"",
                color = loginTabUnselectedTxtClr,
                style = TextSize11().Regular()
            )
        }

        Spacer(Modifier.height(12.dp))
        TeacherActionButton(
            text = "Review Edit",
            style = ActionButtonStyle.Primary,
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                onReview()
            }
        )
    }
}
@Composable
private fun RequestCardContainer(content: @Composable () -> Unit) {
    val shape = RoundedCornerShape(12.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(White, shape)
            .border(1.dp, fieldBorder, shape)
            .padding(14.dp)
    ) {
        content()
    }
}