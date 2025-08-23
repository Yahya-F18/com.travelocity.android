package i80;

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
import md0.ef1;
import md0.sd2;
import md0.um4;
import md0.wj4;
import md0.xo4;
import org.jetbrains.annotations.NotNull;
import u50.C74829l0;

/* compiled from: SharedUIAndroid_UpdateTripItemTripMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Li80/q;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__toast", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__updateTripItemTrip", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i80.q */
/* loaded from: classes16.dex */
public final class C33830q {

    /* renamed from: a */
    @NotNull
    public static final C33830q f127889a = new C33830q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toast;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __updateTripItemTrip;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f127893e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("TripsUIToast", C41062e.m123518e("TripsUIToast")).m146496c(C74829l0.f302538a.m235104a()).m146494a());
        __toast = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("status", C46503v.m146498b(wj4.INSTANCE.m161770a())).m146484c(), new C46499t.a("toast", C46503v.m146498b(um4.INSTANCE.m159237a())).m146486e(listM123530q).m146484c());
        __updateTripItemTrip = listM123530q2;
        C46499t.a aVar = new C46499t.a("updateTripItemTrip", C46503v.m146498b(xo4.INSTANCE.m162411a()));
        sd2.Companion companion = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m157907u5()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m157914v5()).m146463b(new C46464b0("itemId")).m146462a(), new C46491p.a(companion.m157921w5()).m146463b(new C46464b0("operationType")).m146462a(), new C46491p.a(companion.m157928x5()).m146463b(new C46464b0("pageLocation")).m146462a(), new C46491p.a(companion.m157935y5()).m146463b(new C46464b0("tripContext")).m146462a())).m146486e(listM123530q2).m146484c());
        f127893e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m100588a() {
        return __root;
    }
}
