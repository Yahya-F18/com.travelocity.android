package np;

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
import md0.g31;
import md0.j31;
import md0.kp0;
import md0.rb1;
import md0.tm0;
import org.jetbrains.annotations.NotNull;
import p247fs.C27939a;
import p247fs.C27940b;
import p750xr.C83636g;

/* compiled from: FlightsBagSheetTypeFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lnp/l;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__title", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__sheet", "d", "__content", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: np.l */
/* loaded from: classes14.dex */
public final class C55810l {

    /* renamed from: a */
    @NotNull
    public static final C55810l f221299a = new C55810l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sheet;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f221304f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(C83636g.f344881a.m263574a()).m146494a());
        __title = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSheet", C41062e.m123518e("EGDSSheet")).m146496c(C55809k.f221294a.m174081a()).m146494a());
        __sheet = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSheetInfoContent", C41062e.m123518e("FlightsSheetInfoContent")).m146496c(C27940b.f103485a.m83254a()).m146494a(), new C46501u.a("FlightsSheetActionContent", C41062e.m123518e("FlightsSheetActionContent")).m146496c(C27939a.f103478a.m83253a()).m146494a());
        __content = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(j31.INSTANCE.m151938a())).m146484c(), new C46499t.a("title", tm0.INSTANCE.m158659a()).m146486e(listM123530q).m146484c(), new C46499t.a("initialState", g31.INSTANCE.m150305a()).m146484c(), new C46499t.a("sheet", C46503v.m146498b(kp0.INSTANCE.m152822a())).m146486e(listM123530q2).m146484c(), new C46499t.a("content", C46503v.m146498b(rb1.INSTANCE.m156702a())).m146486e(listM123530q3).m146484c());
        f221304f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m174082a() {
        return __root;
    }
}
