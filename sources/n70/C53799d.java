package n70;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.d44;
import md0.ef1;
import md0.sq4;
import org.jetbrains.annotations.NotNull;
import p405le.C43664n0;
import p405le.C43680x;
import u50.C74811c0;
import u50.C74839q0;
import z40.C86779i;
import z40.C86782l;

/* compiled from: TripsUIBookingSummaryActionCardFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Ln70/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__graphic", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n70.d */
/* loaded from: classes16.dex */
public final class C53799d {

    /* renamed from: a */
    @NotNull
    public static final C53799d f215654a = new C53799d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f215658e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __graphic = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsVAInitAction", C41062e.m123518e("TripsVAInitAction")).m146496c(C86782l.f358280a.m272440a()).m146494a(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C43664n0.f174841a.m137100a()).m146494a(), new C46501u.a("TripsUIMapDirectionsAction", C41062e.m123518e("TripsUIMapDirectionsAction")).m146496c(C86779i.f358266a.m272437a()).m146494a(), new C46501u.a("TripsUIOpenMenuAction", C41062e.m123518e("TripsUIOpenMenuAction")).m146496c(C74811c0.f302448a.m235086a()).m146494a(), new C46501u.a("TripsUILinkAction", C41062e.m123518e("TripsUILinkAction")).m146496c(C74839q0.f302587a.m235114a()).m146494a());
        __action = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("graphic", C46503v.m146498b(sq4.INSTANCE.m158149a())).m146486e(listM123530q).m146484c(), new C46499t.a("action", C46503v.m146498b(d44.INSTANCE.m148682a())).m146486e(listM123530q2).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(companion.m149368a())).m146484c());
        f215658e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m168657a() {
        return __root;
    }
}
