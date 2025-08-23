package com.expedia.bookings.affiliate.affiliateshop;

import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShopsDeeplinkHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\b"}, m122960d2 = {"shouldUnfurlUrl", "", "url", "", "shouldUnfurlAffiliateUrl", "shouldUnfurlShopDeeplink", "shouldUnfurlShopDeeplinkWithoutShare", "isShopUrl", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ShopsDeeplinkHandlerKt {
    public static final boolean isShopUrl(@NotNull String url) {
        List<String> listPathSegments;
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        return (httpUrl == null || (listPathSegments = httpUrl.pathSegments()) == null || listPathSegments.isEmpty() || !Intrinsics.m123810e(listPathSegments.get(0), "shop")) ? false : true;
    }

    public static final boolean shouldUnfurlAffiliateUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        if (httpUrl == null) {
            return false;
        }
        List<String> listPathSegments = httpUrl.pathSegments();
        return !listPathSegments.isEmpty() && C41063f.m123530q("affiliates", "affiliate").contains(listPathSegments.get(0));
    }

    public static final boolean shouldUnfurlShopDeeplink(@NotNull String url) {
        List<String> listPathSegments;
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        return (httpUrl == null || (listPathSegments = httpUrl.pathSegments()) == null || listPathSegments.isEmpty() || !Intrinsics.m123810e(listPathSegments.get(0), "shop") || !Intrinsics.m123810e(listPathSegments.get(listPathSegments.size() - 1), TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_VALUE)) ? false : true;
    }

    public static final boolean shouldUnfurlShopDeeplinkWithoutShare(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        if (httpUrl == null) {
            return false;
        }
        List<String> listPathSegments = httpUrl.pathSegments();
        if (!listPathSegments.isEmpty() && Intrinsics.m123810e(listPathSegments.get(0), "shop")) {
            boolean z14 = httpUrl.queryParameterNames().contains("resolved") && Intrinsics.m123810e(httpUrl.queryParameter("resolved"), InterfaceC20301b.a.f69438p);
            boolean z15 = httpUrl.queryParameterNames().contains("mwebInternal") && Intrinsics.m123810e(httpUrl.queryParameter("mwebInternal"), InterfaceC20301b.a.f69438p);
            if (!z14 && !z15) {
                return true;
            }
        }
        return false;
    }

    public static final boolean shouldUnfurlUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return shouldUnfurlAffiliateUrl(url) || shouldUnfurlShopDeeplink(url) || shouldUnfurlShopDeeplinkWithoutShare(url);
    }
}
