package com.streamvault.app.settings

import com.google.common.truth.Truth.assertThat
import com.streamvault.domain.model.Result
import kotlinx.coroutines.test.runTest
import org.robolectric.RuntimeEnvironment
import org.junit.Test

class AppSettingsUpdateAdapterTest {

    @Test
    fun `all self-update operations stay disabled`() = runTest {
        val adapter = AppSettingsUpdateAdapter(RuntimeEnvironment.getApplication())

        assertThat(adapter.shouldAutoCheckForUpdates(null, null)).isFalse()
        assertThat(adapter.fetchLatestRelease()).isInstanceOf(Result.Error::class.java)
        assertThat(adapter.startDownload(fakeRelease())).isInstanceOf(Result.Error::class.java)
        assertThat(adapter.installDownloadedUpdate(null)).isInstanceOf(Result.Error::class.java)
        assertThat(adapter.downloadState.value.downloadId).isNull()
    }

    private fun fakeRelease() = com.streamvault.feature.settings.api.SettingsReleaseInfo(
        versionName = "999.0.0",
        versionCode = Int.MAX_VALUE,
        releaseUrl = "https://example.test/release",
        downloadUrl = "https://example.test/update.apk",
        downloadSha256 = null,
        releaseNotes = "",
        publishedAt = null,
    )
}
