package com.expedia.flights.postAncillaryBooking;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchaseXPageIDInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R-\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/flights/postAncillaryBooking/HeaderAnalytics;", "", "<init>", "()V", "POST_PURCHASE_HEADER_VALUE_SUFFIX", "", "postPurchaseOperationHeaderMapping", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getPostPurchaseOperationHeaderMapping", "()Ljava/util/HashMap;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HeaderAnalytics {

    @NotNull
    public static final HeaderAnalytics INSTANCE = new HeaderAnalytics();

    @NotNull
    public static final String POST_PURCHASE_HEADER_VALUE_SUFFIX = "Flight Add-Ons,F,30";

    @NotNull
    private static final HashMap<String, String> postPurchaseOperationHeaderMapping = C41077t.m123592l(TuplesKt.m122991a("FlightsMerchHubLoaded", POST_PURCHASE_HEADER_VALUE_SUFFIX));
    public static final int $stable = 8;

    private HeaderAnalytics() {
    }

    @NotNull
    public final HashMap<String, String> getPostPurchaseOperationHeaderMapping() {
        return postPurchaseOperationHeaderMapping;
    }
}
