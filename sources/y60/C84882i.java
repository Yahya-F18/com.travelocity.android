package y60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import l50.C42997b;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a54;
import md0.ef1;
import md0.oa4;
import md0.ra4;
import md0.ta4;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageGallerySuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Ly60/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__media", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__impressionClickstreamAnalytics", "d", "__gallerySheet", "e", "__floatingButton", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y60.i */
/* loaded from: classes16.dex */
public final class C84882i {

    /* renamed from: a */
    @NotNull
    public static final C84882i f349583a = new C84882i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __media;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionClickstreamAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __gallerySheet;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __floatingButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f349589g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIImageGalleryMedia", C41062e.m123518e("TripsUIImageGalleryMedia")).m146496c(C84878e.f349565a.m267085a()).m146494a());
        __media = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(C42997b.f171405a.m135618a()).m146494a());
        __impressionClickstreamAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIImageGalleryCarouselSheet", C41062e.m123518e("TripsUIImageGalleryCarouselSheet")).m146496c(C84874a.f349546a.m267081a()).m146494a());
        __gallerySheet = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIImageGalleryFloatingButton", C41062e.m123518e("TripsUIImageGalleryFloatingButton")).m146496c(C84884k.f349596a.m267091a()).m146494a());
        __floatingButton = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("media", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ta4.INSTANCE.m158498a())))).m146486e(listM123530q).m146484c(), new C46499t.a("impressionClickstreamAnalytics", C46503v.m146498b(a54.INSTANCE.m147094a())).m146486e(listM123530q2).m146484c(), new C46499t.a("gallerySheet", C46503v.m146498b(oa4.INSTANCE.m154946a())).m146486e(listM123530q3).m146484c(), new C46499t.a("floatingButton", ra4.INSTANCE.m156692a()).m146486e(listM123530q4).m146484c());
        f349589g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m267089a() {
        return __root;
    }
}
