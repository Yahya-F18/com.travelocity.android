package com.expedia.bookings.sdui.deeplink;

import com.activeandroid.Configuration;
import com.expedia.bookings.deeplink.DeepLink;
import com.expedia.bookings.deeplink.DeepLinkParser;
import com.expedia.bookings.deeplink.ExternalDeepLink;
import com.expedia.bookings.deeplink.TripsBookingSearchWebDeeplink;
import com.expedia.bookings.deeplink.WebDeepLink;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/deeplink/TripsDeepLinkParser;", "Lcom/expedia/bookings/deeplink/DeepLinkParser;", "deepLinkFactory", "Lcom/expedia/bookings/sdui/deeplink/TripsDeepLinkFactory;", "<init>", "(Lcom/expedia/bookings/sdui/deeplink/TripsDeepLinkFactory;)V", "parseDeepLink", "Lcom/expedia/bookings/deeplink/DeepLink;", "url", "Lokhttp3/HttpUrl;", "isFromSEODeepLink", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsDeepLinkParser implements DeepLinkParser {
    public static final int $stable = 8;

    @NotNull
    private final TripsDeepLinkFactory deepLinkFactory;

    public TripsDeepLinkParser(@NotNull TripsDeepLinkFactory deepLinkFactory) {
        Intrinsics.checkNotNullParameter(deepLinkFactory, "deepLinkFactory");
        this.deepLinkFactory = deepLinkFactory;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkParser
    @NotNull
    public DeepLink parseDeepLink(@NotNull HttpUrl url, boolean isFromSEODeepLink) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.m123810e(url.queryParameter(Configuration.SQL_PARSER_LEGACY), InterfaceC20301b.a.f69438p) || C41405k.m130421z(url.getUrl(), ".pdf", false, 2, null)) {
            return new WebDeepLink(url.getUrl(), null, 2, null);
        }
        String strQueryParameter = url.queryParameter("tripsSandbox");
        return (strQueryParameter == null || strQueryParameter.length() == 0) ? (StringsKt.m130301U(url.encodedPath(), "airline/v1/checkin", false, 2, null) || StringsKt.m130301U(url.encodedPath(), "airline/checkin", false, 2, null)) ? new ExternalDeepLink(url.getUrl()) : this.deepLinkFactory.create(url) : new TripsBookingSearchWebDeeplink(url.getUrl());
    }
}
