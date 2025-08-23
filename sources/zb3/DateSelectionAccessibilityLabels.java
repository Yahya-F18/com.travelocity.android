package zb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSCalendarAttributes.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lzb3/c;", "", "", "selectableAccessibilityLabel", "unselectableAccessibilityLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.c, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class DateSelectionAccessibilityLabels {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String selectableAccessibilityLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String unselectableAccessibilityLabel;

    /* JADX WARN: Multi-variable type inference failed */
    public DateSelectionAccessibilityLabels() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final String getSelectableAccessibilityLabel() {
        return this.selectableAccessibilityLabel;
    }

    /* renamed from: b, reason: from getter */
    public final String getUnselectableAccessibilityLabel() {
        return this.unselectableAccessibilityLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateSelectionAccessibilityLabels)) {
            return false;
        }
        DateSelectionAccessibilityLabels dateSelectionAccessibilityLabels = (DateSelectionAccessibilityLabels) other;
        return Intrinsics.m123810e(this.selectableAccessibilityLabel, dateSelectionAccessibilityLabels.selectableAccessibilityLabel) && Intrinsics.m123810e(this.unselectableAccessibilityLabel, dateSelectionAccessibilityLabels.unselectableAccessibilityLabel);
    }

    public int hashCode() {
        String str = this.selectableAccessibilityLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.unselectableAccessibilityLabel;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DateSelectionAccessibilityLabels(selectableAccessibilityLabel=" + this.selectableAccessibilityLabel + ", unselectableAccessibilityLabel=" + this.unselectableAccessibilityLabel + ")";
    }

    public DateSelectionAccessibilityLabels(String str, String str2) {
        this.selectableAccessibilityLabel = str;
        this.unselectableAccessibilityLabel = str2;
    }

    public /* synthetic */ DateSelectionAccessibilityLabels(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
    }
}
