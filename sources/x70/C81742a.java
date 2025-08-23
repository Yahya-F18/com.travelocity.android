package x70;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.ou3;
import md0.vs3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCustomerSupportContentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lx70/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__bookingInformation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__supportCTAs", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x70.a */
/* loaded from: classes16.dex */
public final class C81742a {

    /* renamed from: a */
    @NotNull
    public static final C81742a f337994a = new C81742a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingInformation;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __supportCTAs;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f337998e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsBookingInformation", C41062e.m123518e("TripsBookingInformation")).m146496c(C81745d.f338012a.m258875a()).m146494a());
        __bookingInformation = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsCustomerSupportCTA", C41062e.m123518e("TripsCustomerSupportCTA")).m146496c(C81747f.f338018a.m258877a()).m146494a());
        __supportCTAs = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("bookingInformation", C46503v.m146497a(C46503v.m146498b(vs3.INSTANCE.m161372a()))).m146486e(listM123530q).m146484c(), new C46499t.a("supportCTAs", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ou3.INSTANCE.m155234a())))).m146486e(listM123530q2).m146484c());
        f337998e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m258872a() {
        return __root;
    }
}
