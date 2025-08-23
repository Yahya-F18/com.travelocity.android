package jp;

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
import md0.ef1;
import md0.kb1;
import md0.s31;
import md0.v33;
import mq.C53010z;
import org.jetbrains.annotations.NotNull;
import p323ip.C35265c0;

/* compiled from: FlightDetailsFISQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ljp/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightsSelectedJourneyInformation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__serverErrorMessaging", "d", "__flightsDetail", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jp.a */
/* loaded from: classes14.dex */
public final class C37723a {

    /* renamed from: a */
    @NotNull
    public static final C37723a f144810a = new C37723a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSelectedJourneyInformation;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __serverErrorMessaging;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsDetail;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f144815f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSelectedJourneyDetailsInformation", C41062e.m123518e("FlightsSelectedJourneyDetailsInformation")).m146496c(C35265c0.f134680a.m105485a()).m146494a());
        __flightsSelectedJourneyInformation = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsActionableErrorMessaging", C41062e.m123518e("FlightsActionableErrorMessaging")).m146496c(C53010z.f212519a.m166495a()).m146494a());
        __serverErrorMessaging = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("flightsSelectedJourneyInformation", kb1.INSTANCE.m152633a()).m146486e(listM123530q).m146484c(), new C46499t.a("serverErrorMessaging", s31.INSTANCE.m157109a()).m146486e(listM123530q2).m146484c());
        __flightsDetail = listM123530q3;
        C46499t.a aVar = new C46499t.a("flightsDetail", C46503v.m146498b(b51.INSTANCE.m147654a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160959y3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160973z3()).m146463b(new C46464b0("flightsDetailComponentsCriteria")).m146462a(), new C46491p.a(companion2.m160262A3()).m146463b(new C46464b0("flightsDetailCriteria")).m146462a(), new C46491p.a(companion2.m160276B3()).m146463b(new C46464b0("insuranceCriteria")).m146462a(), new C46491p.a(companion2.m160290C3()).m146463b("LOADED").m146462a(), new C46491p.a(companion2.m160304D3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123530q3).m146484c());
        f144815f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m112924a() {
        return __root;
    }
}
