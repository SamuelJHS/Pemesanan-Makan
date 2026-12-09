package com.example.pemesananmakan

import android.app.DatePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestoranAppRoot(vm: OrderViewModel) {
    var tab by remember { mutableIntStateOf(0) }
    val judulTab = listOf("Menu", "Pesan", "Riwayat", "Statistik")

    if (vm.detailPesanan != null || vm.loadingDetail || vm.errorDetail != null) {
        DetailScreen(vm = vm)
        return
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Restoran — ${judulTab[tab]}") }) },
        bottomBar = {
            NavigationBar {
                judulTab.forEachIndexed { idx, label ->
                    NavigationBarItem(
                        selected = tab == idx,
                        onClick = { tab = idx },
                        label = { Text(label) },
                        icon = { Text("${idx + 1}", fontWeight = FontWeight.Bold) }
                    )
                }
            }
        }
    ) { pad ->
        Box(Modifier.padding(pad).fillMaxSize()) {
            when (tab) {
                0 -> MenuTabScreen(vm)
                1 -> PesanTabScreen(vm)
                2 -> RiwayatTabScreen(vm)
                3 -> StatistikTabScreen(vm)
            }
        }
    }
}

@Composable
private fun MenuTabScreen(vm: OrderViewModel) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Menu Makanan", style = MaterialTheme.typography.titleMedium)
            OutlinedButton(onClick = { vm.muatMenu() }, enabled = !vm.loadingMenu) {
                Text("Muat Ulang")
            }
        }
        Spacer(Modifier.height(8.dp))

        vm.errorMenu?.let {
            Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 8.dp))
        }

        if (vm.loadingMenu && vm.daftarMenu.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            return
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(vm.daftarMenu, key = { it.kodeMakanan }) { menu ->
                Card(Modifier.fillMaxWidth()) {
                    Row(
                        Modifier.padding(14.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(menu.kodeMakanan, style = MaterialTheme.typography.labelSmall)
                            Text(menu.namaMakanan, fontWeight = FontWeight.SemiBold)
                        }
                        Text(formatIdr(menu.hargaRupiah), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}

@Composable
private fun PesanTabScreen(vm: OrderViewModel) {
    val estimasi = vm.keranjang.entries.sumOf { (kode, porsi) ->
        (vm.daftarMenu.find { it.kodeMakanan == kode }?.hargaRupiah ?: 0L) * porsi
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = vm.nomorMeja,
            onValueChange = { vm.nomorMeja = it.filter { c -> c.isDigit() } },
            label = { Text("Nomor Meja (1 - 999)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        vm.pesananSukses?.let { sukses ->
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text("Pesanan #${sukses.id} terkirim! Status: ${sukses.status}", fontWeight = FontWeight.Bold)
                    Text("Total: ${formatIdr(sukses.total())}")
                }
            }
        }

        vm.errorPesanan?.let { err ->
            Column(Modifier.padding(bottom = 8.dp)) {
                Text(err, color = MaterialTheme.colorScheme.error)
                if (vm.bisaRetry) {
                    Button(onClick = { vm.retryPesanan() }, enabled = !vm.mengirimPesanan) {
                        Text("Kirim Ulang (Idempotency-Key Sama)")
                    }
                }
            }
        }

        Text("Estimasi: ${formatIdr(estimasi)}", fontWeight = FontWeight.Medium, modifier = Modifier.padding(vertical = 4.dp))

        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            items(vm.daftarMenu, key = { it.kodeMakanan }) { menu ->
                val porsi = vm.keranjang[menu.kodeMakanan] ?: 0
                Card(Modifier.fillMaxWidth()) {
                    Row(
                        Modifier.padding(10.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text("${menu.namaMakanan} (${menu.kodeMakanan})", fontWeight = FontWeight.Medium)
                            Text(formatIdr(menu.hargaRupiah), style = MaterialTheme.typography.bodySmall)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            OutlinedButton(
                                onClick = { vm.ubahPorsi(menu.kodeMakanan, -1) },
                                enabled = porsi > 0 && !vm.mengirimPesanan,
                                contentPadding = PaddingValues(horizontal = 10.dp)
                            ) { Text("-") }
                            Text("$porsi", Modifier.padding(horizontal = 10.dp), fontWeight = FontWeight.Bold)
                            OutlinedButton(
                                onClick = { vm.ubahPorsi(menu.kodeMakanan, 1) },
                                enabled = porsi < 999 && !vm.mengirimPesanan,
                                contentPadding = PaddingValues(horizontal = 10.dp)
                            ) { Text("+") }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        Button(
            onClick = { vm.kirimPesanan() },
            enabled = !vm.mengirimPesanan && vm.keranjang.isNotEmpty(),
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Text(if (vm.mengirimPesanan) "Mengirim..." else "Kirim Pesanan")
        }
    }
}

@Composable
private fun RiwayatTabScreen(vm: OrderViewModel) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Riwayat (${vm.daftarRiwayat.size})", style = MaterialTheme.typography.titleMedium)
            OutlinedButton(onClick = { vm.muatRiwayatAwal() }, enabled = !vm.loadingRiwayat) {
                Text("Refresh")
            }
        }
        Spacer(Modifier.height(8.dp))

        vm.errorRiwayat?.let {
            Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 8.dp))
        }

        if (vm.loadingRiwayat && vm.daftarRiwayat.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            return
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(vm.daftarRiwayat, key = { it.id }) { p ->
                Card(Modifier.fillMaxWidth().clickable { vm.bukaDetail(p.id) }) {
                    Row(
                        Modifier.padding(14.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("#${p.id} · Meja ${p.nomorMeja ?: "-"}", fontWeight = FontWeight.Bold)
                            Text("Status: ${p.status}", style = MaterialTheme.typography.bodySmall)
                            p.dibuatPada?.let { Text(it, style = MaterialTheme.typography.labelSmall) }
                        }
                        Text(formatIdr(p.total()), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
            if (vm.sebelumBerikutnya != null) {
                item {
                    Button(
                        onClick = { vm.muatRiwayatBerikutnya() },
                        enabled = !vm.loadingMoreRiwayat,
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                    ) {
                        Text(if (vm.loadingMoreRiwayat) "Memuat..." else "Muat Lebih Banyak")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DetailScreen(vm: OrderViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Pesanan") },
                navigationIcon = { TextButton(onClick = { vm.tutupDetail() }) { Text("< Kembali") } }
            )
        }
    ) { pad ->
        Column(Modifier.padding(pad).fillMaxSize().padding(16.dp)) {
            if (vm.loadingDetail) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
                return@Column
            }
            vm.errorDetail?.let {
                Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 8.dp))
            }
            val p = vm.detailPesanan ?: return@Column

            Text("Pesanan #${p.id}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Meja: ${p.nomorMeja ?: "-"} · Status: ${p.status}")
            p.dibuatPada?.let { Text("Waktu: $it", style = MaterialTheme.typography.bodySmall) }
            Spacer(Modifier.height(10.dp))

            LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                items(p.items.orEmpty()) { item ->
                    Card(Modifier.fillMaxWidth()) {
                        Row(Modifier.padding(12.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column(Modifier.weight(1f)) {
                                Text("${item.namaMakanan} (${item.kodeMakanan})", fontWeight = FontWeight.Medium)
                                Text("${item.jumlahPorsi} x ${formatIdr(item.hargaSatuanRupiah)}")
                            }
                            Text(formatIdr(item.subtotal()), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Text("Total: ${formatIdr(p.total())}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))

            when (p.status) {
                "baru" -> Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = { vm.ubahStatus(p.id, "diproses") },
                        enabled = !vm.updatingStatus,
                        modifier = Modifier.weight(1f)
                    ) { Text("Proses") }
                    OutlinedButton(
                        onClick = { vm.ubahStatus(p.id, "dibatalkan") },
                        enabled = !vm.updatingStatus,
                        modifier = Modifier.weight(1f)
                    ) { Text("Batalkan") }
                }
                "diproses" -> Button(
                    onClick = { vm.ubahStatus(p.id, "selesai") },
                    enabled = !vm.updatingStatus,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Selesaikan Pesanan") }
            }
        }
    }
}

@Composable
private fun StatistikTabScreen(vm: OrderViewModel) {
    val ctx = LocalContext.current

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Statistik Harian (WIB)", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = vm.tanggalStatistik,
                onValueChange = { vm.tanggalStatistik = it },
                label = { Text("YYYY-MM-DD") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            OutlinedButton(onClick = {
                val initDate = runCatching { LocalDate.parse(vm.tanggalStatistik) }.getOrDefault(LocalDate.now())
                DatePickerDialog(
                    ctx,
                    { _, y, m, d -> vm.tanggalStatistik = String.format("%04d-%02d-%02d", y, m + 1, d) },
                    initDate.year,
                    initDate.monthValue - 1,
                    initDate.dayOfMonth
                ).show()
            }) { Text("Pilih") }
        }

        Spacer(Modifier.height(8.dp))
        Button(onClick = { vm.hitungStatistik() }, enabled = !vm.loadingStatistik, modifier = Modifier.fillMaxWidth()) {
            Text(if (vm.loadingStatistik) "Menghitung..." else "Tampilkan")
        }

        Spacer(Modifier.height(10.dp))
        vm.errorStatistik?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        vm.statistik?.let { s ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Tanggal: ${s.tanggal}", fontWeight = FontWeight.Bold)
                    Text("Total Pesanan: ${s.totalPesanan}")
                    Text("Baru: ${s.baru} | Diproses: ${s.diproses} | Selesai: ${s.selesai} | Dibatalkan: ${s.dibatalkan}")
                    HorizontalDivider(Modifier.padding(vertical = 4.dp))
                    Text("Pendapatan (Selesai): ${formatIdr(s.pendapatanSelesai)}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}