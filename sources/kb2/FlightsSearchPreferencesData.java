package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchCriteria.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lkb2/s;", "", "", "Lkb2/p;", "advancedFilters", "", "airline", "Lkb2/q;", "cabinClass", "<init>", "(Ljava/util/List;Ljava/lang/String;Lkb2/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkb2/q;", "()Lkb2/q;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.s, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsSearchPreferencesData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<EnumC39100p> advancedFilters;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String airline;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC39103q cabinClass;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsSearchPreferencesData(List<? extends EnumC39100p> list, String str, @NotNull EnumC39103q cabinClass) {
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        this.advancedFilters = list;
        this.airline = str;
        this.cabinClass = cabinClass;
    }

    /* renamed from: a */
    public final List<EnumC39100p> m116820a() {
        return this.advancedFilters;
    }

    /* renamed from: b, reason: from getter */
    public final String getAirline() {
        return this.airline;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC39103q getCabinClass() {
        return this.cabinClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSearchPreferencesData)) {
            return false;
        }
        FlightsSearchPreferencesData flightsSearchPreferencesData = (FlightsSearchPreferencesData) other;
        return Intrinsics.m123810e(this.advancedFilters, flightsSearchPreferencesData.advancedFilters) && Intrinsics.m123810e(this.airline, flightsSearchPreferencesData.airline) && this.cabinClass == flightsSearchPreferencesData.cabinClass;
    }

    public int hashCode() {
        List<EnumC39100p> list = this.advancedFilters;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.airline;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.cabinClass.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSearchPreferencesData(advancedFilters=" + this.advancedFilters + ", airline=" + this.airline + ", cabinClass=" + this.cabinClass + ")";
    }
}
