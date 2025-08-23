package com.expedia.bookings.sdui.deeplink;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDeepLinkHelper.kt */
@Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0003"}, m122960d2 = {"removeLocaleSegmentFromVrboUrl", "Lokhttp3/HttpUrl;", "url", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsDeepLinkHelperKt {
    @NotNull
    public static final HttpUrl removeLocaleSegmentFromVrboUrl(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Regex regex = new Regex("^[a-z]{2}-[a-z]{2}$");
        List<String> listEncodedPathSegments = url.encodedPathSegments();
        return (Intrinsics.m123810e(url.host(), "www.vrbo.com") && listEncodedPathSegments.size() > 1 && regex.m130253h(listEncodedPathSegments.get(0)) && Intrinsics.m123810e(listEncodedPathSegments.get(1), "trips")) ? url.newBuilder().removePathSegment(0).build() : url;
    }
}
