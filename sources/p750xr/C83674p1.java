package p750xr;

import c30.C7450b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C50217r5;
import md0.ef1;
import md0.im3;
import md0.qr4;
import md0.xm1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsOfferSponsoredAirlineSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lxr/p1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__airlineImage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__sponsoredBeacons", "d", "__adTransparencyTrigger", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.p1 */
/* loaded from: classes14.dex */
public final class C83674p1 {

    /* renamed from: a */
    @NotNull
    public static final C83674p1 f345085a = new C83674p1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __airlineImage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sponsoredBeacons;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adTransparencyTrigger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        qr4.Companion companion = qr4.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(companion.m156363a())).m146484c());
        __airlineImage = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("clickBeacons", C46503v.m146497a(C46503v.m146498b(companion.m156363a()))).m146484c(), new C46499t.a("renderBeacons", C46503v.m146497a(C46503v.m146498b(companion.m156363a()))).m146484c());
        __sponsoredBeacons = listM123530q;
        ef1.Companion companion2 = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46501u.a("AdTransparencyTrigger", C41062e.m123518e("AdTransparencyTrigger")).m146496c(C7450b.f38468a.m31323a()).m146494a());
        __adTransparencyTrigger = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("airlineName", companion2.m149368a()).m146484c(), new C46499t.a("airlineImage", xm1.INSTANCE.m162376a()).m146486e(listM123518e).m146484c(), new C46499t.a("sponsoredHeader", companion2.m149368a()).m146484c(), new C46499t.a("sponsoredText", companion2.m149368a()).m146484c(), new C46499t.a("sponsoredBeacons", im3.INSTANCE.m151693a()).m146486e(listM123530q).m146484c(), new C46499t.a("adTransparencyTrigger", C50217r5.INSTANCE.m156594a()).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263612a() {
        return __root;
    }
}
