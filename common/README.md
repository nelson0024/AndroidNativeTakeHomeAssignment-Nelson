# Common Module

This module contains reusable UI components that follow the CDC design system and can be used across the application.

## Components

### PrimaryButton

A primary action button with the CDC theme styling.

**Usage:**

```kotlin
import com.crypto.exchange.androidnativetakehomeassignment.common.components.PrimaryButton

PrimaryButton(
    text = "Click Me",
    onClick = { /* Handle click */ },
    modifier = Modifier.fillMaxWidth(),
    enabled = true
)
```

**Parameters:**
- `text: String` - The text to display on the button
- `onClick: () -> Unit` - Callback when button is clicked
- `modifier: Modifier` - Optional modifier for the button (default: `Modifier`)
- `enabled: Boolean` - Whether the button is enabled (default: `true`)

**Features:**
- Automatically handles pressed state with color changes
- Follows CDC color scheme (blue background, white text)
- Minimum height of 48dp for accessibility
- Rounded corners (8dp)
- Disabled state with reduced opacity

### SecondaryButton

A secondary action button with the CDC theme styling.

**Usage:**

```kotlin
import com.crypto.exchange.androidnativetakehomeassignment.common.components.SecondaryButton

SecondaryButton(
    text = "Add More",
    onClick = { /* Handle click */ },
    modifier = Modifier,
    enabled = true
)
```

**Parameters:**
- `text: String` - The text to display on the button
- `onClick: () -> Unit` - Callback when button is clicked
- `modifier: Modifier` - Optional modifier for the button (default: `Modifier`)
- `enabled: Boolean` - Whether the button is enabled (default: `true`)

**Features:**
- Automatically handles pressed state with color changes
- Follows CDC color scheme (translucent blue background, blue text)
- Minimum height of 48dp for accessibility
- Rounded corners (8dp)
- Disabled state with reduced opacity

## Adding to Your Module

To use the common module in your module, add it as a dependency in your `build.gradle.kts`:

```kotlin
dependencies {
    implementation(project(":common"))
    // ... other dependencies
}
```

## Design System Integration

All components in this module use the CDC theme system from the `:core` module:
- Colors: `CdcTheme.color`
- Typography: `CdcTheme.typography`

This ensures consistency across the entire application.

## Example

See `app/src/main/java/com/crypto/exchange/androidnativetakehomeassignment/ui/compose/SelectedHobbiesScreen.kt` for a real-world example of using these button components.

