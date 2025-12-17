import javax.inject.Inject

class GetTutorsUseCase @Inject constructor(
    private val tutorRepository: TutorRepository
) {
    suspend operator fun invoke(): List<TutorEntity> {
        return tutorRepository.getAllTutors()
    }
}