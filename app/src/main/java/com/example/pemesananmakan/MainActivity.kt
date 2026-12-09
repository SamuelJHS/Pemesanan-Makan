package com.example.pemesananmakan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pemesananmakan.ui.theme.PemesananMakanTheme
import fi.iki.elonen.NanoHTTPD

class MainActivity : ComponentActivity() {

    private var webServer: LocalRestoranServer? = null
    private var serverUrlInfo: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PemesananMakanTheme {
                val vm: OrderViewModel = viewModel()

                if (webServer == null) {
                    val ip = LocalRestoranServer.getLocalIpAddress()
                    val port = 8080
                    serverUrlInfo = "http://$ip:$port"
                    webServer = LocalRestoranServer(
                        port = port,
                        getMenuProvider = { vm.daftarMenu },
                        getRiwayatProvider = { vm.daftarRiwayat }
                    ).apply {
                        start(NanoHTTPD.SOCKET_READ_TIMEOUT, false)
                    }
                }

                Column {
                    LocalServerBanner(url = serverUrlInfo)
                    RestoranAppRoot(vm = vm)
                }
            }
        }
    }

    override fun onDestroy() {
        webServer?.stop()
        webServer = null
        super.onDestroy()
    }
}

@Composable
private fun LocalServerBanner(url: String) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)) {
            Text(
                text = "Local Server aktif: $url (/menu, /pesanan)",
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}