import com.example.homework27.domain.model.Subject

data class TutorListState(
    val subjectChips: List<Subject> = emptyList(),
    val tutors: List<TutorEntity> = emptyList(),
    val selectedSubject: String? = null,
    val isLoading: Boolean = false
)