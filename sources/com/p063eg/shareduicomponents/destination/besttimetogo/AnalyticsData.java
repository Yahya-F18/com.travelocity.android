package com.p063eg.shareduicomponents.destination.besttimetogo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ly1.ExternalDestinationAnalyticsData;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import tz2.InterfaceC74590v;

/* compiled from: DestinationBestTimeToGoGraph.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/eg/shareduicomponents/destination/besttimetogo/a;", "", "Ltz2/v;", "tracking", "", "Ldn/k2;", "analyticsList", "Lly1/f0;", "externalAnalyticsData", "<init>", "(Ltz2/v;Ljava/util/List;Lly1/f0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltz2/v;", "b", "Ljava/util/List;", "()Ljava/util/List;", "Lly1/f0;", "()Lly1/f0;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.destination.besttimetogo.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AnalyticsData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DestinationRecommendationAnalytics> analyticsList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ExternalDestinationAnalyticsData externalAnalyticsData;

    public AnalyticsData(@NotNull InterfaceC74590v tracking, @NotNull List<DestinationRecommendationAnalytics> analyticsList, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        this.tracking = tracking;
        this.analyticsList = analyticsList;
        this.externalAnalyticsData = externalDestinationAnalyticsData;
    }

    @NotNull
    /* renamed from: a */
    public final List<DestinationRecommendationAnalytics> m36122a() {
        return this.analyticsList;
    }

    /* renamed from: b, reason: from getter */
    public final ExternalDestinationAnalyticsData getExternalAnalyticsData() {
        return this.externalAnalyticsData;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final InterfaceC74590v getTracking() {
        return this.tracking;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsData)) {
            return false;
        }
        AnalyticsData analyticsData = (AnalyticsData) other;
        return Intrinsics.m123810e(this.tracking, analyticsData.tracking) && Intrinsics.m123810e(this.analyticsList, analyticsData.analyticsList) && Intrinsics.m123810e(this.externalAnalyticsData, analyticsData.externalAnalyticsData);
    }

    public int hashCode() {
        int iHashCode = ((this.tracking.hashCode() * 31) + this.analyticsList.hashCode()) * 31;
        ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.externalAnalyticsData;
        return iHashCode + (externalDestinationAnalyticsData == null ? 0 : externalDestinationAnalyticsData.hashCode());
    }

    @NotNull
    public String toString() {
        return "AnalyticsData(tracking=" + this.tracking + ", analyticsList=" + this.analyticsList + ", externalAnalyticsData=" + this.externalAnalyticsData + ")";
    }
}
