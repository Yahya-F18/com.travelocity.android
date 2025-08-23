package ie;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: RangeValue.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\n¨\u0006\u001c"}, m122960d2 = {"Lie/t0;", "Lma/m0;", "", "id", "", "min", "max", "<init>", "(Ljava/lang/String;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;II)Lie/t0;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "I", "g", PhoneLaunchActivity.TAG, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie.t0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class RangeValue implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int min;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int max;

    public RangeValue(@NotNull String id4, int i14, int i15) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.id = id4;
        this.min = i14;
        this.max = i15;
    }

    /* renamed from: d */
    public static /* synthetic */ RangeValue m101689d(RangeValue rangeValue, String str, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = rangeValue.id;
        }
        if ((i16 & 2) != 0) {
            i14 = rangeValue.min;
        }
        if ((i16 & 4) != 0) {
            i15 = rangeValue.max;
        }
        return rangeValue.m101692c(str, i14, i15);
    }

    /* renamed from: a, reason: from getter */
    public final int getMin() {
        return this.min;
    }

    /* renamed from: b, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    @NotNull
    /* renamed from: c */
    public final RangeValue m101692c(@NotNull String id4, int min, int max) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new RangeValue(id4, min, max);
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RangeValue)) {
            return false;
        }
        RangeValue rangeValue = (RangeValue) other;
        return Intrinsics.m123810e(this.id, rangeValue.id) && this.min == rangeValue.min && this.max == rangeValue.max;
    }

    /* renamed from: f */
    public final int m101694f() {
        return this.max;
    }

    /* renamed from: g */
    public final int m101695g() {
        return this.min;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + Integer.hashCode(this.min)) * 31) + Integer.hashCode(this.max);
    }

    @NotNull
    public String toString() {
        return "RangeValue(id=" + this.id + ", min=" + this.min + ", max=" + this.max + ")";
    }
}
