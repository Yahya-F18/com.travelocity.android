package py;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.hy1;
import md0.m12;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p405le.C43672r0;

/* compiled from: LodgingGalleryCarouselSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpy/l0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__media", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__intersectionAnalytics", "d", "__imageClickAnalytics", "e", "__navClickAnalytics", PhoneLaunchActivity.TAG, "__adaptExAnalyticsAttemptEvents", "g", "__adaptExAnalyticsSuccessEvents", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py.l0 */
/* loaded from: classes15.dex */
public final class C61603l0 {

    /* renamed from: a */
    @NotNull
    public static final C61603l0 f244995a = new C61603l0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __media;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __intersectionAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __imageClickAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __navClickAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adaptExAnalyticsAttemptEvents;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adaptExAnalyticsSuccessEvents;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", companion.m149368a()).m146484c(), new C46499t.a("trackingId", companion.m149368a()).m146484c(), new C46501u.a("LodgingMediaItem", C41062e.m123518e("LodgingMediaItem")).m146496c(C61612o0.f245031a.m192325a()).m146494a());
        __media = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43672r0 c43672r0 = C43672r0.f174872a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43672r0.m137108a()).m146494a());
        __intersectionAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43672r0.m137108a()).m146494a());
        __imageClickAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __navClickAnalytics = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("LodgingAdaptExAnalyticsEvent", C41062e.m123518e("LodgingAdaptExAnalyticsEvent"));
        C61605m c61605m = C61605m.f245006a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c61605m.m192318a()).m146494a());
        __adaptExAnalyticsAttemptEvents = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingAdaptExAnalyticsEvent", C41062e.m123518e("LodgingAdaptExAnalyticsEvent")).m146496c(c61605m.m192318a()).m146494a());
        __adaptExAnalyticsSuccessEvents = listM123530q6;
        C46499t c46499tM146484c3 = new C46499t.a("accessibilityHeadingText", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("media", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(m12.INSTANCE.m153597a())))).m146486e(listM123530q).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("intersectionAnalytics", companion2.m147017a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("imageClickAnalytics", companion2.m147017a()).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("nextButtonText", companion.m149368a()).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("previousButtonText", companion.m149368a()).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("navClickAnalytics", companion2.m147017a()).m146486e(listM123530q4).m146484c();
        hy1.Companion companion3 = hy1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, new C46499t.a("adaptExAnalyticsAttemptEvents", C46503v.m146497a(C46503v.m146498b(companion3.m151326a()))).m146486e(listM123530q5).m146484c(), new C46499t.a("adaptExAnalyticsSuccessEvents", C46503v.m146497a(C46503v.m146498b(companion3.m151326a()))).m146486e(listM123530q6).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m192316a() {
        return __root;
    }
}
