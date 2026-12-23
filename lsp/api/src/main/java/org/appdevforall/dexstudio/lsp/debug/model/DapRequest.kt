package org.appdevforall.dexstudio.lsp.debug.model

import org.appdevforall.dexstudio.lsp.debug.RemoteClient

/**
 * Base interface for all Debug Adapter Protocol (DAP) requests.
 *
 * @author Akash Yadav
 */
interface DapRequest {
	/**
	 * The remote client to use for this request.
	 */
	val remoteClient: RemoteClient
}
