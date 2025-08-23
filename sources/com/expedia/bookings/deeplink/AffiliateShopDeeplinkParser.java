package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateShopDeeplinkParser.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkParser;", "", "parseAffiliateShopDeeplink", "Lcom/expedia/bookings/deeplink/DeepLink;", "mutableUrl", "Lokhttp3/HttpUrl;", "isAffiliateShopDeeplink", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface AffiliateShopDeeplinkParser {
    boolean isAffiliateShopDeeplink(@NotNull HttpUrl mutableUrl);

    @NotNull
    DeepLink parseAffiliateShopDeeplink(@NotNull HttpUrl mutableUrl);
}
