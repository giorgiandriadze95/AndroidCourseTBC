package com.example.homework27.presentation.screen.tutorlist

sealed interface TutorListEvent {
    data object LoadInitialData : TutorListEvent

    data class SubjectChipClicked(val subjectName: String) : TutorListEvent
}