package com.expedia.bookings.analytics;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p587rx.APIClientAnalytics;
import p587rx.APIClientSideErrorRepresentationDialog;

/* compiled from: AnalyticsGraphqlExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lrx/e$c;", "", "Lkotlin/Pair;", "", "toAnalytics", "(Lrx/e$c;)Ljava/util/List;", "Lrx/c;", "(Lrx/c;)Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AnalyticsGraphqlExtensionsKt {
    @NotNull
    public static final List<Pair<String, String>> toAnalytics(@NotNull APIClientSideErrorRepresentationDialog.DisplayAnalytics displayAnalytics) {
        Intrinsics.checkNotNullParameter(displayAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(displayAnalytics.getReferrerId(), displayAnalytics.getEvent()));
    }

    @NotNull
    public static final List<Pair<String, String>> toAnalytics(@NotNull APIClientAnalytics aPIClientAnalytics) {
        Intrinsics.checkNotNullParameter(aPIClientAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(aPIClientAnalytics.getReferrerId(), aPIClientAnalytics.getLinkName()));
    }
}
