package com.example.pemesananmakan

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

interface RestoranApiService {

    @GET("menu.php")
    suspend fun getMenu(): Response<MenuApiResponse>

    @POST("pesanan.php")
    suspend fun buatPesanan(
        @Header("Idempotency-Key") idempotencyKey: String,
        @Body body: BuatPesananBody
    ): Response<PesananSingleApiResponse>

    @GET("pesanan.php")
    suspend fun getDaftarPesanan(
        @Query("sebelum") sebelum: Long? = null,
        @Query("tanggal_awal") tanggalAwal: String? = null,
        @Query("tanggal_akhir") tanggalAkhir: String? = null
    ): Response<PesananListApiResponse>

    @GET("pesanan.php")
    suspend fun getDetailPesanan(
        @Query("id") id: Long
    ): Response<PesananSingleApiResponse>

    @PATCH("pesanan.php")
    suspend fun ubahStatusPesanan(
        @Query("id") id: Long,
        @Body body: UbahStatusBody
    ): Response<PesananSingleApiResponse>
}

object RestoranNetwork {
    const val BASE_URL = "http://203.194.114.244/api_restoran/"

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .writeTimeout(15, TimeUnit.SECONDS)
        .addInterceptor { chain ->
            val req = chain.request().newBuilder()
                .header("Accept", "application/json")
                .build()
            chain.proceed(req)
        }
        .addInterceptor(logging)
        .build()

    val service: RestoranApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RestoranApiService::class.java)
    }
}