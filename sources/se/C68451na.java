package se;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bf1;
import md0.ef1;
import md0.ep3;
import md0.fp3;
import md0.k51;
import md0.ud1;
import md0.w91;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryFlightCriteriaInputTypeSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lse/na;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__journeyCriterias", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__searchPreferences", "d", "__travelers", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.na */
/* loaded from: classes13.dex */
public final class C68451na {

    /* renamed from: a */
    @NotNull
    public static final C68451na f274197a = new C68451na();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyCriterias;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchPreferences;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelers;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f274202f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyCriteriaInputType", C41062e.m123518e("FlightsJourneyCriteriaInputType")).m146496c(C68383i7.f273847a.m214291a()).m146494a());
        __journeyCriterias = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSearchPreferencesInputType", C41062e.m123518e("FlightsSearchPreferencesInputType")).m146496c(C68448n7.f274185a.m214356a()).m146494a());
        __searchPreferences = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("age", bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a("type", C46503v.m146498b(fp3.INSTANCE.m150108a())).m146484c());
        __travelers = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("journeyCriterias", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(k51.INSTANCE.m152552a())))).m146486e(listM123530q).m146484c(), new C46499t.a("searchPreferences", w91.INSTANCE.m161633a()).m146486e(listM123530q2).m146484c(), new C46499t.a("travelers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ep3.INSTANCE.m149538a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("tripType", C46503v.m146498b(ud1.INSTANCE.m159105b())).m146484c());
        f274202f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214359a() {
        return __root;
    }
}
