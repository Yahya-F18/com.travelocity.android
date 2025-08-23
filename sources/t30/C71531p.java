package t30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.EnumC48645jk;
import md0.bf1;
import md0.cf1;
import md0.cp3;
import md0.cr3;
import md0.cw2;
import md0.ec0;
import md0.ef1;
import md0.fp3;
import md0.fr3;
import md0.fz3;
import md0.i51;
import md0.kc0;
import md0.l04;
import md0.t11;
import md0.t23;
import md0.ty0;
import md0.u91;
import md0.ud1;
import md0.uz0;
import md0.wq3;
import md0.y14;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCreationMetadataSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b6\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0007\u001a\u0004\b8\u00109¨\u0006;"}, m122960d2 = {"Lt30/p;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__end", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__start", "d", "__dateRange", "e", "__onTripsSaveActivityAttributes", PhoneLaunchActivity.TAG, "__checkInDate", "g", "__checkoutDate", "h", "__roomConfiguration", "i", "__onTripsSaveStayAttributes", "j", "__arrivalDate", "k", "__departureDate", "l", "__onFlightsJourneyCriteria", "m", "__journeyCriterias", "n", "__searchPreferences", "o", "__travelers", "p", "__onPrimaryFlightCriteria", "q", "__primary", "r", "__onFlightSearchCriteria", "s", "__searchCriteria", "t", "__onTripsSaveFlightSearchAttributes", "u", "__attributes", Defaults.ABLY_VERSION_PARAM, "__subscriptionInputs", "w", "__subscriptionAttributes", "x", "__saveItemInput", "y", "__moveItem", "z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.p */
/* loaded from: classes16.dex */
public final class C71531p {

    /* renamed from: a */
    @NotNull
    public static final C71531p f286670a = new C71531p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __end;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __start;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dateRange;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripsSaveActivityAttributes;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkInDate;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkoutDate;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __roomConfiguration;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripsSaveStayAttributes;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __arrivalDate;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __departureDate;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsJourneyCriteria;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyCriterias;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchPreferences;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelers;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPrimaryFlightCriteria;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightSearchCriteria;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchCriteria;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripsSaveFlightSearchAttributes;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __attributes;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subscriptionInputs;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subscriptionAttributes;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveItemInput;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __moveItem;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        bf1.Companion companion = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion.m147782a())).m146484c());
        __end = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion.m147782a())).m146484c());
        __start = listM123530q2;
        ec0.Companion companion2 = ec0.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("end", C46503v.m146498b(companion2.m149322a())).m146486e(listM123530q).m146484c(), new C46499t.a("start", C46503v.m146498b(companion2.m149322a())).m146486e(listM123530q2).m146484c());
        __dateRange = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("dateRange", kc0.INSTANCE.m152647a()).m146486e(listM123530q3).m146484c();
        ef1.Companion companion3 = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c, new C46499t.a("regionId", companion3.m149368a()).m146484c());
        __onTripsSaveActivityAttributes = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion.m147782a())).m146484c());
        __checkInDate = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion.m147782a())).m146484c());
        __checkoutDate = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("childAges", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m147782a())))).m146484c(), new C46499t.a("numberOfAdults", C46503v.m146498b(companion.m147782a())).m146484c());
        __roomConfiguration = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("checkInDate", companion2.m149322a()).m146486e(listM123530q5).m146484c(), new C46499t.a("checkoutDate", companion2.m149322a()).m146486e(listM123530q6).m146484c(), new C46499t.a("regionId", companion3.m149368a()).m146484c(), new C46499t.a("roomConfiguration", C46503v.m146497a(C46503v.m146498b(t23.INSTANCE.m158363a()))).m146486e(listM123530q7).m146484c());
        __onTripsSaveStayAttributes = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion.m147782a())).m146484c());
        __arrivalDate = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion.m147782a())).m146484c());
        __departureDate = listM123530q10;
        C46499t c46499tM146484c2 = new C46499t.a("arrivalDate", companion2.m149322a()).m146486e(listM123530q9).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("departureDate", C46503v.m146498b(companion2.m149322a())).m146486e(listM123530q10).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("destination", C46503v.m146498b(companion3.m149368a())).m146484c();
        EnumC48645jk.Companion companion4 = EnumC48645jk.INSTANCE;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("destinationAirportLocationType", companion4.m152200a()).m146484c(), new C46499t.a("origin", C46503v.m146498b(companion3.m149368a())).m146484c(), new C46499t.a("originAirportLocationType", companion4.m152200a()).m146484c());
        __onFlightsJourneyCriteria = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion3.m149368a())).m146484c(), new C46501u.a("FlightsJourneyCriteria", C41062e.m123518e("FlightsJourneyCriteria")).m146496c(listM123530q11).m146494a());
        __journeyCriterias = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("advancedFilters", C46503v.m146497a(C46503v.m146498b(uz0.INSTANCE.m159449a()))).m146484c(), new C46499t.a("airline", companion3.m149368a()).m146484c(), new C46499t.a("cabinClass", C46503v.m146498b(t11.INSTANCE.m158328a())).m146484c());
        __searchPreferences = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("age", companion.m147782a()).m146484c(), new C46499t.a("type", C46503v.m146498b(fp3.INSTANCE.m150108a())).m146484c());
        __travelers = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("journeyCriterias", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(i51.INSTANCE.m151451a())))).m146486e(listM123530q12).m146484c(), new C46499t.a("searchPreferences", u91.INSTANCE.m159041a()).m146486e(listM123530q13).m146484c(), new C46499t.a("travelers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(cp3.INSTANCE.m148438a())))).m146486e(listM123530q14).m146484c(), new C46499t.a("tripType", C46503v.m146498b(ud1.INSTANCE.m159105b())).m146484c());
        __onPrimaryFlightCriteria = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion3.m149368a())).m146484c(), new C46501u.a("PrimaryFlightCriteria", C41062e.m123518e("PrimaryFlightCriteria")).m146496c(listM123530q15).m146494a());
        __primary = listM123530q16;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("primary", C46503v.m146498b(cw2.INSTANCE.m148541a())).m146486e(listM123530q16).m146484c());
        __onFlightSearchCriteria = listM123518e;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion3.m149368a())).m146484c(), new C46501u.a("FlightSearchCriteria", C41062e.m123518e("FlightSearchCriteria")).m146496c(listM123518e).m146494a());
        __searchCriteria = listM123530q17;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("searchCriteria", C46503v.m146498b(ty0.INSTANCE.m158839a())).m146486e(listM123530q17).m146484c());
        __onTripsSaveFlightSearchAttributes = listM123518e2;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion3.m149368a())).m146484c(), new C46501u.a("TripsSaveActivityAttributes", C41062e.m123518e("TripsSaveActivityAttributes")).m146496c(listM123530q4).m146494a(), new C46501u.a("TripsSaveStayAttributes", C41062e.m123518e("TripsSaveStayAttributes")).m146496c(listM123530q8).m146494a(), new C46501u.a("TripsSaveFlightSearchAttributes", C41062e.m123518e("TripsSaveFlightSearchAttributes")).m146496c(listM123518e2).m146494a(), new C46501u.a("TripsSaveCarOfferAttributes", C41062e.m123518e("TripsSaveCarOfferAttributes")).m146496c(C71445c4.f286297a.m223330a()).m146494a(), new C46501u.a("TripsSavePackageAttributes", C41062e.m123518e("TripsSavePackageAttributes")).m146496c(C71501k4.f286568a.m223386a()).m146494a());
        __attributes = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion3.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion3.m149368a())).m146484c());
        __subscriptionInputs = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("anchorPrice", companion3.m149368a()).m146484c(), new C46499t.a("subscriptionInputs", C46503v.m146497a(C46503v.m146498b(cf1.INSTANCE.m148294a()))).m146486e(listM123530q19).m146484c());
        __subscriptionAttributes = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a(C20314k.a.f69536h, l04.INSTANCE.m153017a()).m146486e(listM123530q18).m146484c(), new C46499t.a("itemId", C46503v.m146498b(companion3.m149368a())).m146484c(), new C46499t.a("pageLocation", zl2.INSTANCE.m163463a()).m146484c(), new C46499t.a("subscriptionAttributes", y14.INSTANCE.m162614a()).m146486e(listM123530q20).m146484c());
        __saveItemInput = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("tripItemId", C46503v.m146498b(companion3.m149368a())).m146484c(), new C46499t.a("tripViewId", C46503v.m146498b(companion3.m149368a())).m146484c(), new C46499t.a("filter", companion3.m149368a()).m146484c(), new C46499t.a("tripEntity", cr3.INSTANCE.m148476a()).m146484c());
        __moveItem = listM123530q22;
        __root = C41063f.m123530q(new C46499t.a("entryPoint", C46503v.m146498b(wq3.INSTANCE.m161869a())).m146484c(), new C46499t.a("saveItemInput", fz3.INSTANCE.m150242a()).m146486e(listM123530q21).m146484c(), new C46499t.a("moveItem", fr3.INSTANCE.m150133a()).m146486e(listM123530q22).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223416a() {
        return __root;
    }
}
