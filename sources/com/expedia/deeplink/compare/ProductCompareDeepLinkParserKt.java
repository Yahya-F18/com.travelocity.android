package com.expedia.deeplink.compare;

import com.expedia.data.compare.ProductCompareTableParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCompareDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u001a \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a \u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a \u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a \u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"COMPARE_PROPERTIES_TRIP_ID_PARAM", "", "COMPARE_PROPERTIES_TRIP_ITEM_ID_PARAM", "COMPARE_PROPERTIES_TABLE_TOOLBAR_PARAM", "parseComparePropertiesDeepLink", "Lcom/expedia/data/compare/ProductCompareTableParams;", "deepLink", "Lokhttp3/HttpUrl;", "parseProductCompareTableParams", "", "builder", "Lcom/expedia/data/compare/ProductCompareTableParams$Builder;", "param", "parseTripIdParam", "parseTripItemsParam", "parseTableToolbarParam", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ProductCompareDeepLinkParserKt {

    @NotNull
    private static final String COMPARE_PROPERTIES_TABLE_TOOLBAR_PARAM = "toolbar";

    @NotNull
    private static final String COMPARE_PROPERTIES_TRIP_ID_PARAM = "tripId";

    @NotNull
    private static final String COMPARE_PROPERTIES_TRIP_ITEM_ID_PARAM = "tripItemIds";

    public static final ProductCompareTableParams parseComparePropertiesDeepLink(@NotNull HttpUrl deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        ProductCompareTableParams.Builder builder = new ProductCompareTableParams.Builder();
        Iterator<String> it = deepLink.queryParameterNames().iterator();
        while (it.hasNext()) {
            parseProductCompareTableParams(builder, it.next(), deepLink);
        }
        return builder.build$shopping_store_release();
    }

    private static final void parseProductCompareTableParams(ProductCompareTableParams.Builder builder, String str, HttpUrl httpUrl) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1140094085) {
            if (str.equals("toolbar")) {
                parseTableToolbarParam(builder, str, httpUrl);
            }
        } else if (iHashCode == -865466336) {
            if (str.equals("tripId")) {
                parseTripIdParam(builder, str, httpUrl);
            }
        } else if (iHashCode == 1682278080 && str.equals(COMPARE_PROPERTIES_TRIP_ITEM_ID_PARAM)) {
            parseTripItemsParam(builder, str, httpUrl);
        }
    }

    private static final void parseTableToolbarParam(ProductCompareTableParams.Builder builder, String str, HttpUrl httpUrl) {
        builder.toolbar$shopping_store_release(httpUrl.queryParameter(str));
    }

    private static final void parseTripIdParam(ProductCompareTableParams.Builder builder, String str, HttpUrl httpUrl) {
        builder.tripId$shopping_store_release(httpUrl.queryParameter(str));
    }

    private static final void parseTripItemsParam(ProductCompareTableParams.Builder builder, String str, HttpUrl httpUrl) {
        ArrayList arrayList;
        List listSplit$default;
        String strQueryParameter = httpUrl.queryParameter(str);
        if (strQueryParameter == null || (listSplit$default = StringsKt.split$default(strQueryParameter, new String[]{","}, false, 0, 6, null)) == null) {
            arrayList = null;
        } else {
            List list = listSplit$default;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.m130352t1((String) it.next()).toString());
            }
        }
        builder.tripItems$shopping_store_release(arrayList);
    }
}
