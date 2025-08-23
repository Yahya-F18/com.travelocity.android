package i30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import h30.C31270a;
import h30.C31271b;
import h30.C31272c;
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
import md0.fl2;
import md0.hk0;
import md0.mo1;
import md0.oo0;
import md0.qp1;
import md0.sq4;
import md0.tm3;
import md0.um3;
import md0.v33;
import md0.vm3;
import md0.wm3;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p288he.C31887f;
import p405le.C43644d0;
import p790yw.C86237s;
import sx.C70164i;

/* compiled from: AndroidMultiItemStepIndicatorQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Li30/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__label", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__changeSelection", "d", "__steps", "e", "__badge", PhoneLaunchActivity.TAG, "__priceSummary", "g", "__graphic", "h", "__badge1", "i", "__installmentPlan", "j", "__priceLockup", "k", "__multiItemStepIndicator", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i30.a */
/* loaded from: classes15.dex */
public final class C33560a {

    /* renamed from: a */
    @NotNull
    public static final C33560a f126731a = new C33560a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __label;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeSelection;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __steps;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSummary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge1;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __installmentPlan;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceLockup;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiItemStepIndicator;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightStepIndicatorLabel", C41062e.m123518e("FlightStepIndicatorLabel")).m146496c(C31271b.f117141a.m93210a()).m146494a());
        __label = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("StepIndicatorChangeSelection", C41063f.m123530q("FlightStepIndicatorChangeSelection", "SimpleStepIndicatorChangeSelection")).m146496c(C31272c.f117144a.m93211a()).m146494a(), new C46501u.a("FlightStepIndicatorChangeSelection", C41062e.m123518e("FlightStepIndicatorChangeSelection")).m146496c(C31270a.f117139a.m93209a()).m146494a());
        __changeSelection = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("a11yLabel", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("currentStep", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(vm3.INSTANCE.m161264a())).m146486e(listM123530q).m146484c(), new C46499t.a("changeSelection", um3.INSTANCE.m159235a()).m146486e(listM123530q2).m146484c());
        __steps = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge")).m146496c(C31887f.f119866a.m94574a()).m146494a());
        __badge = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUIPrice", C41062e.m123518e("PackageUIPrice")).m146496c(C86237s.f355972a.m270712a()).m146494a(), new C46499t.a("badge", hk0.INSTANCE.m151098a()).m146486e(listM123530q4).m146484c());
        __priceSummary = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C70164i.f280858a.m218873a()).m146494a(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(C43644d0.f174770a.m137080a()).m146494a());
        __graphic = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("egdsElementId", companion.m149368a()).m146484c(), new C46499t.a("size", companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c(), new C46499t.a("theme", companion.m149368a()).m146484c(), new C46499t.a("graphic", sq4.INSTANCE.m158149a()).m146486e(listM123530q6).m146484c());
        __badge1 = listM123530q7;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("totalPrice", C46503v.m146498b(companion.m149368a())).m146484c());
        __installmentPlan = listM123518e;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("priceSummary", C46503v.m146498b(fl2.INSTANCE.m150041a())).m146486e(listM123530q5).m146484c(), new C46499t.a("a11yPrice", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("lockupPrice", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("priceSubtextStandard", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("strikeThroughDialogText", companion.m149368a()).m146484c(), new C46499t.a("strikeThroughPrice", companion.m149368a()).m146484c(), new C46499t.a("badge", oo0.INSTANCE.m155135a()).m146486e(listM123530q7).m146484c(), new C46499t.a("installmentPlan", qp1.INSTANCE.m156325a()).m146486e(listM123518e).m146484c());
        __priceLockup = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("steps", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(mo1.INSTANCE.m153951a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("priceLockup", wm3.INSTANCE.m161811a()).m146486e(listM123530q8).m146484c());
        __multiItemStepIndicator = listM123530q9;
        C46499t.a aVar = new C46499t.a("multiItemStepIndicator", C46503v.m146498b(tm3.INSTANCE.m158665a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160626a6()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160640b6()).m146463b(new C46464b0("journeyContinuationId")).m146462a(), new C46491p.a(companion2.m160654c6()).m146463b(new C46464b0("multiItemPriceToken")).m146462a(), new C46491p.a(companion2.m160668d6()).m146463b(new C46464b0("multiItemSessionId")).m146462a(), new C46491p.a(companion2.m160682e6()).m146463b(new C46464b0(UrlParamsAndKeys.obidParam)).m146462a())).m146486e(listM123530q9).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m99686a() {
        return __root;
    }
}
