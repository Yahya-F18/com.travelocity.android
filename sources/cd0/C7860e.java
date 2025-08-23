package cd0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f60.C26431c;
import f60.C26434f;
import f60.C26435g;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.c54;
import md0.ef1;
import md0.ok0;
import md0.tw3;
import md0.ug4;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p405le.C43663n;

/* compiled from: TripUIFullScreenMapSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcd0/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__map", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__impressionAnalytics", "d", "__cards", "e", "__closeButton", PhoneLaunchActivity.TAG, "__enrichedCards", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd0.e */
/* loaded from: classes16.dex */
public final class C7860e {

    /* renamed from: a */
    @NotNull
    public static final C7860e f40327a = new C7860e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __map;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __enrichedCards;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f40334h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicMap", C41062e.m123518e("EGDSBasicMap")).m146496c(C43663n.f174827a.m137099a()).m146494a());
        __map = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __impressionAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIMapItemCard", C41062e.m123518e("TripsUIMapItemCard")).m146496c(C7865j.f40356a.m32345a()).m146494a());
        __cards = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUICloseMapFloatingActionButton", C41062e.m123518e("TripsUICloseMapFloatingActionButton")).m146496c(C7864i.f40351a.m32344a()).m146494a());
        __closeButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsPlannedItemCard", C41062e.m123518e("TripsPlannedItemCard")).m146496c(C26431c.f96372a.m78621a()).m146494a(), new C46501u.a("TripsUIBookedItemCard", C41062e.m123518e("TripsUIBookedItemCard")).m146496c(C26434f.f96401a.m78624a()).m146494a(), new C46501u.a("TripsUICanceledItemCard", C41062e.m123518e("TripsUICanceledItemCard")).m146496c(C26435g.f96415a.m78625a()).m146494a());
        __enrichedCards = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("map", C46503v.m146498b(ok0.INSTANCE.m155079a())).m146486e(listM123530q).m146484c(), new C46499t.a("impressionAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q2).m146484c(), new C46499t.a("cards", C46503v.m146497a(C46503v.m146498b(ug4.INSTANCE.m159152a()))).m146486e(listM123530q3).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_CLOSE_BUTTON, C46503v.m146498b(c54.INSTANCE.m148148a())).m146486e(listM123530q4).m146484c(), new C46499t.a("enrichedCards", C46503v.m146497a(C46503v.m146498b(tw3.INSTANCE.m158816a()))).m146486e(listM123530q5).m146484c());
        f40334h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m32340a() {
        return __root;
    }
}
