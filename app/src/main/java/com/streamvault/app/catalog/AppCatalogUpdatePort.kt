package com.streamvault.app.catalog

import android.content.Context
import com.streamvault.app.R
import com.streamvault.domain.model.Result
import com.streamvault.feature.catalog.api.CatalogAppUpdatePort
import com.streamvault.feature.catalog.api.CatalogUpdateNotice
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppCatalogUpdatePort internal constructor(
    override val notice: Flow<CatalogUpdateNotice?>,
    private val install: suspend (String?) -> Result<Unit>,
) : CatalogAppUpdatePort {
    @Inject
    constructor(
        @ApplicationContext context: Context,
    ) : this(
        notice = flowOf(null),
        install = { Result.error(context.getString(R.string.update_error_download_unavailable)) },
    )

    override suspend fun installDownloadedUpdate(expectedSha256: String?): Result<Unit> =
        install(expectedSha256)

}
