package lc0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kc0.C40102k;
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
import md0.gj4;
import md0.v33;
import md0.y74;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedUIAndroid_DestinationGuideQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Llc0/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__destinationGuide", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__tripsPrimer", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc0.a */
/* loaded from: classes16.dex */
public final class C43609a {

    /* renamed from: a */
    @NotNull
    public static final C43609a f174629a = new C43609a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destinationGuide;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsPrimer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f174633e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("TripsUIDestinationGuidePrimer", C41062e.m123518e("TripsUIDestinationGuidePrimer")).m146496c(C40102k.f156032a.m120424a()).m146494a());
        __destinationGuide = listM123530q;
        C46499t.a aVar = new C46499t.a("destinationGuide", y74.INSTANCE.m162700a());
        gj4.Companion companion = gj4.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m150570c()).m146463b(new C46464b0("destinationContext")).m146462a(), new C46491p.a(companion.m150571d()).m146463b(new C46464b0(C20314k.a.f69535g)).m146462a(), new C46491p.a(companion.m150572e()).m146463b(new C46464b0("tripId")).m146462a())).m146486e(listM123530q).m146484c());
        __tripsPrimer = listM123518e;
        C46499t.a aVar2 = new C46499t.a("tripsPrimer", C46503v.m146498b(companion.m150568a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160786lc()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160800mc()).m146463b(new C46464b0("tripsScreen")).m146462a())).m146486e(listM123518e).m146484c());
        f174633e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m137013a() {
        return __root;
    }
}
