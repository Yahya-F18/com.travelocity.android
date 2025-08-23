package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchPreferencesInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/v91;", "", "Lma/w0;", "", "Lmd0/uz0;", "advancedFilters", "", "airline", "Lmd0/t11;", "cabinClass", "<init>", "(Lma/w0;Lma/w0;Lmd0/t11;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/t11;", "()Lmd0/t11;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.v91, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsSearchPreferencesInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<uz0>> advancedFilters;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> airline;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final t11 cabinClass;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsSearchPreferencesInput(@NotNull AbstractC46506w0<? extends List<? extends uz0>> advancedFilters, @NotNull AbstractC46506w0<String> airline, @NotNull t11 cabinClass) {
        Intrinsics.checkNotNullParameter(advancedFilters, "advancedFilters");
        Intrinsics.checkNotNullParameter(airline, "airline");
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        this.advancedFilters = advancedFilters;
        this.airline = airline;
        this.cabinClass = cabinClass;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<uz0>> m161062a() {
        return this.advancedFilters;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m161063b() {
        return this.airline;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final t11 getCabinClass() {
        return this.cabinClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSearchPreferencesInput)) {
            return false;
        }
        FlightsSearchPreferencesInput flightsSearchPreferencesInput = (FlightsSearchPreferencesInput) other;
        return Intrinsics.m123810e(this.advancedFilters, flightsSearchPreferencesInput.advancedFilters) && Intrinsics.m123810e(this.airline, flightsSearchPreferencesInput.airline) && this.cabinClass == flightsSearchPreferencesInput.cabinClass;
    }

    public int hashCode() {
        return (((this.advancedFilters.hashCode() * 31) + this.airline.hashCode()) * 31) + this.cabinClass.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSearchPreferencesInput(advancedFilters=" + this.advancedFilters + ", airline=" + this.airline + ", cabinClass=" + this.cabinClass + ")";
    }

    public /* synthetic */ FlightsSearchPreferencesInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, t11 t11Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, t11Var);
    }
}
