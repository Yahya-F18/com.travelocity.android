package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.t11;
import md0.uz0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchPreferencesInputType.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lre/qw;", "Lma/m0;", "", "Lmd0/uz0;", "advancedFilters", "", "airline", "Lmd0/t11;", "cabinClass", "<init>", "(Ljava/util/List;Ljava/lang/String;Lmd0/t11;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Lmd0/t11;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/t11;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.qw, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class FlightsSearchPreferencesInputType implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<uz0> advancedFilters;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String airline;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final t11 cabinClass;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsSearchPreferencesInputType(List<? extends uz0> list, String str, @NotNull t11 cabinClass) {
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        this.advancedFilters = list;
        this.airline = str;
        this.cabinClass = cabinClass;
    }

    /* renamed from: a */
    public final List<uz0> m202567a() {
        return this.advancedFilters;
    }

    /* renamed from: b, reason: from getter */
    public final String getAirline() {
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
        if (!(other instanceof FlightsSearchPreferencesInputType)) {
            return false;
        }
        FlightsSearchPreferencesInputType flightsSearchPreferencesInputType = (FlightsSearchPreferencesInputType) other;
        return Intrinsics.m123810e(this.advancedFilters, flightsSearchPreferencesInputType.advancedFilters) && Intrinsics.m123810e(this.airline, flightsSearchPreferencesInputType.airline) && this.cabinClass == flightsSearchPreferencesInputType.cabinClass;
    }

    public int hashCode() {
        List<uz0> list = this.advancedFilters;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.airline;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.cabinClass.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSearchPreferencesInputType(advancedFilters=" + this.advancedFilters + ", airline=" + this.airline + ", cabinClass=" + this.cabinClass + ")";
    }
}
