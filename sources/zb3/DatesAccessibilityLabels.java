package zb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSCalendarAttributes.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzb3/d;", "", "Lzb3/b;", "dateRangeAccessibilityLabels", "", "singleDateAccessibilityLabel", "Lzb3/c;", "dateSelectionAccessibilityLabels", "<init>", "(Lzb3/b;Ljava/lang/String;Lzb3/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzb3/b;", "()Lzb3/b;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzb3/c;", "()Lzb3/c;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zb3.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class DatesAccessibilityLabels {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateRangeAccessibilityLabels dateRangeAccessibilityLabels;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String singleDateAccessibilityLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateSelectionAccessibilityLabels dateSelectionAccessibilityLabels;

    public DatesAccessibilityLabels() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final DateRangeAccessibilityLabels getDateRangeAccessibilityLabels() {
        return this.dateRangeAccessibilityLabels;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DateSelectionAccessibilityLabels getDateSelectionAccessibilityLabels() {
        return this.dateSelectionAccessibilityLabels;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSingleDateAccessibilityLabel() {
        return this.singleDateAccessibilityLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatesAccessibilityLabels)) {
            return false;
        }
        DatesAccessibilityLabels datesAccessibilityLabels = (DatesAccessibilityLabels) other;
        return Intrinsics.m123810e(this.dateRangeAccessibilityLabels, datesAccessibilityLabels.dateRangeAccessibilityLabels) && Intrinsics.m123810e(this.singleDateAccessibilityLabel, datesAccessibilityLabels.singleDateAccessibilityLabel) && Intrinsics.m123810e(this.dateSelectionAccessibilityLabels, datesAccessibilityLabels.dateSelectionAccessibilityLabels);
    }

    public int hashCode() {
        return (((this.dateRangeAccessibilityLabels.hashCode() * 31) + this.singleDateAccessibilityLabel.hashCode()) * 31) + this.dateSelectionAccessibilityLabels.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatesAccessibilityLabels(dateRangeAccessibilityLabels=" + this.dateRangeAccessibilityLabels + ", singleDateAccessibilityLabel=" + this.singleDateAccessibilityLabel + ", dateSelectionAccessibilityLabels=" + this.dateSelectionAccessibilityLabels + ")";
    }

    public DatesAccessibilityLabels(@NotNull DateRangeAccessibilityLabels dateRangeAccessibilityLabels, @NotNull String singleDateAccessibilityLabel, @NotNull DateSelectionAccessibilityLabels dateSelectionAccessibilityLabels) {
        Intrinsics.checkNotNullParameter(dateRangeAccessibilityLabels, "dateRangeAccessibilityLabels");
        Intrinsics.checkNotNullParameter(singleDateAccessibilityLabel, "singleDateAccessibilityLabel");
        Intrinsics.checkNotNullParameter(dateSelectionAccessibilityLabels, "dateSelectionAccessibilityLabels");
        this.dateRangeAccessibilityLabels = dateRangeAccessibilityLabels;
        this.singleDateAccessibilityLabel = singleDateAccessibilityLabel;
        this.dateSelectionAccessibilityLabels = dateSelectionAccessibilityLabels;
    }

    public /* synthetic */ DatesAccessibilityLabels(DateRangeAccessibilityLabels dateRangeAccessibilityLabels, String str, DateSelectionAccessibilityLabels dateSelectionAccessibilityLabels, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new DateRangeAccessibilityLabels(null, null, 3, null) : dateRangeAccessibilityLabels, (i14 & 2) != 0 ? "" : str, (i14 & 4) != 0 ? new DateSelectionAccessibilityLabels(null, null, 3, null) : dateSelectionAccessibilityLabels);
    }
}
