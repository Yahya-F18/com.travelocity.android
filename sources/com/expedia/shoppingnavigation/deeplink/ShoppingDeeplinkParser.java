package com.expedia.shoppingnavigation.deeplink;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import com.expedia.productsearchforms.navigation.ProductSearchFormNavigationKt;
import com.expedia.shoppingnavigation.deeplink.cars.CarDeepLinkParserKt;
import com.expedia.shoppingnavigation.deeplink.lodging.LodgingDeepLinkParserKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingDeeplinkParser.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/shoppingnavigation/deeplink/ShoppingDeeplinkParser;", "", "<init>", "()V", "DEFAULT_DATE_FORMAT", "", "parseDeepLinkRoute", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "deepLink", "Lokhttp3/HttpUrl;", "shoppingDeepLinkHandler", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "dateFormat", "shopping-navigation_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ShoppingDeeplinkParser {
    public static final int $stable = 0;

    @NotNull
    private static final String DEFAULT_DATE_FORMAT = "M/dd/yyyy";

    @NotNull
    public static final ShoppingDeeplinkParser INSTANCE = new ShoppingDeeplinkParser();

    /* compiled from: ShoppingDeeplinkParser.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ShoppingDeeplinkParser() {
    }

    public static /* synthetic */ String parseDeepLinkRoute$default(ShoppingDeeplinkParser shoppingDeeplinkParser, LineOfBusiness lineOfBusiness, HttpUrl httpUrl, ShoppingDeepLinkHandler shoppingDeepLinkHandler, String str, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            str = "M/dd/yyyy";
        }
        return shoppingDeeplinkParser.parseDeepLinkRoute(lineOfBusiness, httpUrl, shoppingDeepLinkHandler, str);
    }

    public final String parseDeepLinkRoute(@NotNull LineOfBusiness lob, HttpUrl deepLink, @NotNull ShoppingDeepLinkHandler shoppingDeepLinkHandler, @NotNull String dateFormat) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(shoppingDeepLinkHandler, "shoppingDeepLinkHandler");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        if (deepLink == null) {
            return ProductSearchFormNavigationKt.PRODUCT_SEARCH_FORMS_ROUTE;
        }
        int i14 = WhenMappings.$EnumSwitchMapping$0[lob.ordinal()];
        if (i14 == 1) {
            return CarDeepLinkParserKt.parseCarDeepLinkRoute(deepLink, dateFormat);
        }
        if (i14 != 2) {
            return null;
        }
        return LodgingDeepLinkParserKt.parseLodgingDeepLinkRoute(deepLink, shoppingDeepLinkHandler);
    }
}
