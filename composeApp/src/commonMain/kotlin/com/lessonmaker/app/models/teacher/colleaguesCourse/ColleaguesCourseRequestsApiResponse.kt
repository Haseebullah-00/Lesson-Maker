package com.lessonmaker.app.models.teacher.colleaguesCourse

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ColleaguesCourseRequestsApiResponse(
    @SerialName("status")
    val status: String? = null,
    @SerialName("message")
    val message: String? = null,
    @SerialName("data")
    val data: List<ColleaguesCourseRequestsData>?=null
)
@Serializable
data class ColleaguesCourseRequestsData(
    @SerialName("courseId")
    val courseId: Int?=0,
    @SerialName("courseCode")
    val courseCode: String?=null,
    @SerialName("courseName")
    val courseName: String?=null,
    @SerialName("requestingTeacherId")
    val requestingTeacherId: Int?=0,
    @SerialName("requestingTeacherName")
    val requestingTeacherName: String?=null,

    @SerialName("requestId")
    val requestId: Int?=null,

    @SerialName("requestStatus")
    val requestStatus: String?=null,

    @SerialName("requestDate")
    val requestDate: String?=null,



    )