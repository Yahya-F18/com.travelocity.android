package com.expedia.bookings.deeplink;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDeepLinkParserHelper.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\u000b\u001a\u00020\u0005*\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/TripsDeepLinkParserHelper;", "", "<init>", "()V", "isUniversalTripsUrl", "", "url", "Lokhttp3/HttpUrl;", "isCustomTripsUrl", "isTripManagementUrl", "isUpgradesUrl", "containsLowerCaseMatch", "", "matcher", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripsDeepLinkParserHelper {
    private final boolean containsLowerCaseMatch(String str, String str2) {
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.m130301U(lowerCase, str2, false, 2, null);
    }

    public final boolean isCustomTripsUrl(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strHost = url.host();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = strHost.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.m123810e(lowerCase, "showtrips") || Intrinsics.m123810e(lowerCase, "trips");
    }

    public final boolean isTripManagementUrl(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return containsLowerCaseMatch(url.host(), "managetrip") || containsLowerCaseMatch(url.encodedPath(), "managetrip");
    }

    public final boolean isUniversalTripsUrl(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strEncodedPath = url.encodedPath();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = strEncodedPath.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.m130301U(lowerCase, "/trips", false, 2, null);
    }

    public final boolean isUpgradesUrl(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return url.pathSegments().containsAll(C41063f.m123530q("trips", "change"));
    }
}
