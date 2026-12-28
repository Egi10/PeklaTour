package id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response

import com.google.gson.annotations.SerializedName

data class DestinationDetailResponse(
    @SerializedName("status")
    val status: String? = null,
    @SerializedName("data")
    val data: DestinationDetailDataResponse? = null,
)

data class DestinationDetailDataResponse(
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
    @SerializedName("info_kotak")
    val infoKotak: DetailInfoBoxResponse? = null,
    @SerializedName("deskripsi")
    val deskripsi: DetailTextSectionResponse? = null,
    @SerializedName("sorotan")
    val sorotan: DetailHighlightResponse? = null,
    @SerializedName("lokasi_atau_rute")
    val lokasiAtauRute: DetailLocationRouteResponse? = null,
    @SerializedName("daftar_poin")
    val daftarPoin: List<DetailPointSectionResponse>? = null,
)

data class DetailInfoBoxResponse(
    @SerializedName("kiri")
    val kiri: DetailInfoItemResponse? = null,
    @SerializedName("kanan")
    val kanan: DetailInfoItemResponse? = null,
)

data class DetailInfoItemResponse(
    @SerializedName("label")
    val label: String? = null,
    @SerializedName("nilai")
    val nilai: String? = null,
    @SerializedName("ikon")
    val ikon: String? = null,
)

data class DetailTextSectionResponse(
    @SerializedName("judul")
    val judul: String? = null,
    @SerializedName("isi")
    val isi: String? = null,
)

data class DetailHighlightResponse(
    @SerializedName("judul")
    val judul: String? = null,
    @SerializedName("nilai")
    val nilai: String? = null,
    @SerializedName("ikon")
    val ikon: String? = null,
)

data class DetailLocationRouteResponse(
    @SerializedName("judul")
    val judul: String? = null,
    @SerializedName("isi")
    val isi: String? = null,
    @SerializedName("ikon")
    val ikon: String? = null,
)

data class DetailPointSectionResponse(
    @SerializedName("judul")
    val judul: String? = null,
    @SerializedName("ikon")
    val ikon: String? = null,
    @SerializedName("items")
    val items: List<String>? = null,
)
