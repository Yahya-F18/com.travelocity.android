package np;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.h11;
import md0.u01;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBaggageDetailsInformationSuccessFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lnp/r;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__bagSelectionToastMessages", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: np.r */
/* loaded from: classes14.dex */
public final class C55816r {

    /* renamed from: a */
    @NotNull
    public static final C55816r f221341a = new C55816r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bagSelectionToastMessages;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f221345e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsBaggageDetailsContent", C41062e.m123518e("FlightsBaggageDetailsContent")).m146496c(C55814p.f221331a.m174086a()).m146494a());
        __content = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsBagSelectionToastMessages", C41062e.m123518e("FlightsBagSelectionToastMessages")).m146496c(C55807j.f221283a.m174079a()).m146494a());
        __bagSelectionToastMessages = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("offerIdentifier", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("content", C46503v.m146498b(h11.INSTANCE.m150834a())).m146486e(listM123530q).m146484c(), new C46499t.a("bagSelectionToastMessages", C46503v.m146498b(u01.INSTANCE.m158872a())).m146486e(listM123530q2).m146484c());
        f221345e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m174088a() {
        return __root;
    }
}
