package com.expedia.bookings.extensions;

import com.expedia.bookings.utils.CurrentDomainSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;

/* compiled from: RequestExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0006"}, m122960d2 = {"destinedForExpediaDomain", "", "Lokhttp3/Request;", "currentDomainSource", "Lcom/expedia/bookings/utils/CurrentDomainSource;", "destinedForMediaDomain", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RequestExtensionsKt {
    public static final boolean destinedForExpediaDomain(@NotNull Request request, @NotNull CurrentDomainSource currentDomainSource) {
        Intrinsics.checkNotNullParameter(request, "<this>");
        Intrinsics.checkNotNullParameter(currentDomainSource, "currentDomainSource");
        String strHost = request.url().host();
        return C41405k.m130413P(strHost, "apim.", false, 2, null) || StringsKt.m130301U(currentDomainSource.currentDomain(), strHost, false, 2, null) || StringsKt.m130301U(strHost, "www.expedia.com", false, 2, null);
    }

    public static final boolean destinedForMediaDomain(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "<this>");
        return C41405k.m130413P(request.url().host(), "media.", false, 2, null);
    }
}
