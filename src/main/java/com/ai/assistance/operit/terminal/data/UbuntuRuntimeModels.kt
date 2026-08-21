package com.ai.assistance.operit.terminal.data

const val UBUNTU_STOPPED_ERROR = "Ubuntu is stopped. Call ubuntu.start first."

enum class UbuntuRuntimePhase {
    STOPPED,
    STARTING,
    RUNNING,
    STOPPING,
    ERROR
}

data class UbuntuRuntimeState(
    val phase: UbuntuRuntimePhase = UbuntuRuntimePhase.STOPPED,
    val detail: String = "Ubuntu is stopped.",
    val error: String? = null
)
