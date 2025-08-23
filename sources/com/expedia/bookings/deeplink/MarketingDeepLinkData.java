package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MarketingDeepLinkData.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;", "", "<init>", "()V", "referrerQueryParams", "", "setReferrerQueryParams", "", "queryParams", "getReferrerQueryParams", "clearData", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MarketingDeepLinkData {

    @NotNull
    private String referrerQueryParams = "";

    public final void clearData() {
        this.referrerQueryParams = "";
    }

    @NotNull
    public final String getReferrerQueryParams() {
        return this.referrerQueryParams;
    }

    public final void setReferrerQueryParams(@NotNull String queryParams) {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        this.referrerQueryParams = queryParams;
    }
}
