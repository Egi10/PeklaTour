package id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response

import com.google.gson.annotations.SerializedName

data class HomeResponse(
    @SerializedName("status")
    val status: String? = null,
    @SerializedName("data")
    val data: HomeDataResponse? = null,
)

data class HomeDataResponse(
    @SerializedName("banners")
    val banners: List<HomeBannerResponse>? = null,
    @SerializedName("kategori")
    val kategori: List<HomeCategoryResponse>? = null,
    @SerializedName("populer")
    val populer: List<HomePopularDestinationResponse>? = null,
)

data class HomeBannerResponse(
    @SerializedName("id")
    val id: String? = null,
    @SerializedName("badge")
    val badge: String? = null,
    @SerializedName("judul")
    val judul: String? = null,
    @SerializedName("subjudul")
    val subjudul: String? = null,
    @SerializedName("gambar_url")
    val gambarUrl: String? = null,
    @SerializedName("destinasi_id")
    val destinasiId: String? = null,
)

data class HomeCategoryResponse(
    @SerializedName("id")
    val id: String? = null,
    @SerializedName("nama")
    val nama: String? = null,
    @SerializedName("template_type")
    val templateType: String? = null,
    @SerializedName("ikon_gambar")
    val ikonGambar: String? = null,
)

data class HomePopularDestinationResponse(
    @SerializedName("id")
    val id: String? = null,
    @SerializedName("kategori_id")
    val kategoriId: String? = null,
    @SerializedName("template_type")
    val templateType: String? = null,
    @SerializedName("nama")
    val nama: String? = null,
    @SerializedName("kabupaten_kota")
    val kabupatenKota: String? = null,
    @SerializedName("estimasi_singkat")
    val estimasiSingkat: String? = null,
    @SerializedName("gambar_url")
    val gambarUrl: String? = null,
)
