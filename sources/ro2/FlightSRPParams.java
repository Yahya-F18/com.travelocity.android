package ro2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.FlightSearchCriteriaInput;
import md0.FlightsSearchPreferencesInput;
import md0.PrimaryFlightCriteriaInput;
import md0.TravelerDetailsInput;
import md0.ak2;
import md0.fp3;
import md0.ud1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSRPParams.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010\u0018R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\u001fR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b)\u0010\u001fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b*\u0010\u001fR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b8\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u001fR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lro2/c;", "", "Lmd0/ud1;", "flightsTripType", "", "cabinClass", "", "adults", "", "children", "infantsInSeat", "infantsOnLap", "Lro2/h;", "legs", "Lmd0/ak2;", "packageType", "<init>", "(Lmd0/ud1;Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lmd0/ak2;)V", "Lmd0/uy0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/uy0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/dp3;", "j", "()Ljava/util/List;", "Lmd0/ud1;", "e", "()Lmd0/ud1;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "Ljava/util/List;", PhoneLaunchActivity.TAG, "g", "h", "Lmd0/ak2;", "i", "()Lmd0/ak2;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ro2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FlightSRPParams {

    /* renamed from: i */
    public static final int f264196i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ud1 flightsTripType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String cabinClass;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int adults;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> children;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> infantsInSeat;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> infantsOnLap;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<LegData> legs;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ak2 packageType;

    public FlightSRPParams(@NotNull ud1 flightsTripType, @NotNull String cabinClass, int i14, @NotNull List<Integer> children, @NotNull List<Integer> infantsInSeat, @NotNull List<Integer> infantsOnLap, @NotNull List<LegData> legs, ak2 ak2Var) {
        Intrinsics.checkNotNullParameter(flightsTripType, "flightsTripType");
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(infantsInSeat, "infantsInSeat");
        Intrinsics.checkNotNullParameter(infantsOnLap, "infantsOnLap");
        Intrinsics.checkNotNullParameter(legs, "legs");
        this.flightsTripType = flightsTripType;
        this.cabinClass = cabinClass;
        this.adults = i14;
        this.children = children;
        this.infantsInSeat = infantsInSeat;
        this.infantsOnLap = infantsOnLap;
        this.legs = legs;
        this.packageType = ak2Var;
    }

    @NotNull
    /* renamed from: a */
    public final FlightSearchCriteriaInput m206368a() {
        List<LegData> list = this.legs;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C65775i.m206401a((LegData) it.next()));
        }
        return new FlightSearchCriteriaInput(new PrimaryFlightCriteriaInput(arrayList, AbstractC46506w0.INSTANCE.m146518b(new FlightsSearchPreferencesInput(null, null, C65770d.m206378a(this.cabinClass), 3, null)), m206377j(), this.flightsTripType), null, 2, null);
    }

    /* renamed from: b, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getCabinClass() {
        return this.cabinClass;
    }

    @NotNull
    /* renamed from: d */
    public final List<Integer> m206371d() {
        return this.children;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ud1 getFlightsTripType() {
        return this.flightsTripType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSRPParams)) {
            return false;
        }
        FlightSRPParams flightSRPParams = (FlightSRPParams) other;
        return this.flightsTripType == flightSRPParams.flightsTripType && Intrinsics.m123810e(this.cabinClass, flightSRPParams.cabinClass) && this.adults == flightSRPParams.adults && Intrinsics.m123810e(this.children, flightSRPParams.children) && Intrinsics.m123810e(this.infantsInSeat, flightSRPParams.infantsInSeat) && Intrinsics.m123810e(this.infantsOnLap, flightSRPParams.infantsOnLap) && Intrinsics.m123810e(this.legs, flightSRPParams.legs) && this.packageType == flightSRPParams.packageType;
    }

    @NotNull
    /* renamed from: f */
    public final List<Integer> m206373f() {
        return this.infantsInSeat;
    }

    @NotNull
    /* renamed from: g */
    public final List<Integer> m206374g() {
        return this.infantsOnLap;
    }

    @NotNull
    /* renamed from: h */
    public final List<LegData> m206375h() {
        return this.legs;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.flightsTripType.hashCode() * 31) + this.cabinClass.hashCode()) * 31) + Integer.hashCode(this.adults)) * 31) + this.children.hashCode()) * 31) + this.infantsInSeat.hashCode()) * 31) + this.infantsOnLap.hashCode()) * 31) + this.legs.hashCode()) * 31;
        ak2 ak2Var = this.packageType;
        return iHashCode + (ak2Var == null ? 0 : ak2Var.hashCode());
    }

    /* renamed from: i, reason: from getter */
    public final ak2 getPackageType() {
        return this.packageType;
    }

    /* renamed from: j */
    public final List<TravelerDetailsInput> m206377j() {
        int i14 = this.adults;
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add(new TravelerDetailsInput(null, fp3.f191230g, 1, null));
        }
        List<Integer> list = this.children;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146518b(Integer.valueOf(((Number) it.next()).intValue())), fp3.f191231h));
        }
        List listV0 = CollectionsKt.m123319V0(arrayList, arrayList2);
        List<Integer> list2 = this.infantsInSeat;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146518b(Integer.valueOf(((Number) it4.next()).intValue())), fp3.f191233j));
        }
        List listV02 = CollectionsKt.m123319V0(listV0, arrayList3);
        List<Integer> list3 = this.infantsOnLap;
        ArrayList arrayList4 = new ArrayList(C41064g.m123540y(list3, 10));
        Iterator<T> it5 = list3.iterator();
        while (it5.hasNext()) {
            arrayList4.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146518b(Integer.valueOf(((Number) it5.next()).intValue())), fp3.f191232i));
        }
        return CollectionsKt.m123319V0(listV02, arrayList4);
    }

    @NotNull
    public String toString() {
        return "FlightSRPParams(flightsTripType=" + this.flightsTripType + ", cabinClass=" + this.cabinClass + ", adults=" + this.adults + ", children=" + this.children + ", infantsInSeat=" + this.infantsInSeat + ", infantsOnLap=" + this.infantsOnLap + ", legs=" + this.legs + ", packageType=" + this.packageType + ")";
    }
}
