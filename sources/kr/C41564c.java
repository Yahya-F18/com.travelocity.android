package kr;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.a71;
import md0.b71;
import md0.ef1;
import md0.g21;
import md0.sq4;
import md0.u31;
import md0.vh1;
import md0.x61;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsMerchHubAncillaryAvailFailureSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lkr/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onIcon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__graphic", "d", "__primaryButton", "e", "__tertiaryButton", PhoneLaunchActivity.TAG, "__content1", "g", "__sheet", "h", "__content", "i", "__analyticsList", "j", "__onFlightsTriggerDialogOrSheetAction", "k", "__action", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kr.c */
/* loaded from: classes14.dex */
public final class C41564c {

    /* renamed from: a */
    @NotNull
    public static final C41564c f165170a = new C41564c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIcon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tertiaryButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content1;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sheet;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsTriggerDialogOrSheetAction;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: m */
    public static final int f165182m;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("spotLight", vh1.INSTANCE.m161180a()).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("withBackground", ye1.INSTANCE.m162790a()).m146484c());
        __onIcon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(listM123530q).m146494a());
        __graphic = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsExperienceActionButton", C41062e.m123518e("FlightsExperienceActionButton"));
        C41573l c41573l = C41573l.f165260a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c41573l.m131038a()).m146494a());
        __primaryButton = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsExperienceActionButton", C41062e.m123518e("FlightsExperienceActionButton")).m146496c(c41573l.m131038a()).m146494a());
        __tertiaryButton = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("graphic", C46503v.m146498b(sq4.INSTANCE.m158149a())).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c();
        u31.Companion companion2 = u31.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("primaryButton", C46503v.m146498b(companion2.m158942a())).m146486e(listM123530q3).m146484c(), new C46499t.a("tertiaryButton", companion2.m158942a()).m146486e(listM123530q4).m146484c());
        __content1 = listM123530q5;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("content", C46503v.m146498b(b71.INSTANCE.m147678a())).m146486e(listM123530q5).m146484c());
        __sheet = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("sheet", C46503v.m146498b(a71.INSTANCE.m147112a())).m146486e(listM123518e).m146484c());
        __content = listM123518e2;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __analyticsList = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("analyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a())))).m146486e(listM123530q6).m146484c());
        __onFlightsTriggerDialogOrSheetAction = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsTriggerDialogOrSheetAction", C41062e.m123518e("FlightsTriggerDialogOrSheetAction")).m146496c(listM123530q7).m146494a());
        __action = listM123530q8;
        __root = C41063f.m123530q(new C46499t.a("content", x61.INSTANCE.m162140a()).m146486e(listM123518e2).m146484c(), new C46499t.a("action", C46503v.m146498b(g21.INSTANCE.m150284a())).m146486e(listM123530q8).m146484c());
        f165182m = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m131029a() {
        return __root;
    }
}
