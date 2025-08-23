package p706wj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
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
import md0.a10;
import md0.ab3;
import md0.bb3;
import md0.ca3;
import md0.ef1;
import md0.f02;
import md0.g02;
import md0.ic3;
import md0.nb3;
import md0.p02;
import md0.uc3;
import md0.v22;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import py.C61625s1;
import py.C61639x0;
import se.C68276a4;
import se.C68557w3;

/* compiled from: ShoppingCompareTableQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lwj/g1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__error", "d", "__impressionAnalytics", "e", "__analytics", PhoneLaunchActivity.TAG, "__onShoppingNavigateToOverlay", "g", "__actions", "h", "__overlays", "i", "__shoppingJoinListContainer", "j", "__body", "k", "__onShoppingProductCardSheetListContent", "l", "__content1", "m", "__onShoppingCompareSectionViewContentContainer", "n", "__containers", "o", "__compareSection", "p", "__propertyCompare", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.g1 */
/* loaded from: classes13.dex */
public final class C79518g1 {

    /* renamed from: a */
    @NotNull
    public static final C79518g1 f327922a = new C79518g1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __error;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingNavigateToOverlay;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __overlays;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingJoinListContainer;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __body;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingProductCardSheetListContent;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingCompareSectionViewContentContainer;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __containers;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __compareSection;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyCompare;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: r */
    public static final int f327939r;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCompareSection", C41062e.m123518e("LodgingCompareSection")).m146496c(C68276a4.f273276a.m214184a()).m146494a());
        __content = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingErrorResponse", C41062e.m123518e("LodgingErrorResponse")).m146496c(C68557w3.f274733a.m214465a()).m146494a());
        __error = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __impressionAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __analytics = listM123530q4;
        C46499t c46499tM146484c = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c, new C46499t.a("analytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q4).m146484c(), new C46499t.a("actionId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("overlayId", C46503v.m146498b(companion.m149368a())).m146484c());
        __onShoppingNavigateToOverlay = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingNavigateToOverlay", C41062e.m123518e("ShoppingNavigateToOverlay")).m146496c(listM123530q5).m146494a());
        __actions = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingOverlayContainer", C41062e.m123518e("ShoppingOverlayContainer")).m146496c(C61639x0.f245169a.m192352a()).m146494a());
        __overlays = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(ca3.INSTANCE.m148228a()))).m146486e(listM123530q6).m146484c(), new C46499t.a("overlays", C46503v.m146497a(C46503v.m146498b(ic3.INSTANCE.m151550a()))).m146486e(listM123530q7).m146484c());
        __shoppingJoinListContainer = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingProductCardSheetListBodySection", C41062e.m123518e("ShoppingProductCardSheetListBodySection")).m146496c(C61625s1.f245106a.m192338a()).m146494a());
        __body = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("body", C46503v.m146497a(C46503v.m146498b(uc3.INSTANCE.m159085a()))).m146486e(listM123530q9).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __onShoppingProductCardSheetListContent = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingProductCardSheetListContent", C41062e.m123518e("ShoppingProductCardSheetListContent")).m146496c(listM123530q10).m146494a());
        __content1 = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("contentId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("content", C46503v.m146498b(ab3.INSTANCE.m147166a())).m146486e(listM123530q11).m146484c());
        __onShoppingCompareSectionViewContentContainer = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingCompareSectionViewContentContainer", C41062e.m123518e("ShoppingCompareSectionViewContentContainer")).m146496c(listM123530q12).m146494a());
        __containers = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("content", f02.INSTANCE.m149705a()).m146486e(listM123530q).m146484c(), new C46499t.a("error", p02.INSTANCE.m155340a()).m146486e(listM123530q2).m146484c(), new C46499t.a("impressionAnalytics", companion2.m147017a()).m146486e(listM123530q3).m146484c(), new C46499t.a("shoppingJoinListContainer", nb3.INSTANCE.m154323a()).m146486e(listM123530q8).m146484c(), new C46499t.a("containers", C46503v.m146497a(C46503v.m146498b(bb3.INSTANCE.m147734a()))).m146486e(listM123530q13).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __compareSection = listM123530q14;
        C46499t.a aVar = new C46499t.a("compareSection", C46503v.m146498b(g02.INSTANCE.m150254a()));
        v22.Companion companion3 = v22.INSTANCE;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion3.m159515b()).m146463b(new C46464b0("criteria")).m146462a(), new C46491p.a(companion3.m159516c()).m146463b(new C46464b0("propertyIds")).m146462a(), new C46491p.a(companion3.m159517d()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a(), new C46491p.a(companion3.m159518e()).m146463b(new C46464b0("tripItems")).m146462a())).m146486e(listM123530q14).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __propertyCompare = listM123530q15;
        __root = C41062e.m123518e(new C46499t.a("propertyCompare", companion3.m159514a()).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160476P7()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q15).m146484c());
        f327939r = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250694a() {
        return __root;
    }
}
