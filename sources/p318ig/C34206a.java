package p318ig;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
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
import md0.C47681ey;
import md0.ak2;
import md0.cb3;
import md0.cd2;
import md0.ef1;
import md0.kd2;
import md0.od2;
import md0.pa2;
import md0.pd2;
import md0.qd2;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p016ak.C1192h0;
import p750xr.C83616b;
import p790yw.C86228j;

/* compiled from: AndroidPackagesSelectProductsMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b,\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0007\u001a\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Lig/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__multiItem", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__shoppingContext", "d", "__onFlightSearchMultiItemShoppingAction", "e", "__multiItem1", PhoneLaunchActivity.TAG, "__shoppingContext1", "g", "__onDetailsMultiItemShoppingAction", "h", "__multiItem2", "i", "__shoppingContext2", "j", "__onPropertySearchMultiItemShoppingAction", "k", "__shoppingContext3", "l", "__cars", "m", "__multiItemSearchContext", "n", "__onCarSearchMultiItemShoppingAction", "o", "__action", "p", "__onMultiItemSearchContextCreatedResponse", "q", "__content", "r", "__onMultiItemSearchContextErrorResponse", "s", "__selectProducts", "t", "__multiItemShopping", "u", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig.a */
/* loaded from: classes13.dex */
public final class C34206a {

    /* renamed from: a */
    @NotNull
    public static final C34206a f129903a = new C34206a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiItem;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightSearchMultiItemShoppingAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiItem1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext1;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onDetailsMultiItemShoppingAction;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiItem2;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext2;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPropertySearchMultiItemShoppingAction;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext3;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cars;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiItemSearchContext;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCarSearchMultiItemShoppingAction;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMultiItemSearchContextCreatedResponse;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMultiItemSearchContextErrorResponse;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectProducts;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiItemShopping;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c();
        ak2.Companion companion2 = ak2.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a("packageType", C46503v.m146498b(companion2.m147295b())).m146484c());
        __multiItem = listM123530q;
        cd2.Companion companion3 = cd2.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("multiItem", companion3.m148272a()).m146486e(listM123530q).m146484c());
        __shoppingContext = listM123518e;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("journeyContinuationId", companion.m149368a()).m146484c();
        cb3.Companion companion4 = cb3.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(companion4.m148242a())).m146486e(listM123518e).m146484c());
        __onFlightSearchMultiItemShoppingAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("packageType", C46503v.m146498b(companion2.m147295b())).m146484c());
        __multiItem1 = listM123530q3;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("multiItem", companion3.m148272a()).m146486e(listM123530q3).m146484c());
        __shoppingContext1 = listM123518e2;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(companion4.m148242a())).m146486e(listM123518e2).m146484c());
        __onDetailsMultiItemShoppingAction = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("packageType", C46503v.m146498b(companion2.m147295b())).m146484c());
        __multiItem2 = listM123530q5;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("multiItem", companion3.m148272a()).m146486e(listM123530q5).m146484c());
        __shoppingContext2 = listM123518e3;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(companion4.m148242a())).m146486e(listM123518e3).m146484c());
        __onPropertySearchMultiItemShoppingAction = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext")).m146496c(C1192h0.f6081a.m3737a()).m146494a());
        __shoppingContext3 = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarSearchCriteria", C41062e.m123518e("CarSearchCriteria")).m146496c(C83616b.f344781a.m263554a()).m146494a());
        __cars = listM123530q8;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, C46503v.m146497a(C46503v.m146498b(C47681ey.INSTANCE.m149660a()))).m146486e(listM123530q8).m146484c());
        __multiItemSearchContext = listM123518e4;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(companion4.m148242a())).m146486e(listM123530q7).m146484c(), new C46499t.a("multiItemSearchContext", C46503v.m146498b(kd2.INSTANCE.m152669a())).m146486e(listM123518e4).m146484c());
        __onCarSearchMultiItemShoppingAction = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightSearchMultiItemShoppingAction", C41062e.m123518e("FlightSearchMultiItemShoppingAction")).m146496c(listM123530q2).m146494a(), new C46501u.a("DetailsMultiItemShoppingAction", C41062e.m123518e("DetailsMultiItemShoppingAction")).m146496c(listM123530q4).m146494a(), new C46501u.a("PropertySearchMultiItemShoppingAction", C41062e.m123518e("PropertySearchMultiItemShoppingAction")).m146496c(listM123530q6).m146494a(), new C46501u.a("CarSearchMultiItemShoppingAction", C41062e.m123518e("CarSearchMultiItemShoppingAction")).m146496c(listM123530q9).m146494a());
        __action = listM123530q10;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("action", C46503v.m146498b(qd2.INSTANCE.m156152a())).m146486e(listM123530q10).m146484c());
        __onMultiItemSearchContextCreatedResponse = listM123518e5;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIEmptyStateError", C41062e.m123518e("MishopUIEmptyStateError")).m146496c(C86228j.f355920a.m270703a()).m146494a());
        __content = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("content", pa2.INSTANCE.m155500a()).m146486e(listM123530q11).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.m149368a()).m146484c());
        __onMultiItemSearchContextErrorResponse = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MultiItemSearchContextCreatedResponse", C41062e.m123518e("MultiItemSearchContextCreatedResponse")).m146496c(listM123518e5).m146494a(), new C46501u.a("MultiItemSearchContextErrorResponse", C41062e.m123518e("MultiItemSearchContextErrorResponse")).m146496c(listM123530q12).m146494a());
        __selectProducts = listM123530q13;
        C46499t.a aVar = new C46499t.a("selectProducts", C46503v.m146498b(od2.INSTANCE.m154985a()));
        pd2.Companion companion5 = pd2.INSTANCE;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion5.m155588s()).m146463b(new C46464b0(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS)).m146462a(), new C46491p.a(companion5.m155589t()).m146463b(new C46464b0("dealMarker")).m146462a(), new C46491p.a(companion5.m155590u()).m146463b(new C46464b0("flights")).m146462a(), new C46491p.a(companion5.m155591v()).m146463b(new C46464b0("priceToken")).m146462a(), new C46491p.a(companion5.m155592w()).m146463b(new C46464b0("properties")).m146462a(), new C46491p.a(companion5.m155593x()).m146463b(new C46464b0("sessionId")).m146462a())).m146486e(listM123530q13).m146484c());
        __multiItemShopping = listM123518e6;
        __root = C41062e.m123518e(new C46499t.a("multiItemShopping", C46503v.m146498b(companion5.m155570a())).m146483b(C41062e.m123518e(new C46491p.a(sd2.INSTANCE.m157633F2()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e6).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m101924a() {
        return __root;
    }
}
