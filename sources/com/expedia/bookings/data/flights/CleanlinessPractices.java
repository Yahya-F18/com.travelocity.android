package com.expedia.bookings.data.flights;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CovidHygiene.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/CleanlinessPractices;", "", "cleanlinessLabel", "Lcom/expedia/bookings/data/flights/CleanlinessLabel;", "cleanlinessSubLabel", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Lcom/expedia/bookings/data/flights/CleanlinessLabel;Ljava/lang/String;Ljava/lang/String;)V", "getCleanlinessLabel", "()Lcom/expedia/bookings/data/flights/CleanlinessLabel;", "getCleanlinessSubLabel", "()Ljava/lang/String;", "getAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CleanlinessPractices {
    private final String accessibility;

    @NotNull
    private final CleanlinessLabel cleanlinessLabel;
    private final String cleanlinessSubLabel;

    public CleanlinessPractices(@NotNull CleanlinessLabel cleanlinessLabel, String str, String str2) {
        Intrinsics.checkNotNullParameter(cleanlinessLabel, "cleanlinessLabel");
        this.cleanlinessLabel = cleanlinessLabel;
        this.cleanlinessSubLabel = str;
        this.accessibility = str2;
    }

    public static /* synthetic */ CleanlinessPractices copy$default(CleanlinessPractices cleanlinessPractices, CleanlinessLabel cleanlinessLabel, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            cleanlinessLabel = cleanlinessPractices.cleanlinessLabel;
        }
        if ((i14 & 2) != 0) {
            str = cleanlinessPractices.cleanlinessSubLabel;
        }
        if ((i14 & 4) != 0) {
            str2 = cleanlinessPractices.accessibility;
        }
        return cleanlinessPractices.copy(cleanlinessLabel, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CleanlinessLabel getCleanlinessLabel() {
        return this.cleanlinessLabel;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCleanlinessSubLabel() {
        return this.cleanlinessSubLabel;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final CleanlinessPractices copy(@NotNull CleanlinessLabel cleanlinessLabel, String cleanlinessSubLabel, String accessibility) {
        Intrinsics.checkNotNullParameter(cleanlinessLabel, "cleanlinessLabel");
        return new CleanlinessPractices(cleanlinessLabel, cleanlinessSubLabel, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CleanlinessPractices)) {
            return false;
        }
        CleanlinessPractices cleanlinessPractices = (CleanlinessPractices) other;
        return Intrinsics.m123810e(this.cleanlinessLabel, cleanlinessPractices.cleanlinessLabel) && Intrinsics.m123810e(this.cleanlinessSubLabel, cleanlinessPractices.cleanlinessSubLabel) && Intrinsics.m123810e(this.accessibility, cleanlinessPractices.accessibility);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final CleanlinessLabel getCleanlinessLabel() {
        return this.cleanlinessLabel;
    }

    public final String getCleanlinessSubLabel() {
        return this.cleanlinessSubLabel;
    }

    public int hashCode() {
        int iHashCode = this.cleanlinessLabel.hashCode() * 31;
        String str = this.cleanlinessSubLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibility;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CleanlinessPractices(cleanlinessLabel=" + this.cleanlinessLabel + ", cleanlinessSubLabel=" + this.cleanlinessSubLabel + ", accessibility=" + this.accessibility + ")";
    }
}
