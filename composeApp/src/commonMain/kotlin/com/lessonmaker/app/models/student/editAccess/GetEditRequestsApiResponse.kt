package com.lessonmaker.app.models.student.editAccess

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetEditRequestsApiResponse(
    @SerialName("status")
    val status: String? = null,
    @SerialName("message")
    val message: String? = null,
    @SerialName("data")
    val data: List<EditRequestData>?=null
)
@Serializable
data class EditRequestData(
    @SerialName("requestId")
    val requestId: Int? = null,

    @SerialName("status")
    val status: String? = null,

    @SerialName("lessonTitle")
    val lessonTitle: String? = null,

    @SerialName("teacherName")
    val teacherName: String? = null,

    @SerialName("courseCode")
    val courseCode: String? = null,

    @SerialName("comment")
    val comment: String? = null,

    @SerialName("requestAt")
    val requestAt: String? = null,

    @SerialName("reviewedAt")
    val reviewedAt: String? = null,

)
