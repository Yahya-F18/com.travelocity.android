package kn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.cf0;
import md0.ef1;
import md0.gf0;
import md0.mf0;
import md0.of0;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p215en.C25215q;
import p215en.C25223u;
import p215en.C25225v;
import p215en.C25233z;

/* compiled from: DestinationRecommendationNeighborhoodQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lkn/g;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__cards", "d", "__impression", "e", "__map", PhoneLaunchActivity.TAG, "__destinationRecommendation", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kn.g */
/* loaded from: classes14.dex */
public final class C40890g {

    /* renamed from: a */
    @NotNull
    public static final C40890g f159115a = new C40890g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __map;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destinationRecommendation;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f159122h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationRecommendationHeading", C41062e.m123518e("DestinationRecommendationHeading")).m146496c(C25225v.f90813a.m74894a()).m146494a());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationRecommendationCard", C41062e.m123518e("DestinationRecommendationCard")).m146496c(C25223u.f90796a.m74892a()).m146494a());
        __cards = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C25215q.f90752a.m74884a()).m146494a());
        __impression = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationMap", C41062e.m123518e("DestinationMap")).m146496c(C25233z.f90852a.m74902a()).m146494a());
        __map = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(of0.INSTANCE.m155009a())).m146486e(listM123530q).m146484c(), new C46499t.a("cards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(gf0.INSTANCE.m150488a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("impression", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q3).m146484c(), new C46499t.a("map", cf0.INSTANCE.m148292a()).m146486e(listM123530q4).m146484c());
        __destinationRecommendation = listM123530q5;
        C46499t.a aVar = new C46499t.a("destinationRecommendation", mf0.INSTANCE.m153823a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160513S2()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160527T2()).m146463b(C41077t.m123594n(TuplesKt.m122991a("maxCards", new C46464b0("maxCardsNumber")), TuplesKt.m122991a("referencePlaceId", new C46464b0(ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME)), TuplesKt.m122991a("strategy", "TOP"), TuplesKt.m122991a("type", "NEIGHBORHOOD"))).m146462a())).m146486e(listM123530q5).m146484c());
        f159122h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122642a() {
        return __root;
    }
}
