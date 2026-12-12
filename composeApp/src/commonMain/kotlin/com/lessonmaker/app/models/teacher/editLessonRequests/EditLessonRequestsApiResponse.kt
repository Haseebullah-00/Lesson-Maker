package com.lessonmaker.app.models.teacher.editLessonRequests

import com.lessonmaker.app.models.teacher.colleaguesCourse.GetAllColleaguesCoursesData
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EditLessonRequestsApiResponse(
    @SerialName("status")
    val status: String? = null,
    @SerialName("message")
    val message: String? = null,
    @SerialName("data")
    val data: List<EditLessonRequestsData>?=null
)

@Serializable
data class EditLessonRequestsData(

    @SerialName("requestId")
    val requestId: Int? = null,

    @SerialName("lessonId")
    val lessonId: Int? = null,


    @SerialName("lessonTitle")
    val lessonTitle: String? = null,

    @SerialName("studentId")
    val studentId: Int? = null,

    @SerialName("studentName")
    val studentName: String? = null,

    @SerialName("aridNo")
    val aridNo: String? = null,

    @SerialName("courseCode")
    val courseCode: String? = null,

    @SerialName("courseName")
    val courseName: String? = null,


)
