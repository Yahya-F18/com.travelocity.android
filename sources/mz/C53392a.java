package mz;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.b13;
import md0.ef1;
import md0.g13;
import md0.h13;
import md0.k33;
import md0.ok0;
import md0.s82;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p405le.C43663n;
import p625ty.C74401c3;
import p625ty.C74472o2;
import py.C61585f0;

/* compiled from: PropertyMapQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lmz/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__egdsBasicMap", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onEGDSImageCard", "d", "__onLodgingCard", "e", "__mapCards", PhoneLaunchActivity.TAG, "__callToAction", "g", "__map", "h", "__summary", "i", "__propertyInfo", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mz.a */
/* loaded from: classes15.dex */
public final class C53392a {

    /* renamed from: a */
    @NotNull
    public static final C53392a f214039a = new C53392a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egdsBasicMap;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSImageCard;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onLodgingCard;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mapCards;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __callToAction;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __map;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyInfo;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f214049k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicMap", C41062e.m123518e("EGDSBasicMap")).m146496c(C43663n.f174827a.m137099a()).m146494a());
        __egdsBasicMap = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSImageCard", C41062e.m123518e("EGDSImageCard")).m146496c(C74472o2.f301027a.m234523a()).m146494a());
        __onEGDSImageCard = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCard", C41062e.m123518e("LodgingCard")).m146496c(C61585f0.f244887a.m192298a()).m146494a());
        __onLodgingCard = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSImageCard", C41062e.m123518e("EGDSImageCard")).m146496c(listM123530q2).m146494a(), new C46501u.a("LodgingCard", C41062e.m123518e("LodgingCard")).m146496c(listM123530q3).m146494a());
        __mapCards = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyInfoMapButton", C41062e.m123518e("PropertyInfoMapButton")).m146496c(C74401c3.f300557a.m234452a()).m146494a());
        __callToAction = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("egdsBasicMap", C46503v.m146498b(ok0.INSTANCE.m155079a())).m146486e(listM123530q).m146484c(), new C46499t.a("mapCards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(s82.INSTANCE.m157181a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("callToAction", h13.INSTANCE.m150838a()).m146486e(listM123530q5).m146484c());
        __map = listM123530q6;
        C46499t c46499tM146484c = new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t.a aVar = new C46499t.a("map", g13.INSTANCE.m150274a());
        k33.Companion companion2 = k33.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c, aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m152524c()).m146463b(new C46464b0("searchCriteria")).m146462a())).m146486e(listM123530q6).m146484c());
        __summary = listM123530q7;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, companion2.m152522a()).m146486e(listM123530q7).m146484c());
        __propertyInfo = listM123518e;
        C46499t.a aVar2 = new C46499t.a("propertyInfo", C46503v.m146498b(b13.INSTANCE.m147575a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160490Q7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160504R7()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion3.m160518S7()).m146463b(new C46464b0("searchCriteria")).m146462a(), new C46491p.a(companion3.m160532T7()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123518e).m146484c());
        f214049k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m167318a() {
        return __root;
    }
}
