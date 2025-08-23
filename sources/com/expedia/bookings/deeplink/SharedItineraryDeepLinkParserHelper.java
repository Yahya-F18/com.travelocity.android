package com.expedia.bookings.deeplink;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedItineraryDeepLinkParserHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/SharedItineraryDeepLinkParserHelper;", "", "<init>", "()V", "getSharedItineraryDeepLink", "Lcom/expedia/bookings/deeplink/DeepLink;", "url", "Lokhttp3/HttpUrl;", "isCustomSharedItineraryUrl", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SharedItineraryDeepLinkParserHelper {
    @NotNull
    public final DeepLink getSharedItineraryDeepLink(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strQueryParameter = url.queryParameter("url");
        if (strQueryParameter == null) {
            strQueryParameter = url.getUrl();
        }
        return new SharedItineraryDeepLink(strQueryParameter);
    }

    public final boolean isCustomSharedItineraryUrl(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strHost = url.host();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = strHost.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.m123810e(lowerCase, "addshareditinerary");
    }
}
