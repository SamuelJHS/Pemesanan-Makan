package com.example.pemesananmakan

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import kotlinx.coroutines.launch
import retrofit2.Response
import java.text.NumberFormat
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.util.UUID

class OrderViewModel : ViewModel() {

    private val api = RestoranNetwork.service
    private val gson = Gson()
    private val wibZone = ZoneId.of("Asia/Jakarta")

    // Menu
    var daftarMenu by mutableStateOf<List<MakananDto>>(emptyList())
        private set
    var loadingMenu by mutableStateOf(false)
        private set
    var errorMenu by mutableStateOf<String?>(null)
        private set

    // Pesanan baru
    var nomorMeja by mutableStateOf("")
    var keranjang by mutableStateOf<Map<String, Int>>(emptyMap())
        private set
    var mengirimPesanan by mutableStateOf(false)
        private set
    var errorPesanan by mutableStateOf<String?>(null)
        private set
    var pesananSukses by mutableStateOf<PesananDto?>(null)
        private set
    var bisaRetry by mutableStateOf(false)
        private set

    private var lastKey: String? = null
    private var lastBody: BuatPesananBody? = null

    // Riwayat
    var daftarRiwayat by mutableStateOf<List<PesananDto>>(emptyList())
        private set
    var sebelumBerikutnya by mutableStateOf<Long?>(null)
        private set
    var loadingRiwayat by mutableStateOf(false)
        private set
    var loadingMoreRiwayat by mutableStateOf(false)
        private set
    var errorRiwayat by mutableStateOf<String?>(null)
        private set

    // Detail & Status
    var detailPesanan by mutableStateOf<PesananDto?>(null)
        private set
    var loadingDetail by mutableStateOf(false)
        private set
    var updatingStatus by mutableStateOf(false)
        private set
    var errorDetail by mutableStateOf<String?>(null)
        private set

    // Statistik
    var tanggalStatistik by mutableStateOf(
        LocalDate.now(wibZone).format(DateTimeFormatter.ISO_LOCAL_DATE)
    )
    var statistik by mutableStateOf<StatistikRekap?>(null)
        private set
    var loadingStatistik by mutableStateOf(false)
        private set
    var errorStatistik by mutableStateOf<String?>(null)
        private set

    init {
        muatMenu()
        muatRiwayatAwal()
    }

    fun muatMenu() {
        if (loadingMenu) return
        viewModelScope.launch {
            loadingMenu = true
            errorMenu = null
            try {
                val res = api.getMenu()
                if (res.isSuccessful) {
                    daftarMenu = res.body()?.data.orEmpty().filter { it.isAktif() }
                } else {
                    errorMenu = bacaError(res)
                }
            } catch (e: Exception) {
                errorMenu = "Gagal konek ke server: ${e.localizedMessage ?: "Periksa internet"}"
            } finally {
                loadingMenu = false
            }
        }
    }

    fun ubahPorsi(kode: String, delta: Int) {
        val next = ((keranjang[kode] ?: 0) + delta).coerceIn(0, 999)
        keranjang = if (next == 0) keranjang - kode else keranjang + (kode to next)
    }

    fun kirimPesanan() {
        if (mengirimPesanan) return
        val meja = nomorMeja.trim().toIntOrNull()
        if (meja == null || meja !in 1..999) {
            errorPesanan = "Nomor meja harus angka 1 - 999."
            return
        }
        val items = keranjang.filterValues { it > 0 }
            .map { ItemPesananInput(kodeMakanan = it.key, jumlahPorsi = it.value) }
        if (items.isEmpty() || items.size > 50) {
            errorPesanan = "Pilih minimal 1 dan maksimal 50 jenis makanan."
            return
        }

        val key = UUID.randomUUID().toString()
        val body = BuatPesananBody(nomorMeja = meja, items = items)
        lastKey = key
        lastBody = body
        eksekusiKirim(key, body)
    }

    fun retryPesanan() {
        val key = lastKey ?: return
        val body = lastBody ?: return
        eksekusiKirim(key, body)
    }

    private fun eksekusiKirim(key: String, body: BuatPesananBody) {
        viewModelScope.launch {
            mengirimPesanan = true
            errorPesanan = null
            bisaRetry = false
            try {
                val res = api.buatPesanan(idempotencyKey = key, body = body)
                if (res.isSuccessful && res.body()?.data != null) {
                    pesananSukses = res.body()?.data
                    nomorMeja = ""
                    keranjang = emptyMap()
                    lastKey = null
                    lastBody = null
                    muatRiwayatAwal()
                } else {
                    errorPesanan = bacaError(res)
                    bisaRetry = res.code() >= 500
                }
            } catch (e: Exception) {
                errorPesanan = "Koneksi putus saat kirim pesanan. Klik Kirim Ulang (kunci sama)."
                bisaRetry = true
            } finally {
                mengirimPesanan = false
            }
        }
    }

    fun muatRiwayatAwal() {
        if (loadingRiwayat) return
        viewModelScope.launch {
            loadingRiwayat = true
            errorRiwayat = null
            try {
                val res = api.getDaftarPesanan()
                if (res.isSuccessful) {
                    val body = res.body()
                    daftarRiwayat = body?.data.orEmpty().distinctBy { it.id }
                    sebelumBerikutnya = body?.sebelumBerikutnya
                } else {
                    errorRiwayat = bacaError(res)
                }
            } catch (e: Exception) {
                errorRiwayat = "Gagal memuat riwayat: ${e.localizedMessage}"
            } finally {
                loadingRiwayat = false
            }
        }
    }

    fun muatRiwayatBerikutnya() {
        val cursor = sebelumBerikutnya ?: return
        if (loadingMoreRiwayat || loadingRiwayat) return
        viewModelScope.launch {
            loadingMoreRiwayat = true
            errorRiwayat = null
            try {
                val res = api.getDaftarPesanan(sebelum = cursor)
                if (res.isSuccessful) {
                    val body = res.body()
                    daftarRiwayat = (daftarRiwayat + body?.data.orEmpty()).distinctBy { it.id }
                    sebelumBerikutnya = body?.sebelumBerikutnya
                } else {
                    errorRiwayat = bacaError(res)
                }
            } catch (e: Exception) {
                errorRiwayat = "Gagal memuat halaman berikutnya: ${e.localizedMessage}"
            } finally {
                loadingMoreRiwayat = false
            }
        }
    }

    fun bukaDetail(id: Long) {
        viewModelScope.launch {
            loadingDetail = true
            errorDetail = null
            detailPesanan = null
            try {
                val res = api.getDetailPesanan(id)
                if (res.isSuccessful && res.body()?.data != null) {
                    detailPesanan = res.body()?.data
                } else {
                    errorDetail = bacaError(res)
                }
            } catch (e: Exception) {
                errorDetail = "Gagal memuat detail: ${e.localizedMessage}"
            } finally {
                loadingDetail = false
            }
        }
    }

    fun tutupDetail() {
        detailPesanan = null
        errorDetail = null
    }

    fun ubahStatus(id: Long, statusBaru: String) {
        if (updatingStatus) return
        viewModelScope.launch {
            updatingStatus = true
            errorDetail = null
            try {
                val res = api.ubahStatusPesanan(id, UbahStatusBody(statusBaru))
                if (res.isSuccessful) {
                    bukaDetail(id)
                    muatRiwayatAwal()
                } else {
                    errorDetail = bacaError(res)
                }
            } catch (e: Exception) {
                errorDetail = "Gagal ubah status: ${e.localizedMessage}"
            } finally {
                updatingStatus = false
            }
        }
    }

    fun hitungStatistik() {
        val tgl = tanggalStatistik.trim()
        if (!Regex("""^\d{4}-\d{2}-\d{2}$""").matches(tgl)) {
            errorStatistik = "Format tanggal harus YYYY-MM-DD."
            return
        }
        if (loadingStatistik) return
        viewModelScope.launch {
            loadingStatistik = true
            errorStatistik = null
            try {
                val mapPesanan = mutableMapOf<Long, PesananDto>()
                var cursor: Long? = null
                var selesaiLoop = false
                while (!selesaiLoop) {
                    val res = api.getDaftarPesanan(sebelum = cursor, tanggalAwal = tgl, tanggalAkhir = tgl)
                    if (!res.isSuccessful) {
                        errorStatistik = bacaError(res)
                        return@launch
                    }
                    val body = res.body()
                    body?.data.orEmpty().forEach { mapPesanan[it.id] = it }
                    val next = body?.sebelumBerikutnya
                    if (next == null || next == cursor) selesaiLoop = true else cursor = next
                }
                val list = mapPesanan.values.toList()
                statistik = StatistikRekap(
                    tanggal = tgl,
                    totalPesanan = list.size,
                    baru = list.count { it.status == "baru" },
                    diproses = list.count { it.status == "diproses" },
                    selesai = list.count { it.status == "selesai" },
                    dibatalkan = list.count { it.status == "dibatalkan" },
                    pendapatanSelesai = list.filter { it.status == "selesai" }.sumOf { it.total() }
                )
            } catch (e: Exception) {
                errorStatistik = "Gagal hitung statistik: ${e.localizedMessage}"
            } finally {
                loadingStatistik = false
            }
        }
    }

    private fun <T> bacaError(res: Response<T>): String {
        val raw = res.errorBody()?.string().orEmpty()
        val msg = runCatching {
            val err = gson.fromJson(raw, ApiErrorBody::class.java)
            err.pesan ?: err.message
        }.getOrNull()
        return if (!msg.isNullOrBlank()) "HTTP ${res.code()}: $msg" else "HTTP ${res.code()} dari server"
    }
}

fun formatIdr(nominal: Long): String {
    val nf = NumberFormat.getNumberInstance(Locale("id", "ID"))
    return "Rp${nf.format(nominal)}"
}