package ed3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSliderAttributes.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Led3/c;", "", "", "valueInFloat", "", "valueInString", "valueLabel", "sliderLabel", "<init>", "(Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Float;", "b", "()Ljava/lang/Float;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ed3.c, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSSliderContentDescription {

    /* renamed from: e */
    public static final int f87686e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Float valueInFloat;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String valueInString;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String valueLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sliderLabel;

    public EGDSSliderContentDescription(Float f14, String str, @NotNull String valueLabel, @NotNull String sliderLabel) {
        Intrinsics.checkNotNullParameter(valueLabel, "valueLabel");
        Intrinsics.checkNotNullParameter(sliderLabel, "sliderLabel");
        this.valueInFloat = f14;
        this.valueInString = str;
        this.valueLabel = valueLabel;
        this.sliderLabel = sliderLabel;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getSliderLabel() {
        return this.sliderLabel;
    }

    /* renamed from: b, reason: from getter */
    public final Float getValueInFloat() {
        return this.valueInFloat;
    }

    /* renamed from: c, reason: from getter */
    public final String getValueInString() {
        return this.valueInString;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getValueLabel() {
        return this.valueLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSSliderContentDescription)) {
            return false;
        }
        EGDSSliderContentDescription eGDSSliderContentDescription = (EGDSSliderContentDescription) other;
        return Intrinsics.m123810e(this.valueInFloat, eGDSSliderContentDescription.valueInFloat) && Intrinsics.m123810e(this.valueInString, eGDSSliderContentDescription.valueInString) && Intrinsics.m123810e(this.valueLabel, eGDSSliderContentDescription.valueLabel) && Intrinsics.m123810e(this.sliderLabel, eGDSSliderContentDescription.sliderLabel);
    }

    public int hashCode() {
        Float f14 = this.valueInFloat;
        int iHashCode = (f14 == null ? 0 : f14.hashCode()) * 31;
        String str = this.valueInString;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.valueLabel.hashCode()) * 31) + this.sliderLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSSliderContentDescription(valueInFloat=" + this.valueInFloat + ", valueInString=" + this.valueInString + ", valueLabel=" + this.valueLabel + ", sliderLabel=" + this.sliderLabel + ")";
    }
}
