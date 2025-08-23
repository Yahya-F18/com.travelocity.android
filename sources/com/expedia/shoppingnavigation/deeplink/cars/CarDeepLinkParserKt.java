package com.expedia.shoppingnavigation.deeplink.cars;

import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.productsearchforms.navigation.ProductSearchFormNavigationKt;
import com.expedia.utils.NavBackStackEntryExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0001¨\u0006\u0005"}, m122960d2 = {"parseCarDeepLinkRoute", "", "deepLink", "Lokhttp3/HttpUrl;", "dateFormat", "shopping-navigation_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CarDeepLinkParserKt {
    @NotNull
    public static final String parseCarDeepLinkRoute(@NotNull HttpUrl deepLink, @NotNull String dateFormat) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        return CarResultsDeepLinkParserKt.isValidCarSearchParams(CarResultsDeepLinkParserKt.parseCarResultsDeepLink(deepLink, dateFormat)) ? NavBackStackEntryExtensionsKt.PRODUCT_SEARCH_RESULTS_GRAPH_ROUTE : ProductSearchFormNavigationKt.PRODUCT_SEARCH_FORMS_ROUTE;
    }

    public static /* synthetic */ String parseCarDeepLinkRoute$default(HttpUrl httpUrl, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = CarResultsDeepLinkParserKt.CAR_DEFAULT_DATE_FORMAT;
        }
        return parseCarDeepLinkRoute(httpUrl, str);
    }
}
