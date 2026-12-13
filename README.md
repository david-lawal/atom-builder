# AtomBuilder

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android_Studio-4285F4?style=for-the-badge&logo=androidstudio&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)

## Overview

AtomBuilder is an interactive educational Android application designed
to help secondary school students develop their understanding of
atomic structure through gamified learning.

The application challenges users to construct atoms by selecting
the correct number of protons, neutrons and electrons across ten
progressive levels, covering the first ten elements of the periodic table.

Developed as part of my final-year Mobile Development module at the
University of Salford.

## Key Features

- Ten interactive gameplay levels
- Dynamic proton, neutron and electron counters
- Interactive atomic visualisation
- Real-time answer validation and feedback
- Score tracking and level progression
- Educational instructions
- Reset functionality
- Dedicated results screen
- Custom application branding and interface

## Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Application logic and functionality |
| XML | User interface layouts |
| Android SDK | Native Android development |
| Android Studio | Development and debugging |
| Navigation Component | Fragment navigation |
| Gradle | Build and dependency management |
| Git | Version control |

## Application Architecture

The application uses a fragment-based structure, separating
individual screens and gameplay components.

| Component | Responsibility |
|---|---|
| MainActivity | Main application activity |
| HomeFragment | Application home screen |
| InstructorFragment | Educational instructions |
| GameFragment | Gameplay and interaction |
| ResultsFragment | Results presentation |
| AtomView | Atomic visualisation |
| Element | Element-related data |

## Application Flow

```mermaid
flowchart TD
    A[Home Screen] --> B[Instructions]
    A --> C[Gameplay]
    B --> A
    C --> D[Construct Atom]
    D --> E[Validate Answer]
    E --> F{Correct Answer?}
    F -->|Yes| G[Progress Through Levels]
    F -->|No| D
    G --> H[Results Screen]
```

## Screenshots

| Home Screen | Instructions | Gameplay |
|:---:|:---:|:---:|
| <img src="screenshots/home.png" width="240"> | <img src="screenshots/instructions.png" width="240"> | <img src="screenshots/gameplay.png" width="240"> |

| Answer Feedback | Results Screen |
|:---:|:---:|
| <img src="screenshots/feedback.png" width="240"> | <img src="screenshots/results.png" width="240"> |


## Getting Started

### Prerequisites

- Android Studio
- Compatible Android SDK
- Android emulator or physical Android device

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/david-lawal/atom-builder.git
   ```

2. Open the project in Android Studio.
3. Allow Gradle to synchronise.
4. Select an Android emulator or connected device.
5. Build and run the application.

## Development Process

AtomBuilder was developed through five iterative prototypes,
progressively introducing application navigation, gameplay mechanics,
answer validation, visual improvements and final application testing.

## Skills Demonstrated

- Native Android application development
- Kotlin programming
- Object-oriented programming
- User interface design
- Application navigation
- State management
- Debugging and problem-solving
- Iterative software development

## Future Improvements

- Additional elements from the periodic table
- Multiple difficulty settings
- Persistent user progress
- Expanded educational content
- Additional automated testing
- Improved accessibility

## Author

**David Lawal**

BSc Software Engineering — University of Salford

[LinkedIn](https://www.linkedin.com/in/david-lawal-799977335/) |
[GitHub](https://github.com/david-lawal)

## Project Status

Completed university coursework — December 2026.
