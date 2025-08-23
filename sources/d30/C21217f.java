package d30;

import c30.C7456h;
import c30.C7457i;
import c30.C7459k;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.am3;
import md0.dm3;
import md0.ef1;
import md0.ml3;
import md0.tq4;
import org.jetbrains.annotations.NotNull;
import p384ko.C40956a1;
import p405le.C43649g;

/* compiled from: MultiListingAdQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ld30/f;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__carouselAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__beacons", "d", "__link", "e", "__multiListingAd", PhoneLaunchActivity.TAG, "__sponsoredContent", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d30.f */
/* loaded from: classes15.dex */
public final class C21217f {

    /* renamed from: a */
    @NotNull
    public static final C21217f f73128a = new C21217f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carouselAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __beacons;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __link;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiListingAd;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sponsoredContent;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43649g.f174782a.m137085a()).m146494a());
        __carouselAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SponsoredContentBeacons", C41062e.m123518e("SponsoredContentBeacons")).m146496c(C7459k.f38547a.m31332a()).m146494a());
        __beacons = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C40956a1.f159500a.m122811a()).m146494a());
        __link = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SponsoredContentMultiListingAd", C41062e.m123518e("SponsoredContentMultiListingAd")).m146496c(C7457i.f38540a.m31330a()).m146494a(), new C46501u.a("SponsoredContentMultiListingAd", C41062e.m123518e("SponsoredContentMultiListingAd")).m146496c(C7456h.f38536a.m31329a()).m146494a(), new C46499t.a("carouselAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q).m146484c(), new C46499t.a("beacons", ml3.INSTANCE.m153913a()).m146486e(listM123530q2).m146484c(), new C46499t.a("link", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q3).m146484c());
        __multiListingAd = listM123530q4;
        C46499t.a aVar = new C46499t.a("multiListingAd", am3.INSTANCE.m147336a());
        dm3.Companion companion2 = dm3.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m148960q()).m146463b(new C46464b0("configurationIdentifier")).m146462a(), new C46491p.a(companion2.m148961r()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m148962s()).m146463b(new C46464b0("minCarouselCards")).m146462a(), new C46491p.a(companion2.m148963t()).m146463b(new C46464b0("pageId")).m146462a(), new C46491p.a(companion2.m148964u()).m146463b(new C46464b0("searchCriteria")).m146462a(), new C46491p.a(companion2.m148965v()).m146463b(new C46464b0("shoppingContextInput")).m146462a(), new C46491p.a(companion2.m148966w()).m146463b(new C46464b0("sponsoredContentContext")).m146462a())).m146486e(listM123530q4).m146484c());
        __sponsoredContent = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("sponsoredContent", C46503v.m146498b(companion2.m148944a())).m146486e(listM123518e).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m62356a() {
        return __root;
    }
}
