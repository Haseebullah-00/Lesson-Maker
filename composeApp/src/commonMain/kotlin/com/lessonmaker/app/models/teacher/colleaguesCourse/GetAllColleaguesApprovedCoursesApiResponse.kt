package com.lessonmaker.app.models.teacher.colleaguesCourse

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetAllColleaguesApprovedCoursesApiResponse(
    @SerialName("status")
    val status: String? = null,
    @SerialName("message")
    val message: String? = null,
    @SerialName("data")
    val data: List<ColleaguesApprovedCoursesData>?=null
)
@Serializable
data class ColleaguesApprovedCoursesData(
    @SerialName("courseId")
    val courseId: Int?=0,
    @SerialName("courseCode")
    val courseCode: String?=null,
    @SerialName("courseName")
    val courseName: String?=null,
    @SerialName("courseOwnerTeacherId")
    val courseOwnerTeacherId: Int?=0,
    @SerialName("courseOwnerTeacherName")
    val courseOwnerTeacherName: String?=null,
    @SerialName("lessonCount")
    val lessonCount: Int?=0,
    @SerialName("requestId")
    val requestId: Int?=null,

    @SerialName("requestDate")
    val requestDate: String?=null,



    )