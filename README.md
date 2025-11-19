# Android (Native) Take-home Assignment (for CLPS)

Imagine in a real working scenario, you were assigned a task with the below information.

## What You Already Have

- A buildable app with an (incomplete) first entry screen which shows the hobbies selected by the user.
- The (fake) RESTful API call to fetch hobbies, where each hobby contains:
  - A unique name
  - Localization key
  - Number of users who selected this as a hobby
- The edit button that lets users edit their selected hobbies.
- The string resources in `strings.xml`.
- Dependency Injection setup using Koin.
- The `CdcTheme` for typography and colors.
- A `StringResource` sealed class that can hold either a plain `String` or a resource ID. You can call `.resolveCompose()` in Compose code to get a localized `String`.

## What You Need to Do

1. Implement the second screen - the hobby selection screen. UI should be written in Compose.

- The Composable should be a multiple item selection component that **can be reused in different scenarios**.
- The data should be automatically updated by polling the RESTful API every 3 seconds.
- Users can search by the name of the hobby. The hobby name is localized, so the search should be performed on the localized name.
- Selected hobbies should be saved on the device, i.e., when users quit the app and re-open, they should still see their last selected hobby.

2. Try to find issues on first screen that should display selected hobbies, and fix them.

### Design Screenshots of the Hobby Selection Screen

| Loading | Selected | Searched |
|---------|----------|----------|
| ![Loading](instructions_screenshots/loading.png) | ![Selected](instructions_screenshots/selected.png) | ![Searched](instructions_screenshots/searched.png) |

## Technical Requirements

- Data flow should be reactive by using Kotlin Flow.
- Read the existing implementation and try to adapt to the existing pattern.

## What You Need to Submit

- The final codebase uploaded to GitHub
- A video recording that demonstrates what you have created
- (Optional) Edit this README.md and add anything you want to explain

## Additional Information / Tips

- The above information might sound incomplete to you, without details. This is on purpose - you should derive the details using your **common sense**.
- Think about what should be in Compose and what should be in ViewModel.
- **You are encouraged to use AI**. We judge only by the outcome.

## Video Recording
![video](instructions_screenshots/Screen_recording_20251119_212723.mp4)

