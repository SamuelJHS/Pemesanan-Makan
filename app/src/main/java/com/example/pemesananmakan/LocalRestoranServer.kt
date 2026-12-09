package com.example.pemesananmakan

import com.google.gson.Gson
import fi.iki.elonen.NanoHTTPD
import java.net.Inet4Address
import java.net.NetworkInterface

class LocalRestoranServer(
    port: Int = 8080,
    private val getMenuProvider: () -> List<MakananDto>,
    private val getRiwayatProvider: () -> List<PesananDto>
) : NanoHTTPD(port) {

    private val gson = Gson()

    override fun serve(session: IHTTPSession): Response {
        val uri = session.uri
        val method = session.method

        return when {
            method == Method.GET && uri == "/" -> {
                val info = mapOf(
                    "status" to "aktif",
                    "aplikasi" to "Pemesanan-Makan Local Web Server",
                    "endpoint" to listOf("GET /", "GET /menu", "GET /pesanan")
                )
                jsonResponse(Response.Status.OK, gson.toJson(info))
            }

            method == Method.GET && uri == "/menu" -> {
                jsonResponse(Response.Status.OK, gson.toJson(mapOf("data" to getMenuProvider())))
            }

            method == Method.GET && uri == "/pesanan" -> {
                jsonResponse(Response.Status.OK, gson.toJson(mapOf("data" to getRiwayatProvider())))
            }

            else -> {
                jsonResponse(
                    Response.Status.NOT_FOUND,
                    gson.toJson(mapOf("pesan" to "Endpoint tidak ditemukan: $method $uri"))
                )
            }
        }
    }

    private fun jsonResponse(status: Response.Status, jsonBody: String): Response {
        return newFixedLengthResponse(status, "application/json; charset=utf-8", jsonBody)
    }

    companion object {
        fun getLocalIpAddress(): String {
            return runCatching {
                NetworkInterface.getNetworkInterfaces().toList()
                    .flatMap { it.inetAddresses.toList() }
                    .firstOrNull { !it.isLoopbackAddress && it is Inet4Address }
                    ?.hostAddress
            }.getOrNull() ?: "127.0.0.1"
        }
    }
}