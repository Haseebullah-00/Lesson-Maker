package com.lessonmaker.app.mainScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.lessonmaker.app.mainScreen.account.AccountScreenFlow
import com.lessonmaker.app.mainScreen.account.changePassword.ChangePasswordScreen
import com.lessonmaker.app.mainScreen.account.editProfile.EditProfileScreen
import com.lessonmaker.app.mainScreen.account.privacyAndPolicy.PrivacyAndPolicy
import com.lessonmaker.app.mainScreen.account.termsAndConditions.TermsAndCondition
import com.lessonmaker.app.mainScreen.bottomNavigation.NavigationWidget
import com.lessonmaker.app.mainScreen.category.CategoryScreen
import com.lessonmaker.app.mainScreen.category.subCategory.SubCategoryScreen
import com.lessonmaker.app.mainScreen.category.subCategory.subCategoryDetail.SubCategoryDetailScreen
import com.lessonmaker.app.mainScreen.category.subCategory.subCategoryDetail.quizDetail.QuizDetailScreen
import com.lessonmaker.app.mainScreen.category.subCategory.subCategoryDetail.quizDetail.quizQuestion.QuizQuestionsScreen
import com.lessonmaker.app.mainScreen.category.subCategory.subCategoryDetail.quizDetail.quizQuestion.yourPositionScreen.YourPositionScreen
import com.lessonmaker.app.mainScreen.home.AboutMe.AboutMeScreen
import com.lessonmaker.app.mainScreen.home.LaunchHomeScreenFlow
import com.lessonmaker.app.mainScreen.leaderBoard.LeaderBoardScreenFlow
import com.lessonmaker.app.mainScreen.notification.NotificationScreen
import com.lessonmaker.app.mainScreen.studentFlow.StudentDummyStore
import com.lessonmaker.app.mainScreen.studentFlow.editAccess.StudentEditAccessScreenFlow
import com.lessonmaker.app.mainScreen.studentFlow.editAccess.lessons.StudentEditCourseLessonsScreenFlow
import com.lessonmaker.app.mainScreen.studentFlow.editAccess.lessons.editLesson.StudentEditLessonScreenFlow
import com.lessonmaker.app.mainScreen.studentFlow.myCourses.StudentMyCoursesScreenFLow
import com.lessonmaker.app.mainScreen.studentFlow.myCourses.lessons.StudentLessonsScreenFlow
import com.lessonmaker.app.mainScreen.studentFlow.myCourses.lessons.lessonContent.StudentLessonContentScreenFlow
import com.lessonmaker.app.mainScreen.studentFlow.profile.StudentProfileScreenFlow
import com.lessonmaker.app.mainScreen.studentFlow.sideMenu.StudentSideMenuScreen
import com.lessonmaker.app.mainScreen.teacherFlow.RightModalDrawer
import com.lessonmaker.app.mainScreen.teacherFlow.TeacherSideMenuScreen
import com.lessonmaker.app.mainScreen.teacherFlow.myCourses.TeacherMyCoursesScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.myCourses.lessons.TeacherLessonScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.myCourses.lessons.addLesson.TeacherAddLessonScreenFLow
import com.lessonmaker.app.mainScreen.teacherFlow.profile.TeacherProfileScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.requests.TeacherRequestsScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.requests.TeacherRequestsStore
import com.lessonmaker.app.mainScreen.teacherFlow.requests.reviewEditRequestScreen.ReviewEditRequestScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.allowAccess.AllowAccessScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.allowedAccess.AllowedAccessScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.archived.TeacherArchivedScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.archived.lessons.TeacherArchivedLessonScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.archived.lessons.addLesson.TeacherAddArchivedLessonScreenFLow
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.colleaguesCourses.ColleaguesCoursesScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.colleaguesCourses.addColleaguesCourses.AddColleaguesCoursesScreenFlow
import com.lessonmaker.app.mainScreen.teacherFlow.sideBar.notesApprovals.NotesApprovalsScreenFlow
import com.lessonmaker.app.mainScreen.toolbar.ToolBar
import com.lessonmaker.app.navigationControler.DashboardSubScreen
import com.lessonmaker.app.navigationControler.Screen
import com.lessonmaker.app.shared.statusBarStyle.StatusBarIconColor
import com.lessonmaker.app.shared.statusBarStyle.setStatusBarIconColor
import com.lessonmaker.app.singleTopNavigation
import com.lessonmaker.app.theme.White
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel

//@Composable
//fun DashboardScreen(destination: String? = null, newRouts: (String) -> Unit)
//{
//    val dashboardViewModel = koinViewModel<DashboardViewModel>()
//    // val userViewModel = koinViewModel<UserModel>()
//    val navController = rememberNavController()
//    var alertMessage by remember { mutableStateOf("") }
//    val coroutineScope = rememberCoroutineScope()
//    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
//
//    setStatusBarIconColor(StatusBarIconColor.Light)
//
//
//    LaunchedEffect(navController) {
//        navController.currentBackStackEntryFlow.collect { backStackEntry ->
//
//        }
//    }
//
//    val scope = rememberCoroutineScope()
//
//    val topModifier = if (dashboardViewModel.toolBarViewModel.showToolbar) {
//        Modifier
//            .fillMaxSize()
//        //.statusBarsPadding()
//        /*.padding(
//            if (dashboardViewModel.showBottomNavigation) {
//                PaddingValues(0.dp)
//            } else {
//                WindowInsets.navigationBars.asPaddingValues()
//            }
//        )*/
//    } else {
//        Modifier
//            .fillMaxSize()
//        /*.padding(
//            if (dashboardViewModel.showBottomNavigation) {
//                PaddingValues(0.dp)
//            } else {
//                WindowInsets.navigationBars.asPaddingValues()
//            }
//        )*/
//    }
//
//
//    var backColor = PrimaryColor
//
//
////    Box(modifier = Modifier.background(color = White))
////    {
////        MaterialTheme() {
////            Box {
////
////                Scaffold(
////                    modifier = topModifier,
////                    containerColor = Transparent,
////                    bottomBar = {
////                        if (dashboardViewModel.showBottomNavigation) {
////                            NavigationWidget(navigationViewModel = dashboardViewModel.navigationViewModel) {
////                                if (it == "ADD") {
////
////                                } else {
////                                    navController.clearBackIfAtDashBoard(
////                                        newPath = it,
////                                        dashboardViewModel = dashboardViewModel
////                                    )?.let {
////
////                                        navController.singleTopNavigation(it)
////                                    }
////                                }
////                            }
////                        }
////
////                    },
////
////                    topBar = {
////                        if (dashboardViewModel.toolBarViewModel.showToolbar) {
////                            ToolBar(toolBarViewModel = dashboardViewModel.toolBarViewModel) {
////                                when (it) {
////                                    DashboardSubScreen.POPBackStack.route -> {
////                                        navController.popBackStack()
////                                    }
////
////                                    DashboardSubScreen.ShowSideBar.route -> {
////                                        scope.launch {
////                                            drawerState.open()
////                                        }
////                                    }
////
////                                    else -> {
////                                        navController.navigate(it)
////                                    }
////                                }
////                            }
////                        }
////                    }
////                )
////                { paddingValues ->
////                    Box(
////                        modifier = Modifier
////                            .fillMaxSize().background(Transparent)
////                    ) {
////
////                        val topBarPadding =
////                            if (dashboardViewModel.toolBarViewModel.showToolbar) paddingValues.calculateTopPadding() else 0.dp
////
////                        val bottomNavigationPadding =
////                            if (dashboardViewModel.showBottomNavigation) 52.dp else 0.dp
////                        Box(
////                            modifier = Modifier.fillMaxSize()
////                                .padding(top = topBarPadding)
////                                .padding(
////                                    bottom =
////                                        if (dashboardViewModel.showBottomNavigation) {
////                                            75.dp
////                                        } else {
////                                            0.dp
////                                        }
////                                )
////                            /*.then(
////                                if (dashboardViewModel.showBottomNavigation) {
////                                    Modifier
////                                        .padding(bottom = 75.dp)
////                                        .navigationBarsPadding()
////                                } else {
////                                    Modifier
////                                }
////                            )*/
////                            /*.then(
////                                if (dashboardViewModel.showBottomNavigation) {
////                                    Modifier.navigationBarsPadding()
////                                } else {
////                                    Modifier
////                                }
////                            )*/
////                        )
////                        {
////                            Navigations(
////                                destination = destination,
////                                navController = navController,
////                                dashboardViewModel
////                            ) {
////                                newRouts.invoke(it)
////                            }
////                        }
////
////                    }
////                }
////            }
////
////        }
////    }
//
//
//    Box(modifier = Modifier.background(color = White)) {
//        MaterialTheme {
//
//            RightModalDrawer(
//                modifier = Modifier.fillMaxSize(),
//                drawerState = drawerState,
//                gesturesEnabled = false,
//                drawerContent = {
//                    TeacherSideMenuScreen { route ->
//                        scope.launch { drawerState.close() }
//                        when (route) {
//                            DashboardSubScreen.POPBackStack.route -> navController.popBackStack()
//                            "close" -> Unit
//                            else -> navController.singleTopNavigation(route)
//                        }
//                    }
//                }
//            ) {
//                // everything that used to be inside MaterialTheme goes here
//                Box {
//                    Scaffold(
//                        modifier = topModifier,
//                        containerColor = Transparent,
//                        bottomBar = { if (dashboardViewModel.showBottomNavigation) {
//                            // Track route changes using snapshotFlow
//                            var currentRoute by remember { mutableStateOf<String?>(null) }
//
//                            LaunchedEffect(navController) {
//                                snapshotFlow { navController.currentBackStackEntry?.destination?.route }
//                                    .collect { route ->
//                                        currentRoute = route
//                                        println("📍 DashboardScreen: Route changed to: $route")
//                                    }
//                            }
//
//                            NavigationWidget(
//                                homeNewRoute = {
////                            if (it.equals(DashboardSubScreen.AccountScreen.route)) {
////                                scope.launch { drawerState.open() }
////                                return@NavigationWidget
////                            }
//                                    navController.navigate(it)
//                                },
//                                currentRoute = currentRoute
//                            )
//                        }},
//                        topBar = { /* unchanged, ShowSideBar already calls drawerState.open() */ }
//                    ) { paddingValues ->
//                        /* unchanged */
//                    }
//                }
//            }
//        }
//    }
//
//
//}

@Composable
fun DashboardScreen(destination: String? = null, newRouts: (String) -> Unit) {
    val dashboardViewModel = koinViewModel<DashboardViewModel>()
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    setStatusBarIconColor(StatusBarIconColor.Light)

    // current route, used by the bottom bar
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Box(modifier = Modifier.background(color = White)) {
        MaterialTheme {

            RightModalDrawer(
                modifier = Modifier.fillMaxSize(),
                drawerState = drawerState,
                gesturesEnabled = false, // opened only via the toolbar menu button
                drawerContent = {
                    val onMenuRoute: (String) -> Unit = { route ->
                        scope.launch { drawerState.close() }
                        when (route) {
                            "close" -> Unit
                            DashboardSubScreen.POPBackStack.route -> navController.popBackStack()
                            else -> navController.singleTopNavigation(route)
                        }
                    }
                    if (dashboardViewModel.sharedPreferenceManager.isTeacherLoggedIn) {
                        TeacherSideMenuScreen(dashboardViewModel = dashboardViewModel, dashboardRoutes = onMenuRoute)
                    } else {
                        StudentSideMenuScreen(dashboardViewModel = dashboardViewModel, dashboardRoutes = onMenuRoute)
                    }
                }
            ) {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Transparent,

                    bottomBar = {
                        if (dashboardViewModel.showBottomNavigation) {
                            NavigationWidget(
                                navigationViewModel = dashboardViewModel.navigationViewModel,
                                currentRoute = currentRoute,
                                homeNewRoute = { route ->
                                    navController.clearBackIfAtDashBoard(
                                        newPath = route,
                                        dashboardViewModel = dashboardViewModel
                                    )?.let { navController.singleTopNavigation(it) }
                                }
                            )
                        }
                    },

                    topBar = {
                        if (dashboardViewModel.toolBarViewModel.showToolbar) {
                            ToolBar(toolBarViewModel = dashboardViewModel.toolBarViewModel) {
                                when (it) {
                                    DashboardSubScreen.POPBackStack.route -> {
                                        navController.popBackStack()
                                    }

                                    // menu (hamburger) button -> open drawer
                                    DashboardSubScreen.ShowSideBar.route -> {
                                        scope.launch { drawerState.open() }
                                    }

                                    else -> navController.navigate(it)
                                }
                            }
                        }
                    }
                ) { paddingValues ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                    ) {
                        Navigations(
                            destination = destination,
                            navController = navController,
                            dashboardViewModel = dashboardViewModel
                        ) {
                            newRouts.invoke(it)
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun Navigations(
    destination: String?,
    navController: NavHostController,
    dashboardViewModel: DashboardViewModel,
    mainNavigationRoute: (String) -> Unit
) {
    /*LaunchedEffect(destination) {
        when {
            destination.handleNull()
                .startsWith(DashboardSubScreen.MyOrderDetailScreen.baseRoute) -> {
                navController.singleTopNavigation(destination.handleNull())
            }

            destination.handleNull()
                .startsWith(DashboardSubScreen.NotificationDetailsScreen.START_ROUTE) -> {
                navController.singleTopNavigation(destination.handleNull())
            }

            destination.handleNull()
                .startsWith(DashboardSubScreen.ProductDetailsScreenFlow.START_ROUTE) -> {
                navController.singleTopNavigation(destination.handleNull())
            }

            else -> {

            }
        }
    }*/



    NavHost(
        navController = navController,
        startDestination =if (dashboardViewModel.sharedPreferenceManager.isTeacherLoggedIn)
            DashboardSubScreen.TeacherMyCoursesScreenFlow.route
        else
            DashboardSubScreen.StudentMyCoursesScreenFLow.route
    ) {

        composable(DashboardSubScreen.LaunchHomeScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,

                showBackText = true,
                backHeading = "My Courses",
                subHeading = "Welcome back, Dr. Adnan",
                showMenu = true

            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)

            LaunchHomeScreenFlow(dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }
            }
        }
        val teacherName = dashboardViewModel.sharedPreferenceManager.getTeacher()?.name?:""

        composable(DashboardSubScreen.TeacherMyCoursesScreenFlow.route) {
                dashboardViewModel.toolBarViewModel.updateToolBar(
                    showToolbar = true,

                    showBackText = true,
                    backHeading = "My Courses",
                    subHeading = "Welcome back, ${teacherName}",
                    showMenu = true

                )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            TeacherMyCoursesScreenFlow(dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }
            }
        }


        composable(DashboardSubScreen.TeacherLessonScreenFlow.BASE_ROUTE) {
            val courseId =
                it.arguments?.getString(DashboardSubScreen.TeacherLessonScreenFlow.COURSE_ID) ?: ""
            val courseCode =
                it.arguments?.getString(DashboardSubScreen.TeacherLessonScreenFlow.COURSE_CODE) ?: ""
            val courseTitle =
                it.arguments?.getString(DashboardSubScreen.TeacherLessonScreenFlow.COURSE_NAME) ?: ""
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showBackText = true,
                backHeading = "$courseCode Lecture Notes",
                subHeading = courseTitle
            )

            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            TeacherLessonScreenFlow(courseId = courseId, courseCode = courseCode, courseName = courseTitle,dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }
            }
        }



        composable(DashboardSubScreen.TeacherArchivedLessonScreenFlow.BASE_ROUTE) {
            val courseId =
                it.arguments?.getString(DashboardSubScreen.TeacherLessonScreenFlow.COURSE_ID) ?: ""
            val courseCode =
                it.arguments?.getString(DashboardSubScreen.TeacherLessonScreenFlow.COURSE_CODE) ?: ""
            val courseTitle =
                it.arguments?.getString(DashboardSubScreen.TeacherLessonScreenFlow.COURSE_NAME) ?: ""
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showBackText = true,
                backHeading = "$courseCode Lecture Notes",
                subHeading = courseTitle
            )

            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            TeacherArchivedLessonScreenFlow(courseId = courseId, courseCode = courseCode, courseName = courseTitle,dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }
            }
        }

        composable(DashboardSubScreen.TeacherAddLessonScreenFLow.BASE_ROUTE) {
            val courseId =
                it.arguments?.getString(DashboardSubScreen.TeacherAddLessonScreenFLow.COURSE_ID) ?: ""
            val courseCode =
                it.arguments?.getString(DashboardSubScreen.TeacherAddLessonScreenFLow.COURSE_CODE) ?: ""
            val courseTitle =
                it.arguments?.getString(DashboardSubScreen.TeacherAddLessonScreenFLow.COURSE_NAME) ?: ""
            val lessonId =
                it.arguments?.getString(DashboardSubScreen.TeacherAddLessonScreenFLow.LESSON_ID) ?: ""
            val isEdit = (lessonId.toIntOrNull() ?: 0) > 0
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showBackText = true,
                backHeading = if(isEdit) "Edit Lecture Notes" else "New Lecture Notes",
                subHeading = "Course: ${courseCode}${courseTitle}"
            )

            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            TeacherAddLessonScreenFLow(courseId = courseId, courseCode = courseCode, courseName = courseTitle, lessonId = lessonId, dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }
            }
        }

        composable(DashboardSubScreen.TeacherAddArchivedLessonScreenFLow.BASE_ROUTE) {
            val courseId =
                it.arguments?.getString(DashboardSubScreen.TeacherAddLessonScreenFLow.COURSE_ID) ?: ""
            val courseCode =
                it.arguments?.getString(DashboardSubScreen.TeacherAddLessonScreenFLow.COURSE_CODE) ?: ""
            val courseTitle =
                it.arguments?.getString(DashboardSubScreen.TeacherAddLessonScreenFLow.COURSE_NAME) ?: ""
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showBackText = true,
                backHeading = "New Lecture Notes",
                subHeading = "Course: ${courseCode}${courseTitle}"
            )

            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            TeacherAddArchivedLessonScreenFLow(courseId = courseId, courseCode = courseCode, courseName = courseTitle,dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }
            }
        }

        composable(DashboardSubScreen.TeacherRequestsScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackText = true,
                backHeading = "Requests",
                subHeading = "Notes access and student edit suggestions"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            TeacherRequestsScreenFlow(dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.ReviewEditRequestScreenFlow.BASE_ROUTE) { backStackEntry ->
            val requestId = backStackEntry.arguments
                ?.getString(DashboardSubScreen.ReviewEditRequestScreenFlow.REQUEST_ID) ?: ""
            val lessonId = backStackEntry.arguments
                ?.getString(DashboardSubScreen.ReviewEditRequestScreenFlow.LESSON_ID) ?: ""
            val studentId = backStackEntry.arguments
                ?.getString(DashboardSubScreen.ReviewEditRequestScreenFlow.STUDENT_ID) ?: ""
            val courseCode = backStackEntry.arguments
                ?.getString(DashboardSubScreen.ReviewEditRequestScreenFlow.COURSE_CODE) ?: ""
            val lessonTitle = backStackEntry.arguments
                ?.getString(DashboardSubScreen.ReviewEditRequestScreenFlow.LESSON_TITLE) ?: ""

            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showBackText = true,
                backHeading = "Review Edit",
                subHeading = "${courseCode} · ${lessonTitle}"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            ReviewEditRequestScreenFlow(
                requestId = requestId,
                lessonId = lessonId,
                studentId = studentId,
                dashboardViewModel = dashboardViewModel
            ) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.TeacherProfileScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackText = true,
                backHeading = "Teacher Profile",
                subHeading = "Your account details"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            TeacherProfileScreenFlow(dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.TeacherArchivedScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackText = true,
                showBackImage = true,
                backHeading = "Archived",
                subHeading = "Courses you have archived"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            TeacherArchivedScreenFlow(dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.ColleaguesCoursesScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackText = true,
                showBackImage = true,
                backHeading = "Colleagues’ Courses",
                subHeading = "Courses shared by your colleagues"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation =false)
            ColleaguesCoursesScreenFlow(dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.AddColleaguesCoursesScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackText = true,
                showBackImage = true,
                backHeading = "Add Colleagues’ Courses",
                subHeading = "Browse courses and request their lecture notes"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            AddColleaguesCoursesScreenFlow(dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.NotesApprovalsScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackText = true,
                showBackImage = true,
                backHeading = "Notes Approvals",
                subHeading = "Student edit suggestions waiting for your review"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            NotesApprovalsScreenFlow(dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.AllowAccessScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackText = true,
                showBackImage = true,
                backHeading = "Allow Access",
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            AllowAccessScreenFlow(dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.AllowedAccessScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackText = true,
                showBackImage = true,
                backHeading = "Allowed Students",
                subHeading = "Approved Academic Members"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            AllowedAccessScreenFlow(dashboardViewModel = dashboardViewModel) {
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }
        composable(DashboardSubScreen.StudentMyCoursesScreenFLow.route) {
            val name = dashboardViewModel.sharedPreferenceManager.getStudent().let { "${it?.name?:""} (${it?.aridNo?:""})" }
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackText = true,
                backHeading = "My Enrolled Courses",
                subHeading = "Welcome back, $name",
                showMenu = true
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            StudentMyCoursesScreenFLow(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.StudentLessonsScreenFlow.BASE_ROUTE) {
            val courseId = it.arguments?.getString(DashboardSubScreen.StudentLessonsScreenFlow.COURSE_ID) ?: ""
            val courseCode = it.arguments?.getString(DashboardSubScreen.StudentLessonsScreenFlow.COURSE_CODE) ?: ""
            val courseName = it.arguments?.getString(DashboardSubScreen.StudentLessonsScreenFlow.COURSE_NAME) ?: ""
            val teacherId = it.arguments?.getString(DashboardSubScreen.StudentLessonsScreenFlow.TEACHER_ID) ?: ""
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showBackText = true,
                backHeading = "$courseCode Lecture Notes",
                subHeading = courseName
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            StudentLessonsScreenFlow(courseId, courseCode, courseName, teacherId,dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.StudentLessonContentScreenFlow.BASE_ROUTE) {
            val lessonId = it.arguments?.getString(DashboardSubScreen.StudentLessonContentScreenFlow.LESSON_ID) ?: ""
            val courseCode = it.arguments?.getString(DashboardSubScreen.StudentLessonContentScreenFlow.COURSE_CODE) ?: ""
            val number = StudentDummyStore.lesson(lessonId)?.number ?: 1
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showBackText = true,
                backHeading = "Lesson Content",
                subHeading = "$courseCode • Lesson $number"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            StudentLessonContentScreenFlow(lessonId, courseCode, dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.StudentEditAccessScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true, showBackImage = true, showBackText = true,
                backHeading = "Edit Access",
                subHeading = "Courses where your teachers allowed you to edit"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            StudentEditAccessScreenFlow(dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.StudentEditCourseLessonsScreenFlow.BASE_ROUTE) {
            val courseId = it.arguments?.getString(DashboardSubScreen.StudentEditCourseLessonsScreenFlow.COURSE_ID) ?: ""
            val code = it.arguments?.getString(DashboardSubScreen.StudentEditCourseLessonsScreenFlow.COURSE_CODE) ?: ""
            val name = it.arguments?.getString(DashboardSubScreen.StudentEditCourseLessonsScreenFlow.COURSE_NAME) ?: ""
            val teacherId = it.arguments?.getString(DashboardSubScreen.StudentEditCourseLessonsScreenFlow.TEACHER_ID) ?: ""
            val editCourseTeacherName  = it.arguments?.getString(DashboardSubScreen.StudentEditCourseLessonsScreenFlow.TEACHER_NAME) ?: ""
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true, showBackImage = true, showBackText = true,
                backHeading = "$code Lecture Notes",
                subHeading = "$name · Edit mode"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            StudentEditCourseLessonsScreenFlow(courseId, code, name, teacherId = teacherId, teacherName = editCourseTeacherName,dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.StudentEditLessonScreenFlow.BASE_ROUTE) {
            val lessonId = it.arguments?.getString(DashboardSubScreen.StudentEditLessonScreenFlow.LESSON_ID) ?: ""
            val code = it.arguments?.getString(DashboardSubScreen.StudentEditLessonScreenFlow.COURSE_CODE) ?: ""
            val name = it.arguments?.getString(DashboardSubScreen.StudentEditLessonScreenFlow.COURSE_NAME) ?: ""
            val teacherId = it.arguments?.getString(DashboardSubScreen.StudentEditLessonScreenFlow.TEACHER_ID) ?: ""
            val editCourseTeacherName  = it.arguments?.getString(DashboardSubScreen.StudentEditLessonScreenFlow.TEACHER_NAME) ?: ""

            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true, showBackImage = true, showBackText = true,
                backHeading = "Edit Lesson",
                subHeading = "$code · $name"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            StudentEditLessonScreenFlow(lessonId = lessonId, courseCode = code, courseName = name, teacherId = teacherId, teacherName = editCourseTeacherName, dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }

        composable(DashboardSubScreen.StudentProfileScreenFlow.route) {
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackText = true,
                backHeading = "Student Profile",
                subHeading = "Your account details"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            StudentProfileScreenFlow(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> mainNavigationRoute.invoke(newRoute)
                        else -> navController.navigate(newRoute)
                    }
                }
            }
        }


        composable(DashboardSubScreen.AboutMeScreen.route){

            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showShare = true,
                showBackText = true,
                backHeading = "About Me"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            AboutMeScreen(dashboardViewModel=dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }
            }
        }
        composable(DashboardSubScreen.CategoryScreen.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = false,
                showShare = false,
                showBackText = true,
                backHeading = "Discover"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            CategoryScreen(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }

            }

        }
        composable (DashboardSubScreen.SubCategoryScreen.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showShare = true,
                showBackText = true,
                backHeading = "Sports"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            SubCategoryScreen(dashboardViewModel = dashboardViewModel){

                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }
            }

        }
        composable (DashboardSubScreen.SubCategoryDetailScreen.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showShare = true,
                showBackText = true,
                backHeading = "Soccer"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            SubCategoryDetailScreen(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }

            }
        }
        composable(DashboardSubScreen.QuizDetailScreen.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showShare = true,
                showBackText = true,
                backHeading = "Quiz Details"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            QuizDetailScreen(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }

            }

        }
        composable(DashboardSubScreen.QuizQuestionsScreen.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showShare = true,
                showBackText = true,
                backHeading = "Quiz Details"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            QuizQuestionsScreen(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }

            }

        }
        composable(DashboardSubScreen.YourPositionScreen.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showShare = true,
                showBackText = true,
                backHeading = "Quiz Details"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            YourPositionScreen(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }

            }

        }
        composable(DashboardSubScreen.NotificationScreen.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = false,
                showShare = false,
                showBackText = true,
                backHeading = "Notifications"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            NotificationScreen(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }

            }

        }
        composable(DashboardSubScreen.AccountScreenFlow.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
            showToolbar = true,
            showBackImage = false,
            showShare = false,
            showBackText = true,
            backHeading = "Profile"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            AccountScreenFlow(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }

            }

        }
        composable(DashboardSubScreen.EditProfileScreen.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showShare = true,
                showBackText = true,
                backHeading = "Edit Profile"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            EditProfileScreen(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }

            }
        }
        composable(DashboardSubScreen.ChangePasswordScreen.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showShare = true,
                showBackText = true,
                backHeading = "Change Password"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            ChangePasswordScreen(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }

            }

        }
        composable(DashboardSubScreen.PrivacyAndPolicy.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
            showToolbar = true,
            showBackImage = true,
            showShare = true,
            showBackText = true,
            backHeading = "Privacy Policy"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            PrivacyAndPolicy(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }
            }

        }


        composable(DashboardSubScreen.TermsAndConditions.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = true,
                showShare = true,
                showBackText = true,
                backHeading = "Terms And Conditions"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = false)
            TermsAndCondition(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }
            }

        }
        composable(DashboardSubScreen.LeaderBoardScreenFlow.route){
            dashboardViewModel.toolBarViewModel.updateToolBar(
                showToolbar = true,
                showBackImage = false,
                showShare = true,
                showBackText = true,
                backHeading = "Leaderboard"
            )
            dashboardViewModel.updateBottomNavigation(showBottomNavigation = true)
            LeaderBoardScreenFlow(dashboardViewModel = dashboardViewModel){
                navController.clearBackIfAtDashBoard(
                    newPath = it,
                    dashboardViewModel = dashboardViewModel
                )?.let { newRoute ->
                    when {
                        newRoute == Screen.LoginScreenFlow.route -> {
                            mainNavigationRoute.invoke(newRoute)
                        }

                        else -> {
                            navController.navigate(newRoute)
                        }
                    }

                }

            }

        }

















    }
}

fun NavHostController.clearBackIfAtDashBoard(
    newPath: String,
    dashboardViewModel: DashboardViewModel
): String? {
    if (this.currentDestination?.route.equals(newPath)) {
        return null
    }
    if (newPath.equals(DashboardSubScreen.POPBackStack.route)) {
        //dashboardViewModel.toolBarViewModel.backListener = null
        this.popBackStack()

        return null
    }
    val dashboardScreens = ArrayList<String>()
    dashboardScreens.add(DashboardSubScreen.LaunchHomeScreenFlow.route)


    /*dashboardScreens.add(DashboardSubScreen.AccountScreen.route)
    dashboardScreens.add(DashboardSubScreen.SavedVehiclesScreen.route)
    dashboardScreens.add(DashboardSubScreen.ThankyouScreenFlow.route)*/
    if (dashboardScreens.contains(newPath)) {
        this.navigate(newPath) {
            popUpTo(newPath) {
                inclusive = false
            }
            launchSingleTop = true
        }
        return null
    }
    return newPath
}

