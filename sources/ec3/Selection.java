package ec3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectionState.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lec3/c;", "", "", "Ljava/time/LocalDate;", "dates", "", "startEndRangeSameDate", "<init>", "(Ljava/util/List;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Z)Lec3/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "getDates$annotations", "()V", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ec3.c, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class Selection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<LocalDate> dates;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean startEndRangeSameDate;

    /* JADX WARN: Multi-variable type inference failed */
    public Selection() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final Selection m72621a(@NotNull List<LocalDate> dates, boolean startEndRangeSameDate) {
        Intrinsics.checkNotNullParameter(dates, "dates");
        return new Selection(dates, startEndRangeSameDate);
    }

    @NotNull
    /* renamed from: b */
    public final List<LocalDate> m72622b() {
        return this.dates;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getStartEndRangeSameDate() {
        return this.startEndRangeSameDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Selection)) {
            return false;
        }
        Selection selection = (Selection) other;
        return Intrinsics.m123810e(this.dates, selection.dates) && this.startEndRangeSameDate == selection.startEndRangeSameDate;
    }

    public int hashCode() {
        return (this.dates.hashCode() * 31) + Boolean.hashCode(this.startEndRangeSameDate);
    }

    @NotNull
    public String toString() {
        return "Selection(dates=" + this.dates + ", startEndRangeSameDate=" + this.startEndRangeSameDate + ")";
    }

    public Selection(@NotNull List<LocalDate> dates, boolean z14) {
        Intrinsics.checkNotNullParameter(dates, "dates");
        this.dates = dates;
        this.startEndRangeSameDate = z14;
    }

    public /* synthetic */ Selection(List list, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? false : z14);
    }
}
