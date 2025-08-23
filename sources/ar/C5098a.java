package ar;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import m10.C45889b0;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C50787tx;
import md0.ef1;
import md0.fe3;
import md0.nc0;
import md0.vv2;
import org.jetbrains.annotations.NotNull;
import t30.C71440c;
import t30.C71468g;

/* compiled from: CarSearchCriteriaFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lar/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__dropOffDateTime", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__dropOffLocation", "d", "__pickUpDateTime", "e", "__pickUpLocation", PhoneLaunchActivity.TAG, "__onPrimaryCarCriteria", "g", "__primary", "h", "__secondary", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ar.a */
/* loaded from: classes14.dex */
public final class C5098a {

    /* renamed from: a */
    @NotNull
    public static final C5098a f27649a = new C5098a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dropOffDateTime;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dropOffLocation;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pickUpDateTime;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pickUpLocation;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPrimaryCarCriteria;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondary;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: j */
    public static final int f27658j;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("DateTime", C41062e.m123518e("DateTime"));
        C71468g c71468g = C71468g.f286413a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c71468g.m223353a()).m146494a());
        __dropOffDateTime = listM123530q;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("CarRentalLocation", C41062e.m123518e("CarRentalLocation"));
        C71440c c71440c = C71440c.f286271a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c71440c.m223325a()).m146494a());
        __dropOffLocation = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DateTime", C41062e.m123518e("DateTime")).m146496c(c71468g.m223353a()).m146494a());
        __pickUpDateTime = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarRentalLocation", C41062e.m123518e("CarRentalLocation")).m146496c(c71440c.m223325a()).m146494a());
        __pickUpLocation = listM123530q4;
        nc0.Companion companion2 = nc0.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("dropOffDateTime", C46503v.m146498b(companion2.m154330a())).m146486e(listM123530q).m146484c();
        C50787tx.Companion companion3 = C50787tx.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c3, new C46499t.a("dropOffLocation", companion3.m158820a()).m146486e(listM123530q2).m146484c(), new C46499t.a("pickUpDateTime", C46503v.m146498b(companion2.m154330a())).m146486e(listM123530q3).m146484c(), new C46499t.a("pickUpLocation", C46503v.m146498b(companion3.m158820a())).m146486e(listM123530q4).m146484c());
        __onPrimaryCarCriteria = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PrimaryCarCriteria", C41062e.m123518e("PrimaryCarCriteria")).m146496c(listM123530q5).m146494a());
        __primary = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSearchCriteria", C41062e.m123518e("ShoppingSearchCriteria")).m146496c(C45889b0.f184299a.m144595a()).m146494a());
        __secondary = listM123530q7;
        __root = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(vv2.INSTANCE.m161414a())).m146486e(listM123530q6).m146484c(), new C46499t.a("secondary", fe3.INSTANCE.m149943a()).m146486e(listM123530q7).m146484c());
        f27658j = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m24080a() {
        return __root;
    }
}
