package t30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C48524j;
import md0.bf1;
import md0.cf1;
import md0.ec0;
import md0.ef1;
import md0.fr3;
import md0.fz3;
import md0.kc0;
import md0.l04;
import md0.t23;
import md0.ty0;
import md0.y14;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSaveItemToTripActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lt30/i4;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__accessibility", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__end", "d", "__start", "e", "__dateRange", PhoneLaunchActivity.TAG, "__onTripsSaveActivityAttributes", "g", "__checkInDate", "h", "__checkoutDate", "i", "__roomConfiguration", "j", "__onTripsSaveStayAttributes", "k", "__searchCriteria", "l", "__onTripsSaveFlightSearchAttributes", "m", "__attributes", "n", "__subscriptionInputs", "o", "__subscriptionAttributes", "p", "__tripItem", "q", "__saveItemInput", "r", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.i4 */
/* loaded from: classes16.dex */
public final class C71487i4 {

    /* renamed from: a */
    @NotNull
    public static final C71487i4 f286491a = new C71487i4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibility;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __end;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __start;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dateRange;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripsSaveActivityAttributes;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkInDate;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkoutDate;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __roomConfiguration;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripsSaveStayAttributes;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchCriteria;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripsSaveFlightSearchAttributes;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __attributes;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subscriptionInputs;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subscriptionAttributes;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripItem;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveItemInput;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c());
        __accessibility = listM123518e;
        bf1.Companion companion2 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion2.m147782a())).m146484c());
        __end = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion2.m147782a())).m146484c());
        __start = listM123530q2;
        ec0.Companion companion3 = ec0.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("end", C46503v.m146498b(companion3.m149322a())).m146486e(listM123530q).m146484c(), new C46499t.a("start", C46503v.m146498b(companion3.m149322a())).m146486e(listM123530q2).m146484c());
        __dateRange = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("dateRange", kc0.INSTANCE.m152647a()).m146486e(listM123530q3).m146484c(), new C46499t.a("regionId", companion.m149368a()).m146484c());
        __onTripsSaveActivityAttributes = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion2.m147782a())).m146484c());
        __checkInDate = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion2.m147782a())).m146484c());
        __checkoutDate = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("childAges", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m147782a())))).m146484c(), new C46499t.a("numberOfAdults", C46503v.m146498b(companion2.m147782a())).m146484c());
        __roomConfiguration = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("checkInDate", companion3.m149322a()).m146486e(listM123530q5).m146484c(), new C46499t.a("checkoutDate", companion3.m149322a()).m146486e(listM123530q6).m146484c(), new C46499t.a("regionId", companion.m149368a()).m146484c(), new C46499t.a("roomConfiguration", C46503v.m146497a(C46503v.m146498b(t23.INSTANCE.m158363a()))).m146486e(listM123530q7).m146484c());
        __onTripsSaveStayAttributes = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightSearchCriteria", C41062e.m123518e("FlightSearchCriteria")).m146496c(C71482i.f286474a.m223367a()).m146494a());
        __searchCriteria = listM123530q9;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("searchCriteria", C46503v.m146498b(ty0.INSTANCE.m158839a())).m146486e(listM123530q9).m146484c());
        __onTripsSaveFlightSearchAttributes = listM123518e2;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsSaveActivityAttributes", C41062e.m123518e("TripsSaveActivityAttributes")).m146496c(listM123530q4).m146494a(), new C46501u.a("TripsSaveStayAttributes", C41062e.m123518e("TripsSaveStayAttributes")).m146496c(listM123530q8).m146494a(), new C46501u.a("TripsSaveFlightSearchAttributes", C41062e.m123518e("TripsSaveFlightSearchAttributes")).m146496c(listM123518e2).m146494a(), new C46501u.a("TripsSaveCarOfferAttributes", C41062e.m123518e("TripsSaveCarOfferAttributes")).m146496c(C71445c4.f286297a.m223330a()).m146494a(), new C46501u.a("TripsSavePackageAttributes", C41062e.m123518e("TripsSavePackageAttributes")).m146496c(C71501k4.f286568a.m223386a()).m146494a());
        __attributes = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __subscriptionInputs = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("anchorPrice", companion.m149368a()).m146484c(), new C46499t.a("subscriptionInputs", C46503v.m146497a(C46503v.m146498b(cf1.INSTANCE.m148294a()))).m146486e(listM123530q11).m146484c());
        __subscriptionAttributes = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("tripItemId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tripViewId", C46503v.m146498b(companion.m149368a())).m146484c());
        __tripItem = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a(C20314k.a.f69536h, l04.INSTANCE.m153017a()).m146486e(listM123530q10).m146484c(), new C46499t.a("itemId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("pageLocation", zl2.INSTANCE.m163463a()).m146484c(), new C46499t.a("subscriptionAttributes", y14.INSTANCE.m162614a()).m146486e(listM123530q12).m146484c(), new C46499t.a("tripItem", fr3.INSTANCE.m150133a()).m146486e(listM123530q13).m146484c());
        __saveItemInput = listM123530q14;
        __root = C41063f.m123530q(new C46499t.a("itemId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tripId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C48524j.INSTANCE.m151877a()).m146486e(listM123518e).m146484c(), new C46499t.a("saveItemInput", fz3.INSTANCE.m150242a()).m146486e(listM123530q14).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223372a() {
        return __root;
    }
}
