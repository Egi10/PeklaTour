package id.co.egifcb.peklatour.peklatour.data.repository.tour.model

data class Home(
    val banners: List<HomeBanner>,
    val categories: List<HomeCategory>,
    val popularDestinations: List<HomePopularDestination>,
) {
    val isEmpty: Boolean
        get() = banners.isEmpty() && categories.isEmpty() && popularDestinations.isEmpty()
}

data class HomeBanner(
    val id: String,
    val badge: String,
    val title: String,
    val subtitle: String,
    val imageUrl: String?,
    val destinationId: String,
)

data class HomeCategory(
    val id: String,
    val name: String,
    val templateType: String,
    val imageUrl: String?,
)

data class HomePopularDestination(
    val id: String,
    val categoryId: String,
    val categoryName: String,
    val templateType: String,
    val name: String,
    val regencyCity: String,
    val shortEstimate: String,
    val imageUrl: String?,
)
