package b20;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import ma.C46503v;
import md0.e33;
import md0.ef1;
import md0.ke0;
import md0.kw2;
import md0.sd2;
import md0.v23;
import org.jetbrains.annotations.NotNull;

/* compiled from: PreSearchResultMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lb20/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__destination", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__primary", "d", "__criteria", "e", "__preloadPropertySearch", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b20.b */
/* loaded from: classes15.dex */
public final class C5872b {

    /* renamed from: a */
    @NotNull
    public static final C5872b f30994a = new C5872b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destination;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __criteria;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __preloadPropertySearch;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f31000g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("regionId", companion.m149368a()).m146484c(), new C46499t.a("regionName", companion.m149368a()).m146484c());
        __destination = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("destination", C46503v.m146498b(ke0.INSTANCE.m152677a())).m146486e(listM123530q).m146484c());
        __primary = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("primary", C46503v.m146498b(kw2.INSTANCE.m152951a())).m146486e(listM123518e).m146484c());
        __criteria = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("criteria", C46503v.m146498b(v23.INSTANCE.m159520a())).m146486e(listM123518e2).m146484c());
        __preloadPropertySearch = listM123518e3;
        C46499t.a aVar = new C46499t.a("preloadPropertySearch", C46503v.m146498b(e33.INSTANCE.m149216a()));
        sd2.Companion companion2 = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m157692O2()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m157698P2()).m146463b(new C46464b0("criteria")).m146462a(), new C46491p.a(companion2.m157704Q2()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123518e3).m146484c());
        f31000g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m26522a() {
        return __root;
    }
}
