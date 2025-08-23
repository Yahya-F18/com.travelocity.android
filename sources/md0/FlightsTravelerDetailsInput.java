package md0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsTravelerDetailsInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/qd1;", "", "Lma/w0;", "", "", "ages", "count", "Lmd0/td1;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "<init>", "(Lma/w0;ILmd0/td1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/td1;", "()Lmd0/td1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.qd1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsTravelerDetailsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<Integer>> ages;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int count;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final td1 travelerType;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsTravelerDetailsInput(@NotNull AbstractC46506w0<? extends List<Integer>> ages, int i14, @NotNull td1 travelerType) {
        Intrinsics.checkNotNullParameter(ages, "ages");
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        this.ages = ages;
        this.count = i14;
        this.travelerType = travelerType;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<Integer>> m156148a() {
        return this.ages;
    }

    /* renamed from: b, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final td1 getTravelerType() {
        return this.travelerType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsTravelerDetailsInput)) {
            return false;
        }
        FlightsTravelerDetailsInput flightsTravelerDetailsInput = (FlightsTravelerDetailsInput) other;
        return Intrinsics.m123810e(this.ages, flightsTravelerDetailsInput.ages) && this.count == flightsTravelerDetailsInput.count && this.travelerType == flightsTravelerDetailsInput.travelerType;
    }

    public int hashCode() {
        return (((this.ages.hashCode() * 31) + Integer.hashCode(this.count)) * 31) + this.travelerType.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsTravelerDetailsInput(ages=" + this.ages + ", count=" + this.count + ", travelerType=" + this.travelerType + ")";
    }

    public /* synthetic */ FlightsTravelerDetailsInput(AbstractC46506w0 abstractC46506w0, int i14, td1 td1Var, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, i14, td1Var);
    }
}
