package com.crypto.exchange.androidnativetakehomeassignment.core.model

import android.os.Parcelable
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.RawValue

/**
 * This is a wrapper for a string resource where the view doesn't know whether the string is:
 * 1) From an API response (Text)
 * 2) From a Res ID (Res)
 * 3) From a Res ID with arguments (Res)
 * 4) From a localization key string that needs to be resolved (ResKey)
 * The existence of this wrapper is to help avoid using Context inside ViewModels, so that we can let
 * the View pass in Context to a StringResource to resolve the final text being displayed, instead of
 * ViewModel resolving the final text and pass to the View.
 */
@Immutable
sealed class StringResource : Parcelable {
    /**
     * Resolve string resource in Composable context
     */
    @Composable
    @ReadOnlyComposable
    abstract fun resolveCompose(): String

    @Immutable
    @Parcelize
    class Text(val text: CharSequence?) : StringResource() {
        @Composable
        @ReadOnlyComposable
        override fun resolveCompose(): String {
            return text?.toString() ?: ""
        }

        override fun equals(other: Any?): Boolean {
            return other is Text && other.text == text
        }

        override fun hashCode(): Int {
            return text?.hashCode() ?: 0
        }

        override fun toString(): String {
            return text?.toString() ?: ""
        }
    }

    @Immutable
    @Parcelize
    class Res(@StringRes val resId: Int?, vararg val formatArgs: @RawValue Any?) : StringResource() {
        @Composable
        @ReadOnlyComposable
        override fun resolveCompose(): String {
            return when {
                resId == null -> ""
                formatArgs.isEmpty() -> {
                    stringResource(resId)
                }
                else -> {
                    stringResource(resId, *(formatArgs as Array<out Any>))
                }
            }
        }

        override fun equals(other: Any?): Boolean {
            if (other !is Res) return false
            return other.resId == resId && other.formatArgs.contentEquals(formatArgs)
        }

        override fun hashCode(): Int {
            var result = resId ?: 0
            result = 31 * result + formatArgs.contentHashCode()
            return result
        }

        override fun toString(): String {
            return "${this.resId}:args: [${formatArgs.joinToString(",")}]"
        }
    }

    @Immutable
    @Parcelize
    class ResString(val localisationKey: String?, vararg val formatArgs: @RawValue Any?) : StringResource() {
        @Composable
        @ReadOnlyComposable
        override fun resolveCompose(): String {
            if (localisationKey.isNullOrBlank()) return ""
            
            val context = LocalContext.current
            val resId = context.resources.getIdentifier(
                localisationKey,
                "string",
                context.packageName
            )
            
            return when {
                resId == 0 -> {
                    // Resource not found, return the key as fallback
                    localisationKey
                }
                formatArgs.isEmpty() -> {
                    stringResource(resId)
                }
                else -> {
                    stringResource(resId, *(formatArgs as Array<out Any>))
                }
            }
        }

        override fun equals(other: Any?): Boolean {
            if (other !is ResString) return false
            return other.localisationKey == localisationKey && other.formatArgs.contentEquals(formatArgs)
        }

        override fun hashCode(): Int {
            var result = localisationKey?.hashCode() ?: 0
            result = 31 * result + formatArgs.contentHashCode()
            return result
        }

        override fun toString(): String {
            return "${this.localisationKey}:args: [${formatArgs.joinToString(",")}]"
        }
    }
}

fun StringResource?.isNullOrBlank(): Boolean {
    return when {
        this == null -> true
        this is StringResource.Text -> this.text.isNullOrBlank()
        else -> false
    }
}

