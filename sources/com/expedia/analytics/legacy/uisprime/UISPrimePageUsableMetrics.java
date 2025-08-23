package com.expedia.analytics.legacy.uisprime;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimePageUsableMetrics.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISPrimePageUsableMetrics;", "", "markName", "", "markValue", "", "<init>", "(Ljava/lang/String;D)V", "getMarkName", "()Ljava/lang/String;", "getMarkValue", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UISPrimePageUsableMetrics {

    @NotNull
    private final String markName;
    private final double markValue;

    public UISPrimePageUsableMetrics(@NotNull String markName, double d14) {
        Intrinsics.checkNotNullParameter(markName, "markName");
        this.markName = markName;
        this.markValue = d14;
    }

    public static /* synthetic */ UISPrimePageUsableMetrics copy$default(UISPrimePageUsableMetrics uISPrimePageUsableMetrics, String str, double d14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = uISPrimePageUsableMetrics.markName;
        }
        if ((i14 & 2) != 0) {
            d14 = uISPrimePageUsableMetrics.markValue;
        }
        return uISPrimePageUsableMetrics.copy(str, d14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getMarkName() {
        return this.markName;
    }

    /* renamed from: component2, reason: from getter */
    public final double getMarkValue() {
        return this.markValue;
    }

    @NotNull
    public final UISPrimePageUsableMetrics copy(@NotNull String markName, double markValue) {
        Intrinsics.checkNotNullParameter(markName, "markName");
        return new UISPrimePageUsableMetrics(markName, markValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISPrimePageUsableMetrics)) {
            return false;
        }
        UISPrimePageUsableMetrics uISPrimePageUsableMetrics = (UISPrimePageUsableMetrics) other;
        return Intrinsics.m123810e(this.markName, uISPrimePageUsableMetrics.markName) && Double.compare(this.markValue, uISPrimePageUsableMetrics.markValue) == 0;
    }

    @NotNull
    public final String getMarkName() {
        return this.markName;
    }

    public final double getMarkValue() {
        return this.markValue;
    }

    public int hashCode() {
        return (this.markName.hashCode() * 31) + Double.hashCode(this.markValue);
    }

    @NotNull
    public String toString() {
        return "UISPrimePageUsableMetrics(markName=" + this.markName + ", markValue=" + this.markValue + ")";
    }

    public /* synthetic */ UISPrimePageUsableMetrics(String str, double d14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "Page Usable" : str, d14);
    }
}
