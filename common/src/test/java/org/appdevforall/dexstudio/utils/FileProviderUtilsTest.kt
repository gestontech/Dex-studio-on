package org.appdevforall.dexstudio.utils

import android.content.Context
import com.google.common.truth.Truth.assertThat
import io.mockk.every
import io.mockk.mockk
import org.junit.Test

/** Every `content://` Uri this app mints or checks must agree on the same FileProvider authority string. */
class FileProviderUtilsTest {
	@Test
	fun `fileProviderAuthorityFor appends the fixed suffix to the package name`() {
		assertThat(fileProviderAuthorityFor("org.appdevforall.dexstudio"))
			.isEqualTo("org.appdevforall.dexstudio.providers.fileprovider")
	}

	@Test
	fun `fileProviderAuthorityFor is stable across different package names`() {
		assertThat(fileProviderAuthorityFor("com.example.other"))
			.isEqualTo("com.example.other.providers.fileprovider")
	}

	@Test
	fun `Context fileProviderAuthority delegates to the context's package name`() {
		val context = mockk<Context>()
		every { context.packageName } returns "org.appdevforall.dexstudio"

		assertThat(context.fileProviderAuthority())
			.isEqualTo(fileProviderAuthorityFor("org.appdevforall.dexstudio"))
	}
}
