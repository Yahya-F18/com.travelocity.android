package ed3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSliderAttributes.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u0016\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\t\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u001a\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001e\u0010\u000e¨\u0006 "}, m122960d2 = {"Led3/a;", "", "", "startValueInString", "endValueInString", "", "startValueInFloat", "endValueInFloat", "startValueLabel", "endValueLabel", "sliderLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Float;", "e", "()Ljava/lang/Float;", "d", "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ed3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSRangeSliderContentDescription {

    /* renamed from: h */
    public static final int f87677h = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String startValueInString;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String endValueInString;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Float startValueInFloat;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Float endValueInFloat;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String startValueLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String endValueLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sliderLabel;

    public EGDSRangeSliderContentDescription(String str, String str2, Float f14, Float f15, @NotNull String startValueLabel, @NotNull String endValueLabel, @NotNull String sliderLabel) {
        Intrinsics.checkNotNullParameter(startValueLabel, "startValueLabel");
        Intrinsics.checkNotNullParameter(endValueLabel, "endValueLabel");
        Intrinsics.checkNotNullParameter(sliderLabel, "sliderLabel");
        this.startValueInString = str;
        this.endValueInString = str2;
        this.startValueInFloat = f14;
        this.endValueInFloat = f15;
        this.startValueLabel = startValueLabel;
        this.endValueLabel = endValueLabel;
        this.sliderLabel = sliderLabel;
    }

    /* renamed from: a, reason: from getter */
    public final Float getEndValueInFloat() {
        return this.endValueInFloat;
    }

    /* renamed from: b, reason: from getter */
    public final String getEndValueInString() {
        return this.endValueInString;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEndValueLabel() {
        return this.endValueLabel;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSliderLabel() {
        return this.sliderLabel;
    }

    /* renamed from: e, reason: from getter */
    public final Float getStartValueInFloat() {
        return this.startValueInFloat;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSRangeSliderContentDescription)) {
            return false;
        }
        EGDSRangeSliderContentDescription eGDSRangeSliderContentDescription = (EGDSRangeSliderContentDescription) other;
        return Intrinsics.m123810e(this.startValueInString, eGDSRangeSliderContentDescription.startValueInString) && Intrinsics.m123810e(this.endValueInString, eGDSRangeSliderContentDescription.endValueInString) && Intrinsics.m123810e(this.startValueInFloat, eGDSRangeSliderContentDescription.startValueInFloat) && Intrinsics.m123810e(this.endValueInFloat, eGDSRangeSliderContentDescription.endValueInFloat) && Intrinsics.m123810e(this.startValueLabel, eGDSRangeSliderContentDescription.startValueLabel) && Intrinsics.m123810e(this.endValueLabel, eGDSRangeSliderContentDescription.endValueLabel) && Intrinsics.m123810e(this.sliderLabel, eGDSRangeSliderContentDescription.sliderLabel);
    }

    /* renamed from: f, reason: from getter */
    public final String getStartValueInString() {
        return this.startValueInString;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getStartValueLabel() {
        return this.startValueLabel;
    }

    public int hashCode() {
        String str = this.startValueInString;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.endValueInString;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f14 = this.startValueInFloat;
        int iHashCode3 = (iHashCode2 + (f14 == null ? 0 : f14.hashCode())) * 31;
        Float f15 = this.endValueInFloat;
        return ((((((iHashCode3 + (f15 != null ? f15.hashCode() : 0)) * 31) + this.startValueLabel.hashCode()) * 31) + this.endValueLabel.hashCode()) * 31) + this.sliderLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSRangeSliderContentDescription(startValueInString=" + this.startValueInString + ", endValueInString=" + this.endValueInString + ", startValueInFloat=" + this.startValueInFloat + ", endValueInFloat=" + this.endValueInFloat + ", startValueLabel=" + this.startValueLabel + ", endValueLabel=" + this.endValueLabel + ", sliderLabel=" + this.sliderLabel + ")";
    }

    public /* synthetic */ EGDSRangeSliderContentDescription(String str, String str2, Float f14, Float f15, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : f14, (i14 & 8) != 0 ? null : f15, (i14 & 16) != 0 ? "" : str3, (i14 & 32) != 0 ? "" : str4, str5);
    }
}
