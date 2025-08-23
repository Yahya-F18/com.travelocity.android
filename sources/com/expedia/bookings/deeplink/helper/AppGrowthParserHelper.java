package com.expedia.bookings.deeplink.helper;

import com.expedia.bookings.deeplink.DeepLink;
import com.expedia.bookings.deeplink.DeepLinkConstants;
import com.expedia.bookings.deeplink.DeepLinkParser;
import com.expedia.bookings.deeplink.ReferralDeepLink;
import com.expedia.bookings.p076di.RAFProviderSource;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppGrowthParserHelper.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/helper/AppGrowthParserHelper;", "Lcom/expedia/bookings/deeplink/DeepLinkParser;", "rafProvider", "Lcom/expedia/bookings/di/RAFProviderSource;", "<init>", "(Lcom/expedia/bookings/di/RAFProviderSource;)V", "isRafDeeplink", "", "deeplink", "Lokhttp3/HttpUrl;", "parseDeepLink", "Lcom/expedia/bookings/deeplink/DeepLink;", "url", "isFromSEODeepLink", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppGrowthParserHelper implements DeepLinkParser {

    @NotNull
    private final RAFProviderSource rafProvider;

    public AppGrowthParserHelper(@NotNull RAFProviderSource rafProvider) {
        Intrinsics.checkNotNullParameter(rafProvider, "rafProvider");
        this.rafProvider = rafProvider;
    }

    public final boolean isRafDeeplink(@NotNull HttpUrl deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        return this.rafProvider.isRafDeepLink(deeplink);
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkParser
    @NotNull
    public DeepLink parseDeepLink(@NotNull HttpUrl url, boolean isFromSEODeepLink) {
        Intrinsics.checkNotNullParameter(url, "url");
        int iIndexOf = url.pathSegments().indexOf(DeepLinkConstants.APP_GROWTH_REFER_PATH);
        HttpUrl.Builder builderNewBuilder = url.newBuilder();
        builderNewBuilder.removeAllQueryParameters("refcode");
        builderNewBuilder.addQueryParameter(DeepLinkConstants.TRIPS_PENDING_INVITE, InterfaceC20301b.a.f69438p);
        if (iIndexOf >= 0) {
            builderNewBuilder.removePathSegment(iIndexOf);
        }
        return new ReferralDeepLink(builderNewBuilder.build());
    }
}
