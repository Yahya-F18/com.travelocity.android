package i80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import h80.C31525k;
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
import md0.k84;
import md0.sd2;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedUIAndroid_EditTripMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Li80/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__editTrip", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i80.i */
/* loaded from: classes16.dex */
public final class C33822i {

    /* renamed from: a */
    @NotNull
    public static final C33822i f127848a = new C33822i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __editTrip;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f127851d;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("TripsUIEditTripResponse", C41062e.m123518e("TripsUIEditTripResponse")).m146496c(C31525k.f118205a.m93722a()).m146494a());
        __editTrip = listM123530q;
        C46499t.a aVar = new C46499t.a("editTrip", C46503v.m146498b(k84.INSTANCE.m152595a()));
        sd2.Companion companion = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m157875q1()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m157882r1()).m146463b(new C46464b0("description")).m146462a(), new C46491p.a(companion.m157889s1()).m146463b(new C46464b0("name")).m146462a(), new C46491p.a(companion.m157896t1()).m146463b(new C46464b0("tripId")).m146462a())).m146486e(listM123530q).m146484c());
        f127851d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m100580a() {
        return __root;
    }
}
