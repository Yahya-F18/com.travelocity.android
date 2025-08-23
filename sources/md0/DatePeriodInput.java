package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DatePeriodInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/ic0;", "", "Lma/w0;", "Lmd0/k10;", "bound", "", "length", "Lmd0/jc0;", "unit", "<init>", "(Lma/w0;ILmd0/jc0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/jc0;", "()Lmd0/jc0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ic0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DatePeriodInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<k10> bound;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int length;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final jc0 unit;

    /* JADX WARN: Multi-variable type inference failed */
    public DatePeriodInput(@NotNull AbstractC46506w0<? extends k10> bound, int i14, @NotNull jc0 unit) {
        Intrinsics.checkNotNullParameter(bound, "bound");
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.bound = bound;
        this.length = i14;
        this.unit = unit;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<k10> m151542a() {
        return this.bound;
    }

    /* renamed from: b, reason: from getter */
    public final int getLength() {
        return this.length;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final jc0 getUnit() {
        return this.unit;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatePeriodInput)) {
            return false;
        }
        DatePeriodInput datePeriodInput = (DatePeriodInput) other;
        return Intrinsics.m123810e(this.bound, datePeriodInput.bound) && this.length == datePeriodInput.length && this.unit == datePeriodInput.unit;
    }

    public int hashCode() {
        return (((this.bound.hashCode() * 31) + Integer.hashCode(this.length)) * 31) + this.unit.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatePeriodInput(bound=" + this.bound + ", length=" + this.length + ", unit=" + this.unit + ")";
    }
}
