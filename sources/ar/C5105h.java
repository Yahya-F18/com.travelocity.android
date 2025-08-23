package ar;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.flights.shared.FlightsConstants;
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
import md0.bf1;
import md0.cb3;
import md0.cp3;
import md0.cw2;
import md0.ef1;
import md0.fp3;
import md0.i51;
import md0.kd2;
import md0.ty0;
import md0.u91;
import md0.ud1;
import md0.v23;
import org.jetbrains.annotations.NotNull;
import p016ak.C1192h0;
import t30.C71489j;
import t30.C71496k;

/* compiled from: FlightSearchMultiItemShoppingActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0007\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lar/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__shoppingContext", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__travelers", "d", "__journeyCriterias", "e", "__searchPreferences", PhoneLaunchActivity.TAG, "__primary", "g", "__flights", "h", "__cars", "i", "__properties", "j", "__multiItemSearchContext", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ar.h */
/* loaded from: classes14.dex */
public final class C5105h {

    /* renamed from: a */
    @NotNull
    public static final C5105h f27692a = new C5105h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelers;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyCriterias;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchPreferences;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flights;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cars;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __properties;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiItemSearchContext;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: l */
    public static final int f27703l;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext")).m146496c(C1192h0.f6081a.m3737a()).m146494a());
        __shoppingContext = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("type", C46503v.m146498b(fp3.INSTANCE.m150108a())).m146484c(), new C46499t.a("age", bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __travelers = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyCriteria", C41062e.m123518e("FlightsJourneyCriteria")).m146496c(C71489j.f286515a.m223374a()).m146494a());
        __journeyCriterias = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSearchPreferences", C41062e.m123518e("FlightsSearchPreferences")).m146496c(C71496k.f286550a.m223381a()).m146494a());
        __searchPreferences = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("tripType", C46503v.m146498b(ud1.INSTANCE.m159105b())).m146484c(), new C46499t.a("travelers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(cp3.INSTANCE.m148438a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("journeyCriterias", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(i51.INSTANCE.m151451a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("searchPreferences", u91.INSTANCE.m159041a()).m146486e(listM123530q4).m146484c());
        __primary = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(cw2.INSTANCE.m148541a())).m146486e(listM123530q5).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __flights = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarSearchCriteria", C41062e.m123518e("CarSearchCriteria")).m146496c(C5098a.f27649a.m24080a()).m146494a());
        __cars = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertySearchCriteria", C41062e.m123518e("PropertySearchCriteria")).m146496c(C5111n.f27743a.m24093a()).m146494a());
        __properties = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("flights", C46503v.m146497a(C46503v.m146498b(ty0.INSTANCE.m158839a()))).m146486e(listM123530q6).m146484c(), new C46499t.a(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, C46503v.m146497a(C46503v.m146498b(C47681ey.INSTANCE.m149660a()))).m146486e(listM123530q7).m146484c(), new C46499t.a("properties", C46503v.m146497a(C46503v.m146498b(v23.INSTANCE.m159520a()))).m146486e(listM123530q8).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __multiItemSearchContext = listM123530q9;
        __root = C41063f.m123530q(new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(cb3.INSTANCE.m148242a())).m146486e(listM123530q).m146484c(), new C46499t.a("journeyContinuationId", companion.m149368a()).m146484c(), new C46499t.a("multiItemSearchContext", C46503v.m146498b(kd2.INSTANCE.m152669a())).m146486e(listM123530q9).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        f27703l = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m24087a() {
        return __root;
    }
}
