package zq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingRangeField.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lzq2/t0;", "", "", "minLabel", "", "minValue", "maxLabel", "maxValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "I", "d", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq2.t0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ShoppingPriceRange {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String minLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int minValue;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String maxLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int maxValue;

    public ShoppingPriceRange() {
        this(null, 0, null, 0, 15, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getMaxLabel() {
        return this.maxLabel;
    }

    /* renamed from: b, reason: from getter */
    public final int getMaxValue() {
        return this.maxValue;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMinLabel() {
        return this.minLabel;
    }

    /* renamed from: d, reason: from getter */
    public final int getMinValue() {
        return this.minValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingPriceRange)) {
            return false;
        }
        ShoppingPriceRange shoppingPriceRange = (ShoppingPriceRange) other;
        return Intrinsics.m123810e(this.minLabel, shoppingPriceRange.minLabel) && this.minValue == shoppingPriceRange.minValue && Intrinsics.m123810e(this.maxLabel, shoppingPriceRange.maxLabel) && this.maxValue == shoppingPriceRange.maxValue;
    }

    public int hashCode() {
        return (((((this.minLabel.hashCode() * 31) + Integer.hashCode(this.minValue)) * 31) + this.maxLabel.hashCode()) * 31) + Integer.hashCode(this.maxValue);
    }

    @NotNull
    public String toString() {
        return "ShoppingPriceRange(minLabel=" + this.minLabel + ", minValue=" + this.minValue + ", maxLabel=" + this.maxLabel + ", maxValue=" + this.maxValue + ")";
    }

    public ShoppingPriceRange(@NotNull String minLabel, int i14, @NotNull String maxLabel, int i15) {
        Intrinsics.checkNotNullParameter(minLabel, "minLabel");
        Intrinsics.checkNotNullParameter(maxLabel, "maxLabel");
        this.minLabel = minLabel;
        this.minValue = i14;
        this.maxLabel = maxLabel;
        this.maxValue = i15;
    }

    public /* synthetic */ ShoppingPriceRange(String str, int i14, String str2, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? "" : str, (i16 & 2) != 0 ? Integer.MIN_VALUE : i14, (i16 & 4) != 0 ? "" : str2, (i16 & 8) != 0 ? Integer.MIN_VALUE : i15);
    }
}
