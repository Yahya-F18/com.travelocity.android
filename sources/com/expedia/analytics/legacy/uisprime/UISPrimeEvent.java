package com.expedia.analytics.legacy.uisprime;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeEvent.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISPrimeEvent;", "", "name", "", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/Double;)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Double;)Lcom/expedia/analytics/legacy/uisprime/UISPrimeEvent;", "equals", "", "other", "hashCode", "", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UISPrimeEvent {

    @NotNull
    private final String name;
    private final Double value;

    public UISPrimeEvent(@NotNull String name, Double d14) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.value = d14;
    }

    public static /* synthetic */ UISPrimeEvent copy$default(UISPrimeEvent uISPrimeEvent, String str, Double d14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = uISPrimeEvent.name;
        }
        if ((i14 & 2) != 0) {
            d14 = uISPrimeEvent.value;
        }
        return uISPrimeEvent.copy(str, d14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    @NotNull
    public final UISPrimeEvent copy(@NotNull String name, Double value) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new UISPrimeEvent(name, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISPrimeEvent)) {
            return false;
        }
        UISPrimeEvent uISPrimeEvent = (UISPrimeEvent) other;
        return Intrinsics.m123810e(this.name, uISPrimeEvent.name) && Intrinsics.m123810e(this.value, uISPrimeEvent.value);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final Double getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        Double d14 = this.value;
        return iHashCode + (d14 == null ? 0 : d14.hashCode());
    }

    @NotNull
    public String toString() {
        return "UISPrimeEvent(name=" + this.name + ", value=" + this.value + ")";
    }
}
