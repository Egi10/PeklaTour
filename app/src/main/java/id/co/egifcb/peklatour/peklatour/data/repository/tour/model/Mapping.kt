package id.co.egifcb.peklatour.peklatour.data.repository.tour.model

import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.DestinationDetailDataResponse
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.DestinationListResponse
import id.co.egifcb.peklatour.peklatour.data.source.remote.tour.response.HomeDataResponse

fun HomeDataResponse?.mapping(): Home {
    if (this == null) {
        return Home(
            banners = emptyList(),
            categories = emptyList(),
            popularDestinations = emptyList(),
        )
    }

    val categories = kategori.orEmpty().mapIndexedNotNull { index, item ->
        val name = item.nama?.trim().orEmpty()
        if (name.isEmpty()) return@mapIndexedNotNull null
        HomeCategory(
            id = item.id?.takeIf { it.isNotBlank() } ?: "category-$index",
            name = name,
            templateType = item.templateType.orEmpty(),
            imageUrl = item.ikonGambar.toValidImageUrlOrNull(),
        )
    }

    val categoryNameById = categories.associate { it.id to it.name }

    val banners = banners.orEmpty().mapIndexedNotNull { index, item ->
        val title = item.judul?.trim().orEmpty()
        if (title.isEmpty()) return@mapIndexedNotNull null
        HomeBanner(
            id = item.id?.takeIf { it.isNotBlank() } ?: "banner-$index",
            badge = item.badge?.trim().orEmpty(),
            title = title,
            subtitle = item.subjudul?.trim().orEmpty(),
            imageUrl = item.gambarUrl.toValidImageUrlOrNull(),
            destinationId = item.destinasiId?.takeIf { it.isNotBlank() } ?: item.id.orEmpty(),
        )
    }

    val popularDestinations = populer.orEmpty().mapIndexedNotNull { index, item ->
        val name = item.nama?.trim().orEmpty()
        if (name.isEmpty()) return@mapIndexedNotNull null
        val categoryId = item.kategoriId.orEmpty()
        HomePopularDestination(
            id = item.id?.takeIf { it.isNotBlank() } ?: "popular-$index",
            categoryId = categoryId,
            categoryName = categoryNameById[categoryId].orEmpty().ifBlank {
                categoryId.replace('-', ' ').replaceFirstChar { it.uppercase() }
            },
            templateType = item.templateType.orEmpty(),
            name = name,
            regencyCity = item.kabupatenKota?.trim().orEmpty(),
            shortEstimate = item.estimasiSingkat?.trim().orEmpty(),
            imageUrl = item.gambarUrl.toValidImageUrlOrNull(),
        )
    }

    return Home(
        banners = banners,
        categories = categories,
        popularDestinations = popularDestinations,
    )
}

fun DestinationListResponse?.mapping(): DestinationList {
    val mappedItems = this?.data.orEmpty().mapIndexedNotNull { index, item ->
        val name = item.nama?.trim().orEmpty()
        if (name.isEmpty()) return@mapIndexedNotNull null
        Destination(
            id = item.id?.takeIf { it.isNotBlank() } ?: "destination-$index",
            categoryId = item.kategoriId?.trim().orEmpty(),
            categoryLabel = item.kategoriLabel?.trim().orEmpty(),
            templateType = item.templateType?.trim().orEmpty(),
            name = name,
            shortLocation = item.lokasiSingkat?.trim().orEmpty(),
            regencyCity = item.kabupatenKota?.trim().orEmpty(),
            imageUrl = item.gambarUrl.toValidImageUrlOrNull(),
            shortEstimate = item.estimasiSingkat?.trim().orEmpty(),
            leftInfoLabel = item.infoKiriLabel?.trim().orEmpty(),
            leftInfoValue = item.infoKiriNilai?.trim().orEmpty(),
            rightInfoLabel = item.infoKananLabel?.trim().orEmpty(),
            rightInfoValue = item.infoKananNilai?.trim().orEmpty(),
            descriptionTitle = item.judulDeskripsi?.trim().orEmpty(),
            description = item.deskripsi?.trim().orEmpty(),
            highlightTitle = item.sorotanJudul?.trim().orEmpty(),
            highlightValue = item.sorotanNilai?.trim().orEmpty(),
            locationTitle = item.lokasiJudul?.trim().orEmpty(),
            locationContent = item.lokasiIsi?.trim().orEmpty(),
            point1Title = item.poin1Judul?.trim().orEmpty(),
            point1Items = item.poin1Items.splitPipeItems(),
            point2Title = item.poin2Judul?.trim().orEmpty(),
            point2Items = item.poin2Items.splitPipeItems(),
            isPopular = item.populer ?: false,
        )
    }

    return DestinationList(
        total = this?.total ?: mappedItems.size,
        items = mappedItems,
    )
}

fun DestinationDetailDataResponse?.mapping(): DestinationDetail? {
    if (this == null) return null
    val name = nama?.trim().orEmpty()
    if (name.isEmpty()) return null

    val leftInfo = infoKotak?.kiri?.let { item ->
        val label = item.label?.trim().orEmpty()
        val value = item.nilai?.trim().orEmpty()
        if (label.isEmpty() && value.isEmpty()) null
        else DetailInfoItem(label = label, value = value, icon = item.ikon?.trim().orEmpty().ifBlank { null })
    }

    val rightInfo = infoKotak?.kanan?.let { item ->
        val label = item.label?.trim().orEmpty()
        val value = item.nilai?.trim().orEmpty()
        if (label.isEmpty() && value.isEmpty()) null
        else DetailInfoItem(label = label, value = value, icon = item.ikon?.trim().orEmpty().ifBlank { null })
    }

    val description = deskripsi?.let { section ->
        val title = section.judul?.trim().orEmpty()
        val content = section.isi?.trim().orEmpty()
        if (content.isEmpty()) null
        else DetailTextSection(title = title, content = content)
    }

    val highlight = sorotan?.let { item ->
        val title = item.judul?.trim().orEmpty()
        val value = item.nilai?.trim().orEmpty()
        if (value.isEmpty()) null
        else DetailHighlight(title = title, value = value, icon = item.ikon?.trim().orEmpty().ifBlank { null })
    }

    val locationOrRoute = lokasiAtauRute?.let { item ->
        val title = item.judul?.trim().orEmpty()
        val content = item.isi?.trim().orEmpty()
        if (content.isEmpty()) null
        else DetailLocationRoute(title = title, content = content, icon = item.ikon?.trim().orEmpty().ifBlank { null })
    }

    val pointSections = daftarPoin.orEmpty().mapNotNull { section ->
        val title = section.judul?.trim().orEmpty()
        val items = section.items.orEmpty().map { it.trim() }.filter { it.isNotEmpty() }
        if (items.isEmpty()) null
        else DetailPointSection(title = title, icon = section.ikon?.trim().orEmpty().ifBlank { null }, items = items)
    }

    return DestinationDetail(
        id = id?.trim().orEmpty(),
        categoryId = kategoriId?.trim().orEmpty(),
        categoryLabel = kategoriLabel?.trim().orEmpty(),
        templateType = templateType?.trim().orEmpty(),
        name = name,
        shortLocation = lokasiSingkat?.trim().orEmpty(),
        regencyCity = kabupatenKota?.trim().orEmpty(),
        imageUrl = gambarUrl.toValidImageUrlOrNull(),
        leftInfo = leftInfo,
        rightInfo = rightInfo,
        description = description,
        highlight = highlight,
        locationOrRoute = locationOrRoute,
        pointSections = pointSections,
    )
}

private fun String?.splitPipeItems(): List<String> =
    this?.split("|")
        ?.map { it.trim() }
        ?.filter { it.isNotEmpty() }
        .orEmpty()

private fun String?.toValidImageUrlOrNull(): String? {
    val trimmed = this?.trim().orEmpty()
    if (trimmed.isEmpty()) return null
    if (!trimmed.startsWith("http://", ignoreCase = true) &&
        !trimmed.startsWith("https://", ignoreCase = true)
    ) {
        return null
    }
    return trimmed
}
