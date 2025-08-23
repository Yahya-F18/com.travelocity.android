package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivitySearchCriteriaDateRangeInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lmd0/j4;", "", "Lmd0/fc0;", "endDate", "startDate", "<init>", "(Lmd0/fc0;Lmd0/fc0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/fc0;", "()Lmd0/fc0;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.j4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ActivitySearchCriteriaDateRangeInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateInput endDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateInput startDate;

    public ActivitySearchCriteriaDateRangeInput(@NotNull DateInput endDate, @NotNull DateInput startDate) {
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        this.endDate = endDate;
        this.startDate = startDate;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final DateInput getEndDate() {
        return this.endDate;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DateInput getStartDate() {
        return this.startDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivitySearchCriteriaDateRangeInput)) {
            return false;
        }
        ActivitySearchCriteriaDateRangeInput activitySearchCriteriaDateRangeInput = (ActivitySearchCriteriaDateRangeInput) other;
        return Intrinsics.m123810e(this.endDate, activitySearchCriteriaDateRangeInput.endDate) && Intrinsics.m123810e(this.startDate, activitySearchCriteriaDateRangeInput.startDate);
    }

    public int hashCode() {
        return (this.endDate.hashCode() * 31) + this.startDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivitySearchCriteriaDateRangeInput(endDate=" + this.endDate + ", startDate=" + this.startDate + ")";
    }
}
