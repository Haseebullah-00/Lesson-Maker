package com.lessonmaker.app.common.bottomSheets.rejectEditRequestBottomSheet


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.unit.dp
import com.lessonmaker.app.common.MainButtonNew
import com.lessonmaker.app.common.SimpleMultiLineInputFieldWithErrorNew
import com.lessonmaker.app.common.bottomSheets.BottomSheetCommonInterface
import com.lessonmaker.app.theme.Black
import com.lessonmaker.app.theme.REdF14336
import com.lessonmaker.app.theme.Regular
import com.lessonmaker.app.theme.TextSize11
import com.lessonmaker.app.theme.TextSize24
import com.lessonmaker.app.theme.White
import com.lessonmaker.app.theme.fieldCursor
import com.lessonmaker.app.theme.semiBold
import com.lessonmaker.app.theme.spaceBetweenFields
import lessonmaker.composeapp.generated.resources.Res
import lessonmaker.composeapp.generated.resources.new_cross_ic
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RejectEditRequestBottomSheet(
    commonInterface: BottomSheetCommonInterface,
    onSubmit: (String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var reason by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    ModalBottomSheet(
        onDismissRequest = {
            commonInterface.closeSheet()
        },
        sheetState = sheetState,
        containerColor = Color.White,
        shape = RoundedCornerShape(topEnd = 24.dp, topStart = 24.dp),
        tonalElevation = 16.dp,
        modifier = Modifier.fillMaxWidth().padding(bottom = 0.dp),
        dragHandle = {
            Box(modifier = Modifier.height(0.dp))
        },
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentSize()
                .padding(horizontal = 5.dp),
            backgroundColor = White,
            shape = RoundedCornerShape(5.dp),
            elevation = 0.dp
        ) {
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(White)
                    .imePadding()
                    .padding(horizontal = spaceBetweenFields),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Reject Edit Request",
                        style = TextSize24().semiBold(),
                        color = Black,
                        modifier = Modifier.weight(1f)
                    )

                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(fieldCursor)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                commonInterface.closeSheet()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(Res.drawable.new_cross_ic),
                            contentDescription = "Close",
                            modifier = Modifier.size(18.dp),
                            colorFilter = ColorFilter.tint(White)
                        )
                    }
                }

                // Reason field
                SimpleMultiLineInputFieldWithErrorNew(
                    text = reason,
                    hint = "Enter reason for rejection",
                    errorMessage = errorMessage,
                    maxLength = 250,
                    minLines = 3,
                    maxLines = 5,
                    onValueChange = {
                        reason = it
                        if (errorMessage != null) errorMessage = null
                    }
                )

                // The field's own error text is commented out, so it is shown here
                if (errorMessage != null) {
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(
                        text = errorMessage ?: "",
                        color = REdF14336,
                        style = TextSize11().Regular(),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Submit
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    MainButtonNew(heading = "Reject") {
                        if (reason.isBlank()) {
                            errorMessage = "Please enter a reason for rejection"
                        } else {
                            onSubmit(reason.trim())
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
}