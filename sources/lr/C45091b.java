package lr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kr.C41566e;
import kr.C41567f;
import kr.C41569h;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.h71;
import md0.j71;
import md0.v33;
import md0.vd1;
import md0.y61;
import md0.z61;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsMerchHubLoadedQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Llr/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__title", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__placards", "d", "__pagePresentation", "e", "__messagingCards", PhoneLaunchActivity.TAG, "__flightsMerchandising", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lr.b */
/* loaded from: classes14.dex */
public final class C45091b {

    /* renamed from: a */
    @NotNull
    public static final C45091b f181169a = new C45091b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __placards;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pagePresentation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __messagingCards;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsMerchandising;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f181176h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("secondary", companion.m149368a()).m146484c());
        __title = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u c46501uM146494a = new C46501u.a("FlightsBannerPlacard", C41062e.m123518e("FlightsBannerPlacard")).m146496c(C41566e.f165196a.m131031a()).m146494a();
        C46501u.a aVar = new C46501u.a("FlightsMessagingCardPlacard", C41062e.m123518e("FlightsMessagingCardPlacard"));
        C41569h c41569h = C41569h.f165213a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, c46501uM146494a, aVar.m146496c(c41569h.m131034a()).m146494a());
        __placards = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsLoadedMerchandisingPagePresentation", C41062e.m123518e("FlightsLoadedMerchandisingPagePresentation")).m146496c(C41567f.f165202a.m131032a()).m146494a());
        __pagePresentation = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsMessagingCardPlacard", C41062e.m123518e("FlightsMessagingCardPlacard")).m146496c(c41569h.m131034a()).m146494a());
        __messagingCards = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("title", h71.INSTANCE.m150936a()).m146486e(listM123530q).m146484c(), new C46499t.a("placards", C46503v.m146497a(C46503v.m146498b(vd1.INSTANCE.m161118a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("pagePresentation", y61.INSTANCE.m162678a()).m146486e(listM123530q3).m146484c(), new C46499t.a("messagingCards", C46503v.m146497a(C46503v.m146498b(j71.INSTANCE.m152014a()))).m146486e(listM123530q4).m146484c());
        __flightsMerchandising = listM123530q5;
        C46499t.a aVar2 = new C46499t.a("flightsMerchandising", C46503v.m146498b(z61.INSTANCE.m163246a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160318E3()).m146463b(new C46464b0("ancillaryCriteria")).m146462a(), new C46491p.a(companion2.m160332F3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160346G3()).m146463b("LOADED").m146462a())).m146486e(listM123530q5).m146484c());
        f181176h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m142346a() {
        return __root;
    }
}
