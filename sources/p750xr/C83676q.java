package p750xr;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.c21;
import md0.dx0;
import md0.ef1;
import md0.n11;
import mq.C52915a;
import org.jetbrains.annotations.NotNull;

/* compiled from: FareDetailsFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lxr/q;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__fareSummary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__changeAndCancellationFees", "d", "__defaultBaggageInformation", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.q */
/* loaded from: classes14.dex */
public final class C83676q {

    /* renamed from: a */
    @NotNull
    public static final C83676q f345097a = new C83676q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fareSummary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeAndCancellationFees;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __defaultBaggageInformation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FareSummary", C41062e.m123518e("FareSummary")).m146496c(C83684s.f345155a.m263622a()).m146494a());
        __fareSummary = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsChangeAndCancellationFees", C41062e.m123518e("FlightsChangeAndCancellationFees")).m146496c(C83645i0.f344928a.m263583a()).m146494a());
        __changeAndCancellationFees = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsBaggageInformation", C41062e.m123518e("FlightsBaggageInformation")).m146496c(C52915a.f212025a.m166400a()).m146494a());
        __defaultBaggageInformation = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("fareSummary", dx0.INSTANCE.m149108a()).m146486e(listM123530q).m146484c(), new C46499t.a("changeAndCancellationFees", c21.INSTANCE.m148100a()).m146486e(listM123530q2).m146484c(), new C46499t.a("defaultBaggageInformation", n11.INSTANCE.m154180a()).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263614a() {
        return __root;
    }
}
