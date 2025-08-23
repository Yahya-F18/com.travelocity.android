package zg2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.DateRangeInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyPriceSummaryDateSelector.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzg2/c;", "", "", "startDateString", "endDateString", "Lmd0/lc0;", "dateRangeInput", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/lc0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmd0/lc0;", "()Lmd0/lc0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zg2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DateSubmitData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String startDateString;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String endDateString;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final DateRangeInput dateRangeInput;

    public DateSubmitData(@NotNull String startDateString, @NotNull String endDateString, DateRangeInput dateRangeInput) {
        Intrinsics.checkNotNullParameter(startDateString, "startDateString");
        Intrinsics.checkNotNullParameter(endDateString, "endDateString");
        this.startDateString = startDateString;
        this.endDateString = endDateString;
        this.dateRangeInput = dateRangeInput;
    }

    /* renamed from: a, reason: from getter */
    public final DateRangeInput getDateRangeInput() {
        return this.dateRangeInput;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEndDateString() {
        return this.endDateString;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getStartDateString() {
        return this.startDateString;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateSubmitData)) {
            return false;
        }
        DateSubmitData dateSubmitData = (DateSubmitData) other;
        return Intrinsics.m123810e(this.startDateString, dateSubmitData.startDateString) && Intrinsics.m123810e(this.endDateString, dateSubmitData.endDateString) && Intrinsics.m123810e(this.dateRangeInput, dateSubmitData.dateRangeInput);
    }

    public int hashCode() {
        int iHashCode = ((this.startDateString.hashCode() * 31) + this.endDateString.hashCode()) * 31;
        DateRangeInput dateRangeInput = this.dateRangeInput;
        return iHashCode + (dateRangeInput == null ? 0 : dateRangeInput.hashCode());
    }

    @NotNull
    public String toString() {
        return "DateSubmitData(startDateString=" + this.startDateString + ", endDateString=" + this.endDateString + ", dateRangeInput=" + this.dateRangeInput + ")";
    }
}
