package r50;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.ef1;
import md0.l44;
import md0.ns3;
import md0.pr4;
import md0.qr4;
import md0.th1;
import md0.tq4;
import md0.uq4;
import md0.xm1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: ERTripsAlbumCardFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lr50/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__resource", "d", "__action", "e", "__icons1", PhoneLaunchActivity.TAG, "__icons", "g", "__impressionTracking", "h", "__image", "i", "__button", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r50.a */
/* loaded from: classes16.dex */
public final class C63680a {

    /* renamed from: a */
    @NotNull
    public static final C63680a f254065a = new C63680a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icons1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icons;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionTracking;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f254075k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __resource = listM123518e;
        C46499t c46499tM146484c2 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("analytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q).m146484c(), new C46499t.a("resource", C46503v.m146498b(pr4.INSTANCE.m155782a())).m146486e(listM123518e).m146484c(), new C46499t.a("target", C46503v.m146498b(uq4.INSTANCE.m159326a())).m146484c(), new C46499t.a("useRelativePath", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c());
        __action = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __icons1 = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("icons", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(th1.INSTANCE.m158586a())))).m146486e(listM123530q3).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c());
        __icons = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __impressionTracking = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __image = listM123530q6;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("primary", companion.m149368a()).m146484c());
        __button = listM123518e2;
        __root = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("secondaries", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("action", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q2).m146484c(), new C46499t.a("icons", C46503v.m146497a(C46503v.m146498b(ns3.INSTANCE.m154653a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("impressionTracking", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q5).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123530q6).m146484c(), new C46499t.a("button", l44.INSTANCE.m153097a()).m146486e(listM123518e2).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        f254075k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m198256a() {
        return __root;
    }
}
