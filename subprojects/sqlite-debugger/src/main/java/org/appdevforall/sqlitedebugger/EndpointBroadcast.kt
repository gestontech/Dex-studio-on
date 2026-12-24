package org.appdevforall.sqlitedebugger

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.util.Log

/** Tells Dex studio which port and token this process's server uses (ADFA-7137). */
internal object EndpointBroadcast {
	private const val TAG = "SqliteDebugger"

	// ACTION, EXTRA_TOKEN, EXTRA_PORT and EXTRA_SENDER repeat the constants of the same names in Dex
	// studio's DebuggerEndpointValidation (:app), which this library cannot depend on. EndpointBroadcastTest here
	// and DebuggerEndpointContractTest there pin the same values.
	const val ACTION = "org.appdevforall.codeonthego.SQLITE_DEBUGGER_ENDPOINT"
	const val DEXSTUDIO_PACKAGE = "org.appdevforall.codeonthego"
	const val EXTRA_TOKEN = "token"
	const val EXTRA_PORT = "port"
	const val EXTRA_SENDER = "sender"

	// Dex studio sends this when it pairs the app; its DebuggerEndpointAnnounce (:app) repeats the value, and
	// the same two tests pin it.
	const val ANNOUNCE_ACTION = "org.appdevforall.sqlitedebugger.ANNOUNCE"
	private const val IDENTITY_ACTION = "org.appdevforall.sqlitedebugger.IDENTITY"

	/**
	 * Sends the endpoint now, and again each time Dex studio asks with [ANNOUNCE_ACTION]. Dex studio drops
	 * a report from an app it has not paired, so an app already running when it pairs would otherwise stay unknown
	 * to it until the process restarts. Listens first, so a request that arrives before the first send is not lost.
	 */
	fun sendAndListen(
		context: Context,
		token: String,
		port: Int,
	) {
		listen(context, token, port)
		send(context, token, port)
	}

	/**
	 * Registered at run time, not in the manifest, so it lives as long as this process's server and a request never
	 * starts the app. Exported, because Dex studio is another app, and not authenticated (ADFA-7131 D8): the
	 * reply goes only to Dex studio, so a request from any other app learns nothing. Never throws.
	 */
	private fun listen(
		context: Context,
		token: String,
		port: Int,
	) {
		try {
			val receiver =
				object : BroadcastReceiver() {
					override fun onReceive(
						context: Context,
						intent: Intent,
					) {
						if (intent.action == ANNOUNCE_ACTION) send(context, token, port)
					}
				}
			val filter = IntentFilter(ANNOUNCE_ACTION)
			if (Build.VERSION.SDK_INT >= 33) {
				context.registerReceiver(receiver, filter, Context.RECEIVER_EXPORTED)
			} else {
				context.registerReceiver(receiver, filter)
			}
		} catch (e: Exception) {
			Log.w(TAG, "could not listen for Dex studio's requests to send the endpoint again", e)
		}
	}

	/** Never throws: the app must run whether or not Dex studio is there to hear this. */
	fun send(
		context: Context,
		token: String,
		port: Int,
	) {
		try {
			// Dex studio reads creatorPackage, which the framework sets and no other app can forge.
			// The wrapped intent is explicit and never sent; nothing handles its action.
			val flags = if (Build.VERSION.SDK_INT >= 23) PendingIntent.FLAG_IMMUTABLE else 0
			val sender =
				PendingIntent.getBroadcast(
					context,
					0,
					Intent(IDENTITY_ACTION).setPackage(context.packageName),
					flags,
				)
			val intent =
				Intent(ACTION)
					.setPackage(DEXSTUDIO_PACKAGE)
					.addFlags(Intent.FLAG_INCLUDE_STOPPED_PACKAGES or Intent.FLAG_RECEIVER_FOREGROUND)
					.putExtra(EXTRA_TOKEN, token)
					.putExtra(EXTRA_PORT, port)
					.putExtra(EXTRA_SENDER, sender)
			context.sendBroadcast(intent)
		} catch (e: Exception) {
			Log.w(TAG, "could not send the endpoint to Dex studio", e)
		}
	}
}
