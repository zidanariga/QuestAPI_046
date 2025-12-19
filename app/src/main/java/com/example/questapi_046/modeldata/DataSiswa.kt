package com.example.questapi_046.modeldata

import kotlinx.serialization.Serializable

interface ServiceApiSiswa {

    @GET(value = "bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST(value = "insertTM.php")
    suspend fun postSiswa(
        @Body dataSiswa: DataSiswa
    ): retrofit2.Response<Void>

}

@Serializable
data class DataSiswa(
    val id: Int,
    val nama: String,
    val alamat: String,
    val telpon: String
)

data class UIStateSiswa(
    val detailSiswa: DetailSiswa = DetailSiswa(),
    val isEntryValid: Boolean = false
)

data class DetailSiswa(
    val id: Int = 0,
    val nama: String = "",
    val alamat: String = "",
    val telpon: String = ""
)

fun DetailSiswa.toDataSiswa(): DataSiswa = DataSiswa(
    id = id,
    nama = nama,
    alamat = alamat,
    telpon = telpon
)