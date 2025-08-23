package kn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.a10;
import md0.ci0;
import md0.di0;
import md0.ef1;
import md0.lh0;
import md0.v33;
import md0.wh0;
import org.jetbrains.annotations.NotNull;
import p215en.C25228w0;
import p215en.C25232y0;
import p215en.C25234z0;
import p405le.C43643d;

/* compiled from: PropertyRecommendationsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lkn/o;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__impression", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__heading", "d", "__footer", "e", "__cards", PhoneLaunchActivity.TAG, "__recommendationsModule", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kn.o */
/* loaded from: classes14.dex */
public final class C40898o {

    /* renamed from: a */
    @NotNull
    public static final C40898o f159236a = new C40898o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __recommendationsModule;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f159243h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __impression = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DiscoveryHeading", C41062e.m123518e("DiscoveryHeading")).m146496c(C25234z0.f90856a.m74903a()).m146494a());
        __heading = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DiscoveryFooterSection", C41062e.m123518e("DiscoveryFooterSection")).m146496c(C25232y0.f90848a.m74901a()).m146494a());
        __footer = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("GenericDiscoveryCard", C41062e.m123518e("GenericDiscoveryCard")).m146496c(C25228w0.f90822a.m74897a()).m146494a());
        __cards = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("impression", a10.INSTANCE.m147017a()).m146486e(listM123530q).m146484c(), new C46499t.a("heading", ci0.INSTANCE.m148332a()).m146486e(listM123530q2).m146484c(), new C46499t.a("footer", wh0.INSTANCE.m161735a()).m146486e(listM123530q3).m146484c(), new C46499t.a("cards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(lh0.INSTANCE.m153273a())))).m146486e(listM123530q4).m146484c());
        __recommendationsModule = listM123530q5;
        C46499t.a aVar = new C46499t.a("recommendationsModule", di0.INSTANCE.m148862a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160505R8()).m146463b(new C46464b0("configurationIdentifier")).m146462a(), new C46491p.a(companion2.m160519S8()).m146463b(new C46464b0("contentSize")).m146462a(), new C46491p.a(companion2.m160533T8()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160547U8()).m146463b(new C46464b0("input")).m146462a(), new C46491p.a(companion2.m160561V8()).m146463b(new C46464b0("offeringType")).m146462a(), new C46491p.a(companion2.m160575W8()).m146463b(new C46464b0("placementId")).m146462a(), new C46491p.a(companion2.m160589X8()).m146463b(new C46464b0("recommendationContext")).m146462a(), new C46491p.a(companion2.m160602Y8()).m146463b(new C46464b0("strategy")).m146462a())).m146486e(listM123530q5).m146484c());
        f159243h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122650a() {
        return __root;
    }
}
