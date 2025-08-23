package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsGraphPoint.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lrx/z3;", "Lma/m0;", "", "value", "offsetHorizontal", "", "normalizedValue", "<init>", "(IID)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "D", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()D", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.z3, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsGraphPoint implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int value;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int offsetHorizontal;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final double normalizedValue;

    public APIPriceInsightsGraphPoint(int i14, int i15, double d14) {
        this.value = i14;
        this.offsetHorizontal = i15;
        this.normalizedValue = d14;
    }

    /* renamed from: a, reason: from getter */
    public final double getNormalizedValue() {
        return this.normalizedValue;
    }

    /* renamed from: b, reason: from getter */
    public final int getOffsetHorizontal() {
        return this.offsetHorizontal;
    }

    /* renamed from: c, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsGraphPoint)) {
            return false;
        }
        APIPriceInsightsGraphPoint aPIPriceInsightsGraphPoint = (APIPriceInsightsGraphPoint) other;
        return this.value == aPIPriceInsightsGraphPoint.value && this.offsetHorizontal == aPIPriceInsightsGraphPoint.offsetHorizontal && Double.compare(this.normalizedValue, aPIPriceInsightsGraphPoint.normalizedValue) == 0;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.value) * 31) + Integer.hashCode(this.offsetHorizontal)) * 31) + Double.hashCode(this.normalizedValue);
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsGraphPoint(value=" + this.value + ", offsetHorizontal=" + this.offsetHorizontal + ", normalizedValue=" + this.normalizedValue + ")";
    }
}
