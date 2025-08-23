package t70;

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
import md0.oo4;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import s70.C68009a;
import s70.C68010b;

/* compiled from: SharedUIAndroid_TripCancellationPolicyQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lt70/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__tripsCancellationPolicy", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t70.a */
/* loaded from: classes16.dex */
public final class C71852a {

    /* renamed from: a */
    @NotNull
    public static final C71852a f288015a = new C71852a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsCancellationPolicy;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f288018d;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("TripsUICancellationPolicySuccessResponse", C41062e.m123518e("TripsUICancellationPolicySuccessResponse")).m146496c(C68010b.f271973a.m213475a()).m146494a(), new C46501u.a("TripsUICancellationPolicyFailureResponse", C41062e.m123518e("TripsUICancellationPolicyFailureResponse")).m146496c(C68009a.f271968a.m213474a()).m146494a());
        __tripsCancellationPolicy = listM123530q;
        C46499t.a aVar = new C46499t.a("tripsCancellationPolicy", C46503v.m146498b(oo4.INSTANCE.m155143a()));
        v33.Companion companion = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m160508Rb()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m160522Sb()).m146463b(new C46464b0("primaryId")).m146462a(), new C46491p.a(companion.m160536Tb()).m146463b(new C46464b0("secondaryId")).m146462a())).m146486e(listM123530q).m146484c());
        f288018d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m224247a() {
        return __root;
    }
}
