**Tutor Agency — Android Application**

**Application Purpose**

This application is created to make users’ lives easier by providing a simple and organized way to:

Find tutors

Filter tutors by subject

Register and log in securely

Discover suitable tutors in one place

The application connects students and tutors in a fast and user-friendly way.

**How to Use the Application**

_Splash Screen_

When the application starts, a splash screen is displayed while the app is loading.

_Authorization (Login / Register)_

The user is redirected to the authorization screen.

From this screen, the user can:

Log in using email and password

Navigate to student registration

_Student Registration_

The student enters an email and password.

Input validation is performed.

After successful registration, the user is redirected back to the Authorization screen to log in.

_Tutor List_

After successful authorization, the tutor list screen is displayed.

The user can:

Filter tutors by subject

Browse available tutors

Navigation

_Bottom navigation allows users to:_

View the tutor list

View tutor locations on a map (planned feature)

**Technologies and Architecture Used**

Kotlin

Android SDK

MVI Architecture

Clean Architecture

Presentation layer

Domain layer

Data layer

Hilt for Dependency Injection

ViewBinding

Coroutines and Flow

Firebase

Authentication

Firestore / Realtime Database

RecyclerView

ConstraintLayout

**Architectural Approach**

UI logic is handled inside ViewModels

Business logic is placed in the Domain layer

Data access is implemented using the Repository pattern

Fragments are responsible only for UI rendering and user interactions

Navigation follows the Single Activity architecture pattern

This structure ensures clean, predictable behavior and easy scalability.

**Additional Information**

The project is created for educational and examination purposes

The codebase is clean, modular, and easy to extend

**Planned future features include:**

Google Maps integration

Displaying tutor locations on a map

Chat functionality between students and tutors
