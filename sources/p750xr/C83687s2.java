package p750xr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47681ey;
import md0.ef1;
import md0.kd2;
import md0.ty0;
import md0.v23;
import md0.xx0;
import org.jetbrains.annotations.NotNull;
import t30.C71482i;

/* compiled from: MultiItemFlightCrossSellPrimerSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lxr/s2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cars", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__properties", "d", "__flights", "e", "__onMultiItemSearchContext", PhoneLaunchActivity.TAG, "__multiItemSearchContext", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.s2 */
/* loaded from: classes14.dex */
public final class C83687s2 {

    /* renamed from: a */
    @NotNull
    public static final C83687s2 f345175a = new C83687s2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cars;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __properties;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flights;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMultiItemSearchContext;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiItemSearchContext;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarSearchCriteria", C41062e.m123518e("CarSearchCriteria")).m146496c(C83616b.f344781a.m263554a()).m146494a());
        __cars = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertySearchCriteria", C41062e.m123518e("PropertySearchCriteria")).m146496c(C83695u2.f345214a.m263633a()).m146494a());
        __properties = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightSearchCriteria", C41062e.m123518e("FlightSearchCriteria")).m146496c(C71482i.f286474a.m223367a()).m146494a());
        __flights = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, C46503v.m146497a(C46503v.m146498b(C47681ey.INSTANCE.m149660a()))).m146486e(listM123530q).m146484c(), new C46499t.a("properties", C46503v.m146497a(C46503v.m146498b(v23.INSTANCE.m159520a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("flights", C46503v.m146497a(C46503v.m146498b(ty0.INSTANCE.m158839a()))).m146486e(listM123530q3).m146484c());
        __onMultiItemSearchContext = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MultiItemSearchContext", C41062e.m123518e("MultiItemSearchContext")).m146496c(listM123530q4).m146494a());
        __multiItemSearchContext = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("flightCrossSellProductType", xx0.INSTANCE.m162534a()).m146484c(), new C46499t.a("multiItemSearchContext", C46503v.m146498b(kd2.INSTANCE.m152669a())).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263625a() {
        return __root;
    }
}
