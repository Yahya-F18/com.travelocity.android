package p454nt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import md0.bh1;
import md0.ch1;
import md0.ef1;
import md0.gf3;
import md0.iq3;
import md0.jq4;
import md0.kr4;
import md0.qr4;
import md0.rs0;
import md0.tg1;
import md0.ug1;
import md0.v33;
import md0.wm1;
import md0.xq4;
import md0.zg1;
import mt.C53140k;
import mt.C53150u;
import org.jetbrains.annotations.NotNull;
import p405le.C43681y;
import p750xr.C83612a;

/* compiled from: HelpCenterTripViewQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lnt/l;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__goToTrips", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__tripInfos", "d", "__allTrips", "e", "__existingBooking", PhoneLaunchActivity.TAG, "__illustration", "g", "__startShopping", "h", "__emptyState", "i", "__trip", "j", "__helpCenterTripView", "k", "__action", "l", "__dismissButton", "m", "__illustration1", "n", "__action1", "o", "__signInButton", "p", "__helpCenterSignInCTAView", "q", "__helpCenterPersonalization", "r", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nt.l */
/* loaded from: classes14.dex */
public final class C56017l {

    /* renamed from: a */
    @NotNull
    public static final C56017l f222394a = new C56017l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __goToTrips;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripInfos;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __allTrips;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __existingBooking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __illustration;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __startShopping;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __emptyState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trip;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __helpCenterTripView;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismissButton;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __illustration1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __signInButton;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __helpCenterSignInCTAView;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __helpCenterPersonalization;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: s */
    public static final int f222412s;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("primary", companion.m149368a()).m146484c());
        __goToTrips = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HelpCenterTripInfo", C41062e.m123518e("HelpCenterTripInfo")).m146496c(C53150u.f213138a.m166789a()).m146494a());
        __tripInfos = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("header", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tabTitle", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tripInfos", C46503v.m146497a(C46503v.m146498b(ch1.INSTANCE.m148322a()))).m146486e(listM123530q).m146484c());
        __allTrips = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HelpCenterIntentButtons", C41062e.m123518e("HelpCenterIntentButtons")).m146496c(C53140k.f213074a.m166779a()).m146494a());
        __existingBooking = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c());
        __illustration = listM123530q4;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("primary", companion.m149368a()).m146484c());
        __startShopping = listM123518e2;
        C46499t c46499tM146484c = new C46499t.a("existingBooking", ug1.INSTANCE.m159146a()).m146486e(listM123530q3).m146484c();
        wm1.Companion c51335a = wm1.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("illustration", c51335a.m161807a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c();
        kr4.Companion c48891a = kr4.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, new C46499t.a("startShopping", c48891a.m152872a()).m146486e(listM123518e2).m146484c());
        __emptyState = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("header", companion.m149368a()).m146484c(), new C46499t.a("goToTrips", c48891a.m152872a()).m146486e(listM123518e).m146484c(), new C46499t.a("allTrips", C46503v.m146497a(C46503v.m146498b(iq3.INSTANCE.m151745a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("emptyState", rs0.INSTANCE.m156940a()).m146486e(listM123530q5).m146484c());
        __trip = listM123530q6;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(UrlParamsAndKeys.tripParam, bh1.INSTANCE.m147810a()).m146486e(listM123530q6).m146484c());
        __helpCenterTripView = listM123518e3;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction"));
        C83612a c83612a = C83612a.f344761a;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c4, aVar.m146496c(c83612a.m263550a()).m146494a());
        __action = listM123530q7;
        C46499t c46499tM146484c5 = new C46499t.a("primary", companion.m149368a()).m146484c();
        jq4.Companion companion2 = jq4.INSTANCE;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(c46499tM146484c5, new C46499t.a("action", companion2.m152290a()).m146486e(listM123530q7).m146484c());
        __dismissButton = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Illustration", C41062e.m123518e("Illustration")).m146496c(C43681y.f174894a.m137117a()).m146494a());
        __illustration1 = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(c83612a.m263550a()).m146494a());
        __action1 = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("action", companion2.m152290a()).m146486e(listM123530q10).m146484c());
        __signInButton = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("dismissButton", C46503v.m146498b(c48891a.m152872a())).m146486e(listM123530q8).m146484c(), new C46499t.a("illustration", C46503v.m146498b(c51335a.m161807a())).m146486e(listM123530q9).m146484c(), new C46499t.a("signInButton", C46503v.m146498b(xq4.INSTANCE.m162441a())).m146486e(listM123530q11).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c());
        __helpCenterSignInCTAView = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("helpCenterTripView", zg1.INSTANCE.m163380a()).m146486e(listM123518e3).m146484c(), new C46499t.a("helpCenterSignInCTAView", gf3.INSTANCE.m150503a()).m146486e(listM123530q12).m146484c());
        __helpCenterPersonalization = listM123530q13;
        C46499t.a aVar2 = new C46499t.a("helpCenterPersonalization", C46503v.m146498b(tg1.INSTANCE.m158574a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160722h4()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160736i4()).m146463b(new C46464b0("tripId")).m146462a())).m146486e(listM123530q13).m146484c());
        f222412s = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m174807a() {
        return __root;
    }
}
