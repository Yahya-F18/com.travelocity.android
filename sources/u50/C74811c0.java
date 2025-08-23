package u50;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.bi4;
import md0.ef1;
import md0.yg4;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import y50.C84854c;

/* compiled from: TripsUIOpenMenuFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lu50/c0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__menu", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__items", "d", "__analytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u50.c0 */
/* loaded from: classes16.dex */
public final class C74811c0 {

    /* renamed from: a */
    @NotNull
    public static final C74811c0 f302448a = new C74811c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __menu;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f302453f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIMenu", C41062e.m123518e("TripsUIMenu")).m146496c(C84854c.f349460a.m267051a()).m146494a());
        __menu = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIOpenMenuItem", C41062e.m123518e("TripsUIOpenMenuItem")).m146496c(C74813d0.f302459a.m235088a()).m146494a());
        __items = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("menu", yg4.INSTANCE.m162832a()).m146486e(listM123530q).m146484c(), new C46499t.a("items", C46503v.m146497a(C46503v.m146498b(bi4.INSTANCE.m147827a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("analytics", a10.INSTANCE.m147017a()).m146482a("openMenuAnalytics").m146486e(listM123530q3).m146484c());
        f302453f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m235086a() {
        return __root;
    }
}
