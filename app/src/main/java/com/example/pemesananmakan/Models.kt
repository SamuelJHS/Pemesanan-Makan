package com.example.pemesananmakan

import com.google.gson.annotations.SerializedName

data class MakananDto(
    @SerializedName("kode_makanan") val kodeMakanan: String,
    @SerializedName("nama_makanan") val namaMakanan: String,
    @SerializedName("harga_rupiah") val hargaRupiah: Long,
    @SerializedName("aktif") val aktif: Any? = true
) {
    fun isAktif(): Boolean = when (aktif) {
        is Boolean -> aktif
        is Number -> aktif.toInt() == 1
        is String -> aktif == "1" || aktif.equals("true", ignoreCase = true)
        else -> true
    }
}

data class MenuApiResponse(
    @SerializedName("data") val data: List<MakananDto>? = emptyList(),
    @SerializedName("pesan") val pesan: String? = null
)

data class ItemPesananInput(
    @SerializedName("kode_makanan") val kodeMakanan: String,
    @SerializedName("jumlah_porsi") val jumlahPorsi: Int
)

data class BuatPesananBody(
    @SerializedName("nomor_meja") val nomorMeja: Int,
    @SerializedName("items") val items: List<ItemPesananInput>
)

data class ItemPesananDetail(
    @SerializedName("kode_makanan") val kodeMakanan: String,
    @SerializedName("nama_makanan") val namaMakanan: String,
    @SerializedName("harga_satuan_rupiah") val hargaSatuanRupiah: Long,
    @SerializedName("jumlah_porsi") val jumlahPorsi: Int,
    @SerializedName("subtotal_rupiah") val subtotalRupiah: Long? = null
) {
    fun subtotal(): Long = subtotalRupiah ?: (hargaSatuanRupiah * jumlahPorsi)
}

data class PesananDto(
    @SerializedName("id") val id: Long,
    @SerializedName("nomor_meja") val nomorMeja: Int? = null,
    @SerializedName("status") val status: String,
    @SerializedName("total_rupiah") val totalRupiah: Long? = null,
    @SerializedName("dibuat_pada") val dibuatPada: String? = null,
    @SerializedName("items") val items: List<ItemPesananDetail>? = null
) {
    fun total(): Long = totalRupiah ?: items?.sumOf { it.subtotal() } ?: 0L
}

data class PesananSingleApiResponse(
    @SerializedName("data") val data: PesananDto? = null,
    @SerializedName("pesan") val pesan: String? = null
)

data class PesananListApiResponse(
    @SerializedName("data") val data: List<PesananDto>? = emptyList(),
    @SerializedName("sebelum_berikutnya") val sebelumBerikutnya: Long? = null,
    @SerializedName("pesan") val pesan: String? = null
)

data class UbahStatusBody(
    @SerializedName("status") val status: String
)

data class ApiErrorBody(
    @SerializedName("pesan") val pesan: String? = null,
    @SerializedName("message") val message: String? = null
)

data class StatistikRekap(
    val tanggal: String,
    val totalPesanan: Int,
    val baru: Int,
    val diproses: Int,
    val selesai: Int,
    val dibatalkan: Int,
    val pendapatanSelesai: Long
)