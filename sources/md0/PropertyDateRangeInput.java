package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyDateRangeInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lmd0/k03;", "", "Lmd0/fc0;", "checkInDate", "checkOutDate", "<init>", "(Lmd0/fc0;Lmd0/fc0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/fc0;Lmd0/fc0;)Lmd0/k03;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/fc0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/fc0;", "b", "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.k03, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PropertyDateRangeInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateInput checkInDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateInput checkOutDate;

    public PropertyDateRangeInput(@NotNull DateInput checkInDate, @NotNull DateInput checkOutDate) {
        Intrinsics.checkNotNullParameter(checkInDate, "checkInDate");
        Intrinsics.checkNotNullParameter(checkOutDate, "checkOutDate");
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    /* renamed from: b */
    public static /* synthetic */ PropertyDateRangeInput m152467b(PropertyDateRangeInput propertyDateRangeInput, DateInput dateInput, DateInput dateInput2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateInput = propertyDateRangeInput.checkInDate;
        }
        if ((i14 & 2) != 0) {
            dateInput2 = propertyDateRangeInput.checkOutDate;
        }
        return propertyDateRangeInput.m152468a(dateInput, dateInput2);
    }

    @NotNull
    /* renamed from: a */
    public final PropertyDateRangeInput m152468a(@NotNull DateInput checkInDate, @NotNull DateInput checkOutDate) {
        Intrinsics.checkNotNullParameter(checkInDate, "checkInDate");
        Intrinsics.checkNotNullParameter(checkOutDate, "checkOutDate");
        return new PropertyDateRangeInput(checkInDate, checkOutDate);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DateInput getCheckInDate() {
        return this.checkInDate;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DateInput getCheckOutDate() {
        return this.checkOutDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyDateRangeInput)) {
            return false;
        }
        PropertyDateRangeInput propertyDateRangeInput = (PropertyDateRangeInput) other;
        return Intrinsics.m123810e(this.checkInDate, propertyDateRangeInput.checkInDate) && Intrinsics.m123810e(this.checkOutDate, propertyDateRangeInput.checkOutDate);
    }

    public int hashCode() {
        return (this.checkInDate.hashCode() * 31) + this.checkOutDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyDateRangeInput(checkInDate=" + this.checkInDate + ", checkOutDate=" + this.checkOutDate + ")";
    }
}
