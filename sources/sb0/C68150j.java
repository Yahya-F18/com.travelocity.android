package sb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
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
import md0.i10;
import md0.pf4;
import md0.rf4;
import md0.sf4;
import md0.v44;
import md0.w44;
import org.jetbrains.annotations.NotNull;
import p405le.C43645e;

/* compiled from: ManageExternalItemsEntryPointCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lsb0/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__leftGraphic", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__rightGraphic", "d", "__analytics", "e", "__action", PhoneLaunchActivity.TAG, "__bottomSection", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sb0.j */
/* loaded from: classes16.dex */
public final class C68150j {

    /* renamed from: a */
    @NotNull
    public static final C68150j f272586a = new C68150j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leftGraphic;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightGraphic;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bottomSection;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f272593h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("TripsUIManageExternalItemsEntryPointGraphic", C41062e.m123518e("Icon"));
        C68152l c68152l = C68152l.f272599a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c68152l.m213852a()).m146494a());
        __leftGraphic = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIManageExternalItemsEntryPointGraphic", C41062e.m123518e("Icon")).m146496c(c68152l.m213852a()).m146494a());
        __rightGraphic = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C43645e.f174773a.m137081a()).m146494a());
        __analytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIManageExternalItemsEntryPointAction", C41063f.m123530q("TripsUIManageExternalItemsEntryPointEmptyStateAction", "TripsUIManageExternalItemsEntryPointLinkEmailAction", "TripsUIManageExternalItemsEntryPointManageItemsAction", "TripsUIManageExternalItemsEntryPointOnboardingAction", "TripsUIManageExternalItemsForwardEmailAction")).m146496c(C68149i.f272583a.m213849a()).m146494a());
        __action = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIManageExternalItemsEntryPointCardBottomSection", C41062e.m123518e("TripsUIManageExternalItemsEntryPointCardBottomSection")).m146496c(C68143c.f272556a.m213843a()).m146494a());
        __bottomSection = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("secondaries", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("border", w44.INSTANCE.m161574a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("backgroundTheme", v44.INSTANCE.m161003a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        sf4.Companion companion2 = sf4.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("leftGraphic", C46503v.m146498b(companion2.m157973a())).m146486e(listM123530q).m146484c(), new C46499t.a("rightGraphic", companion2.m157973a()).m146486e(listM123530q2).m146484c(), new C46499t.a("analytics", C46503v.m146498b(i10.INSTANCE.m151380a())).m146486e(listM123530q3).m146484c(), new C46499t.a("action", pf4.INSTANCE.m155629a()).m146486e(listM123530q4).m146484c(), new C46499t.a("bottomSection", rf4.INSTANCE.m156762a()).m146486e(listM123530q5).m146484c());
        f272593h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m213850a() {
        return __root;
    }
}
