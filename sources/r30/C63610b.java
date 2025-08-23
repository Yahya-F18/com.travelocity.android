package r30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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
import md0.ns3;
import md0.qr4;
import md0.tq4;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: TripsAlbumCardFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lr30/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__icons", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", "__image", "e", "__impressionTracking", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r30.b */
/* loaded from: classes16.dex */
public final class C63610b {

    /* renamed from: a */
    @NotNull
    public static final C63610b f253804a = new C63610b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icons;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionTracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsAlbumCardIcon", C41062e.m123518e("TripsAlbumCardIcon")).m146496c(C63611c.f253810a.m198066a()).m146494a());
        __icons = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C63612d.f253813a.m198067a()).m146494a());
        __action = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __image = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __impressionTracking = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("secondaries", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("icons", C46503v.m146497a(C46503v.m146498b(ns3.INSTANCE.m154653a()))).m146486e(listM123530q).m146484c(), new C46499t.a("action", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q2).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123530q3).m146484c(), new C46499t.a("impressionTracking", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m198065a() {
        return __root;
    }
}
