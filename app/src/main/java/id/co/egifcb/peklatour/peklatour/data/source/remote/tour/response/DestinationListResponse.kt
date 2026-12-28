package id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response

import com.google.gson.annotations.SerializedName

data class DestinationListResponse(
    @SerializedName("status")
    val status: String? = null,
    @SerializedName("total")
    val total: Int? = null,
    @SerializedName("data")
    val data: List<DestinationItemResponse>? = null,
)

data class DestinationItemResponse(
    @SerializedName("id")
    val id: String? = null,
    @SerializedName("kategori_id")
    val kategoriId: String? = null,
    @SerializedName("kategori_label")
    val kategoriLabel: String? = null,
    @SerializedName("template_type")
    val templateType: String? = null,
    @SerializedName("nama")
    val nama: String? = null,
    @SerializedName("lokasi_singkat")
    val lokasiSingkat: String? = null,
    @SerializedName("kabupaten_kota")
    val kabupatenKota: String? = null,
    @SerializedName("gambar_url")
    val gambarUrl: String? = null,
    @SerializedName("estimasi_singkat")
    val estimasiSingkat: String? = null,
    @SerializedName("info_kiri_label")
    val infoKiriLabel: String? = null,
    @SerializedName("info_kiri_nilai")
    val infoKiriNilai: String? = null,
    @SerializedName("info_kanan_label")
    val infoKananLabel: String? = null,
    @SerializedName("info_kanan_nilai")
    val infoKananNilai: String? = null,
    @SerializedName("judul_deskripsi")
    val judulDeskripsi: String? = null,
    @SerializedName("deskripsi")
    val deskripsi: String? = null,
    @SerializedName("sorotan_judul")
    val sorotanJudul: String? = null,
    @SerializedName("sorotan_nilai")
    val sorotanNilai: String? = null,
    @SerializedName("lokasi_judul")
    val lokasiJudul: String? = null,
    @SerializedName("lokasi_isi")
    val lokasiIsi: String? = null,
    @SerializedName("poin_1_judul")
    val poin1Judul: String? = null,
    @SerializedName("poin_1_items")
    val poin1Items: String? = null,
    @SerializedName("poin_2_judul")
    val poin2Judul: String? = null,
    @SerializedName("poin_2_items")
    val poin2Items: String? = null,
    @SerializedName("populer")
    val populer: Boolean? = null,
)
