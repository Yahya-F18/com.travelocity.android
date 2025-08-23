package com.expedia.bookings.deeplink;

import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateShopDeeplinkParserImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0017¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkParserImpl;", "Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkParser;", "<init>", "()V", "parseAffiliateShopDeeplink", "Lcom/expedia/bookings/deeplink/DeepLink;", "mutableUrl", "Lokhttp3/HttpUrl;", "isAffiliateShopDeeplink", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AffiliateShopDeeplinkParserImpl implements AffiliateShopDeeplinkParser {
    @Override // com.expedia.bookings.deeplink.AffiliateShopDeeplinkParser
    public boolean isAffiliateShopDeeplink(@NotNull HttpUrl mutableUrl) {
        Intrinsics.checkNotNullParameter(mutableUrl, "mutableUrl");
        List<String> listPathSegments = mutableUrl.pathSegments();
        return listPathSegments.size() > 2 && Intrinsics.m123810e(listPathSegments.get(2), "shop");
    }

    @Override // com.expedia.bookings.deeplink.AffiliateShopDeeplinkParser
    @NotNull
    public DeepLink parseAffiliateShopDeeplink(@NotNull HttpUrl mutableUrl) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(mutableUrl, "mutableUrl");
        List<String> listPathSegments = mutableUrl.pathSegments();
        if (listPathSegments.size() == 3 && Intrinsics.m123810e(listPathSegments.get(2), "shop")) {
            return new AffiliateViewMoreShopsDeepLink();
        }
        String str4 = null;
        if (listPathSegments.size() <= 3 || !Intrinsics.m123810e(listPathSegments.get(2), "shop")) {
            str = null;
            str2 = null;
            str3 = null;
        } else {
            String str5 = listPathSegments.get(3);
            if (listPathSegments.size() > 5 && Intrinsics.m123810e(listPathSegments.get(4), "travel-videos")) {
                str3 = null;
                str4 = str5;
                str2 = listPathSegments.get(5);
                str = null;
            } else if (listPathSegments.size() <= 5 || !Intrinsics.m123810e(listPathSegments.get(4), "curatedtrip")) {
                if (listPathSegments.size() <= 4 || Intrinsics.m123810e(listPathSegments.get(4), TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_VALUE)) {
                    str = null;
                    str3 = null;
                } else {
                    str = listPathSegments.get(4);
                    str3 = null;
                }
                str4 = str5;
                str2 = str3;
            } else {
                str3 = listPathSegments.get(5);
                str = null;
                str4 = str5;
                str2 = null;
            }
        }
        return str4 != null ? new AffiliateShopDeepLink(str4, str, str2, str3) : new HomeDeepLink(false, C41077t.m123594n(TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_URL, mutableUrl.getUrl()), TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_MESSAGE, "Affiliate shopName is null")));
    }
}
