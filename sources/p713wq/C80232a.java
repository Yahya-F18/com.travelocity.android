package p713wq;

import com.expedia.flights.shared.FlightsConstants;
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
import md0.b51;
import md0.e81;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p678vq.C78209f;

/* compiled from: FlightsOneClickFareUpgradeLoadedQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lwq/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightsOneClickFareUpgrade", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__flightsDetail", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wq.a */
/* loaded from: classes14.dex */
public final class C80232a {

    /* renamed from: a */
    @NotNull
    public static final C80232a f331704a = new C80232a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsOneClickFareUpgrade;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsDetail;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f331708e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("FlightsOneClickFareUpgradeCardLoaded", C41062e.m123518e("FlightsOneClickFareUpgradeCardLoaded")).m146496c(C78209f.f320358a.m245634a()).m146494a());
        __flightsOneClickFareUpgrade = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("flightsOneClickFareUpgrade", e81.INSTANCE.m149276a()).m146486e(listM123530q).m146484c());
        __flightsDetail = listM123518e;
        C46499t.a aVar = new C46499t.a("flightsDetail", C46503v.m146498b(b51.INSTANCE.m147654a()));
        v33.Companion companion = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m160959y3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m160973z3()).m146463b(new C46464b0("flightsDetailComponentsCriteria")).m146462a(), new C46491p.a(companion.m160262A3()).m146463b(new C46464b0("flightsDetailCriteria")).m146462a(), new C46491p.a(companion.m160276B3()).m146463b(new C46464b0("insuranceCriteria")).m146462a(), new C46491p.a(companion.m160290C3()).m146463b("LOADED").m146462a(), new C46491p.a(companion.m160304D3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123518e).m146484c());
        f331708e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m253563a() {
        return __root;
    }
}
