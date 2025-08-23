package com.expedia.deeplink;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.data.UniversalDetailParams;
import com.expedia.data.UniversalSearchParams;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import com.expedia.deeplink.lodging.LodgingDetailDeepLinkParserKt;
import com.expedia.deeplink.lodging.LodgingResultsDeepLinkParserKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007\u001a(\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0002\u001a \u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\f\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u0014"}, m122960d2 = {"CARS_DEEPLINK", "", "", "getCARS_DEEPLINK", "()Ljava/util/List;", "COMPARE_DEEPLINK", "getCOMPARE_DEEPLINK", "parseDeepLinkLob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "deepLink", "Lokhttp3/HttpUrl;", "shoppingDeeplinkHandler", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "parseResultSearchParams", "Lcom/expedia/data/UniversalSearchParams;", "lob", "shoppingDeepLinkHandler", "dateFormat", "parseDetailParams", "Lcom/expedia/data/UniversalDetailParams;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UniversalDeepLinkParserKt {

    @NotNull
    private static final List<String> CARS_DEEPLINK = C41063f.m123530q("/car-hire", "/car-rental", "/cars", "/carsearch", "/carsearch/details");

    @NotNull
    private static final List<String> COMPARE_DEEPLINK = C41062e.m123518e("/compare-properties");

    /* compiled from: UniversalDeepLinkParser.kt */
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

    @NotNull
    public static final List<String> getCARS_DEEPLINK() {
        return CARS_DEEPLINK;
    }

    @NotNull
    public static final List<String> getCOMPARE_DEEPLINK() {
        return COMPARE_DEEPLINK;
    }

    @NotNull
    public static final LineOfBusiness parseDeepLinkLob(@NotNull HttpUrl deepLink, @NotNull ShoppingDeepLinkHandler shoppingDeeplinkHandler) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(shoppingDeeplinkHandler, "shoppingDeeplinkHandler");
        LineOfBusiness deepLinkLob = parseDeepLinkLob(deepLink);
        LineOfBusiness lineOfBusiness = LineOfBusiness.NONE;
        if (deepLinkLob != lineOfBusiness) {
            return deepLinkLob;
        }
        LineOfBusiness lineOfBusinessExtractLineOfBusiness = shoppingDeeplinkHandler.extractLineOfBusiness(deepLink);
        return lineOfBusinessExtractLineOfBusiness == null ? lineOfBusiness : lineOfBusinessExtractLineOfBusiness;
    }

    public static final UniversalDetailParams parseDetailParams(@NotNull HttpUrl deepLink, @NotNull LineOfBusiness lob, @NotNull ShoppingDeepLinkHandler shoppingDeepLinkHandler) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(shoppingDeepLinkHandler, "shoppingDeepLinkHandler");
        if (WhenMappings.$EnumSwitchMapping$0[lob.ordinal()] == 2) {
            return LodgingDetailDeepLinkParserKt.parseLodgingDetailsDeepLink(deepLink, shoppingDeepLinkHandler);
        }
        return null;
    }

    public static final UniversalSearchParams parseResultSearchParams(@NotNull HttpUrl deepLink, @NotNull LineOfBusiness lob, @NotNull ShoppingDeepLinkHandler shoppingDeepLinkHandler, @NotNull String dateFormat) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(shoppingDeepLinkHandler, "shoppingDeepLinkHandler");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        int i14 = WhenMappings.$EnumSwitchMapping$0[lob.ordinal()];
        if (i14 == 1) {
            return CarResultsDeepLinkParserKt.parseCarResultsDeepLink(deepLink, dateFormat);
        }
        if (i14 != 2) {
            return null;
        }
        return LodgingResultsDeepLinkParserKt.parseLodgingSearchParams(deepLink, shoppingDeepLinkHandler);
    }

    @NotNull
    public static final LineOfBusiness parseDeepLinkLob(@NotNull HttpUrl deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        String strEncodedPath = deepLink.encodedPath();
        List<String> list = CARS_DEEPLINK;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.m130297S(strEncodedPath, (String) it.next(), true)) {
                    return LineOfBusiness.CARS;
                }
            }
        }
        List<String> list2 = COMPARE_DEEPLINK;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                if (StringsKt.m130297S(strEncodedPath, (String) it4.next(), true)) {
                    return LineOfBusiness.HOTELS;
                }
            }
        }
        return LineOfBusiness.NONE;
    }
}
