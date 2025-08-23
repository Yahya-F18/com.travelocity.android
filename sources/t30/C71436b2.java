package t30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.aw3;
import md0.cw3;
import md0.ef1;
import md0.pp4;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: TripsFormActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lt30/b2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__formData", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analytics", "d", "__analytics1", "e", "__onTripsValidatedInputChangeAnalytics", PhoneLaunchActivity.TAG, "__validatedInputAnalytics", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.b2 */
/* loaded from: classes16.dex */
public final class C71436b2 {

    /* renamed from: a */
    @NotNull
    public static final C71436b2 f286254a = new C71436b2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __formData;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics1;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripsValidatedInputChangeAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validatedInputAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsSendItineraryEmail", C41062e.m123518e("TripsSendItineraryEmail")).m146496c(C71529o4.f286665a.m223414a()).m146494a(), new C46501u.a("TripsUpdateTrip", C41062e.m123518e("TripsUpdateTrip")).m146496c(C71481h5.f286470a.m223366a()).m146494a(), new C46501u.a("TripsCreateEmptyTrip", C41062e.m123518e("TripsCreateEmptyTrip")).m146496c(C71428a1.f286225a.m223313a()).m146494a(), new C46501u.a("TripsInvite", C41062e.m123518e("TripsInvite")).m146496c(C71527o2.f286659a.m223412a()).m146494a(), new C46501u.a("TripsCreateTripFromItem", C41062e.m123518e("TripsCreateTripFromItem")).m146496c(C71449d1.f286317a.m223334a()).m146494a(), new C46501u.a("TripsCreateTripFromMovedItem", C41062e.m123518e("TripsCreateTripFromMovedItem")).m146496c(C71456e1.f286373a.m223341a()).m146494a());
        __formData = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __analytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __analytics1 = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("referenceValue", C46503v.m146498b(companion.m149368a())).m146484c());
        __onTripsValidatedInputChangeAnalytics = listM123518e;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("egdsElementId", C46503v.m146498b(companion.m149368a())).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("analytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q3).m146484c(), new C46501u.a("TripsValidatedInputChangeAnalytics", C41062e.m123518e("TripsValidatedInputChangeAnalytics")).m146496c(listM123518e).m146494a());
        __validatedInputAnalytics = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("type", C46503v.m146498b(cw3.INSTANCE.m148546a())).m146484c(), new C46499t.a("validatedInputIds", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("formData", aw3.INSTANCE.m147483a()).m146486e(listM123530q).m146484c(), new C46499t.a("analytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q2).m146484c(), new C46499t.a("validatedInputAnalytics", C46503v.m146497a(C46503v.m146498b(pp4.INSTANCE.m155756a()))).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223321a() {
        return __root;
    }
}
