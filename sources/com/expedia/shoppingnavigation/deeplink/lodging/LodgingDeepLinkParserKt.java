package com.expedia.shoppingnavigation.deeplink.lodging;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import com.expedia.deeplink.handler.ShoppingDeepLinkRoute;
import com.expedia.productcompare.navigation.PropertyCompareNavigationKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productsearchforms.navigation.ProductSearchFormNavigationKt;
import com.expedia.utils.NavBackStackEntryExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"parseLodgingDeepLinkRoute", "", "deepLink", "Lokhttp3/HttpUrl;", "shoppingDeepLinkHandler", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "shopping-navigation_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LodgingDeepLinkParserKt {

    /* compiled from: LodgingDeepLinkParser.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShoppingDeepLinkRoute.values().length];
            try {
                iArr[ShoppingDeepLinkRoute.PRODUCT_SEARCH_RESULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShoppingDeepLinkRoute.PRODUCT_DETAILS_PAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShoppingDeepLinkRoute.PRODUCT_COMPARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final String parseLodgingDeepLinkRoute(@NotNull HttpUrl deepLink, @NotNull ShoppingDeepLinkHandler shoppingDeepLinkHandler) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(shoppingDeepLinkHandler, "shoppingDeepLinkHandler");
        ShoppingDeepLinkRoute shoppingDeepLinkRouteExtractDeepLinkRoute = shoppingDeepLinkHandler.extractDeepLinkRoute(deepLink, LineOfBusiness.HOTELS);
        int i14 = shoppingDeepLinkRouteExtractDeepLinkRoute == null ? -1 : WhenMappings.$EnumSwitchMapping$0[shoppingDeepLinkRouteExtractDeepLinkRoute.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? ProductSearchFormNavigationKt.PRODUCT_SEARCH_FORMS_ROUTE : PropertyCompareNavigationKt.PRODUCT_COMPARE_ROUTE : ProductDetailsNavigationKt.PRODUCT_DETAILS_ROUTE : NavBackStackEntryExtensionsKt.PRODUCT_SEARCH_RESULTS_GRAPH_ROUTE;
    }
}
