package se;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.EnumC48645jk;
import md0.bf1;
import md0.ef1;
import md0.gc0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyCriteriaInputTypeSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lse/i7;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__arrivalDate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__departureDate", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.i7 */
/* loaded from: classes13.dex */
public final class C68383i7 {

    /* renamed from: a */
    @NotNull
    public static final C68383i7 f273847a = new C68383i7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __arrivalDate;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __departureDate;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f273851e;

    static {
        bf1.Companion companion = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion.m147782a())).m146484c());
        __arrivalDate = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion.m147782a())).m146484c());
        __departureDate = listM123530q2;
        gc0.Companion companion2 = gc0.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("arrivalDate", companion2.m150447a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("departureDate", C46503v.m146498b(companion2.m150447a())).m146486e(listM123530q2).m146484c();
        ef1.Companion companion3 = ef1.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("destination", C46503v.m146498b(companion3.m149368a())).m146484c();
        EnumC48645jk.Companion companion4 = EnumC48645jk.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, new C46499t.a("destinationAirportLocationType", companion4.m152200a()).m146484c(), new C46499t.a("origin", C46503v.m146498b(companion3.m149368a())).m146484c(), new C46499t.a("originAirportLocationType", companion4.m152200a()).m146484c());
        f273851e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214291a() {
        return __root;
    }
}
