package ga0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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
import md0.ef1;
import md0.v33;
import md0.ve4;
import org.jetbrains.annotations.NotNull;
import u50.C74848z;
import v90.C77456k0;
import v90.C77462n0;
import v90.C77474t0;

/* compiled from: SharedUIAndroid_TripItineraryQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lga0/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__tripItinerary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ga0.a */
/* loaded from: classes16.dex */
public final class C29199a {

    /* renamed from: a */
    @NotNull
    public static final C29199a f108350a = new C29199a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripItinerary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f108353d;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("TripsUIItemsEmptyState", C41062e.m123518e("TripsUIItemsEmptyState")).m146496c(C74848z.f302629a.m235123a()).m146494a(), new C46501u.a("TripsUIItinerarySuccessResponse", C41062e.m123518e("TripsUIItinerarySuccessResponse")).m146496c(C77474t0.f315098a.m243028a()).m146494a(), new C46501u.a("TripsUIItineraryFailureResponse", C41062e.m123518e("TripsUIItineraryFailureResponse")).m146496c(C77456k0.f315007a.m243010a()).m146494a(), new C46501u.a("TripsUIItineraryLoadingResponse", C41062e.m123518e("TripsUIItineraryLoadingResponse")).m146496c(C77462n0.f315042a.m243016a()).m146494a());
        __tripItinerary = listM123530q;
        C46499t.a aVar = new C46499t.a("tripItinerary", C46503v.m146498b(ve4.INSTANCE.m161142a()));
        v33.Companion companion = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m160715gb()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m160729hb()).m146463b(new C46464b0("isRecommendationsEnabled")).m146462a(), new C46491p.a(companion.m160743ib()).m146463b(new C46464b0(C20314k.a.f69535g)).m146462a(), new C46491p.a(companion.m160757jb()).m146463b(new C46464b0("tripId")).m146462a())).m146486e(listM123530q).m146484c());
        f108353d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m86902a() {
        return __root;
    }
}
