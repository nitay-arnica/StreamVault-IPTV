package com.streamvault.app.settings

import android.content.Context
import com.streamvault.app.R
import com.streamvault.app.update.isRemoteVersionNewer as isRemoteVersionNewerForCurrentBuild
import com.streamvault.domain.model.Result
import com.streamvault.feature.settings.api.SettingsAppUpdatePort
import com.streamvault.feature.settings.api.SettingsReleaseInfo
import com.streamvault.feature.settings.api.SettingsUpdateDownloadState
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppSettingsUpdateAdapter @Inject constructor(
    @param:ApplicationContext private val context: Context,
) : SettingsAppUpdatePort {
    override val downloadState: StateFlow<SettingsUpdateDownloadState> =
        MutableStateFlow(SettingsUpdateDownloadState())

    override fun shouldAutoCheckForUpdates(
        lastSuccessfulCheckAt: Long?,
        lastFailedCheckAt: Long?,
    ): Boolean = false

    override fun isRemoteVersionNewer(
        remoteVersionCode: Int?,
        remoteVersionName: String,
        remotePublishedAt: String?,
    ): Boolean = isRemoteVersionNewerForCurrentBuild(remoteVersionCode, remoteVersionName, remotePublishedAt)

    override suspend fun fetchLatestRelease(): Result<SettingsReleaseInfo> = disabled()

    override suspend fun refreshDownloadState(): SettingsUpdateDownloadState =
        SettingsUpdateDownloadState()

    override suspend fun startDownload(release: SettingsReleaseInfo): Result<Unit> = disabled()

    override suspend fun installDownloadedUpdate(expectedSha256: String?): Result<Unit> = disabled()

    private fun <T> disabled(): Result<T> =
        Result.error(context.getString(R.string.update_error_download_unavailable))
}
