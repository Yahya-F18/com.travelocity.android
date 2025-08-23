package lw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SectionValue.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llw1/j;", "Llw1/f0;", "", "month", "day", "year", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lw1.j, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DobSectionValue extends AbstractC45496f0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer month;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer day;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer year;

    public DobSectionValue(Integer num, Integer num2, Integer num3) {
        super(null);
        this.month = num;
        this.day = num2;
        this.year = num3;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getDay() {
        return this.day;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getMonth() {
        return this.month;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getYear() {
        return this.year;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DobSectionValue)) {
            return false;
        }
        DobSectionValue dobSectionValue = (DobSectionValue) other;
        return Intrinsics.m123810e(this.month, dobSectionValue.month) && Intrinsics.m123810e(this.day, dobSectionValue.day) && Intrinsics.m123810e(this.year, dobSectionValue.year);
    }

    public int hashCode() {
        Integer num = this.month;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.day;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.year;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DobSectionValue(month=" + this.month + ", day=" + this.day + ", year=" + this.year + ")";
    }
}
