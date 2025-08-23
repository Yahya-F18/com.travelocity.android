package nl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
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
import md0.bp3;
import md0.ef1;
import md0.uo3;
import md0.v33;
import md0.vp0;
import md0.zo3;
import ml.C52420a0;
import ml.C52431l;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: TravelStoryCarouselQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lnl/f;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__carousel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__videoContentSection", "d", "__watchAllItem", "e", "__watchMoreVideosLink", PhoneLaunchActivity.TAG, "__clientSideAnalytics", "g", "__travelStoryCarousel", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nl.f */
/* loaded from: classes13.dex */
public final class C55391f {

    /* renamed from: a */
    @NotNull
    public static final C55391f f219306a = new C55391f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carousel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __videoContentSection;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __watchAllItem;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __watchMoreVideosLink;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelStoryCarousel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f219314i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("TravelStoryVideoContentSection", C41062e.m123518e("TravelStoryVideoContentSection"));
        C52420a0 c52420a0 = C52420a0.f209871a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52420a0.m164870a()).m146494a());
        __carousel = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TravelStoryVideoContentSection", C41062e.m123518e("TravelStoryVideoContentSection")).m146496c(c52420a0.m164870a()).m146494a());
        __videoContentSection = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("watchAllTitle", C46503v.m146498b(companion.m149368a())).m146484c();
        zo3.Companion companion2 = zo3.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("videoContentSection", C46503v.m146498b(companion2.m163510a())).m146486e(listM123530q2).m146484c());
        __watchAllItem = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardLink", C41062e.m123518e("EGDSStandardLink")).m146496c(C52431l.f209937a.m164881a()).m146494a());
        __watchMoreVideosLink = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __clientSideAnalytics = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion.m149368a()).m146484c(), new C46499t.a("carousel", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m163510a())))).m146486e(listM123530q).m146484c(), new C46499t.a("watchAllItem", C46503v.m146498b(bp3.INSTANCE.m147926a())).m146486e(listM123530q3).m146484c(), new C46499t.a("watchMoreVideosLink", vp0.INSTANCE.m161314a()).m146486e(listM123530q4).m146484c(), new C46499t.a("clientSideAnalytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q5).m146484c());
        __travelStoryCarousel = listM123530q6;
        C46499t.a aVar2 = new C46499t.a("travelStoryCarousel", uo3.INSTANCE.m159267a());
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160700fa()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160714ga()).m146463b(new C46464b0("moduleName")).m146462a())).m146486e(listM123530q6).m146484c());
        f219314i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m172511a() {
        return __root;
    }
}
