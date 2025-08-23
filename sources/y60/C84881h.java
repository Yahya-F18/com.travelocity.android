package y60;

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
import md0.fm4;
import org.jetbrains.annotations.NotNull;
import u50.C74827k0;

/* compiled from: ImageGallerySheetToolbarSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ly60/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__closeClickstreamAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__gridViewButton", "d", "__listViewButton", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y60.h */
/* loaded from: classes16.dex */
public final class C84881h {

    /* renamed from: a */
    @NotNull
    public static final C84881h f349577a = new C84881h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeClickstreamAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __gridViewButton;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listViewButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f349582f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(C42997b.f171405a.m135618a()).m146494a());
        __closeClickstreamAnalytics = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("TripsUITertiaryButton", C41062e.m123518e("TripsUITertiaryButton"));
        C74827k0 c74827k0 = C74827k0.f302529a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c74827k0.m235102a()).m146494a());
        __gridViewButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUITertiaryButton", C41062e.m123518e("TripsUITertiaryButton")).m146496c(c74827k0.m235102a()).m146494a());
        __listViewButton = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("title", companion.m149368a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("closeText", companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("closeAccessibility", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("closeClickstreamAnalytics", a54.INSTANCE.m147094a()).m146486e(listM123530q).m146484c();
        fm4.Companion companion2 = fm4.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, new C46499t.a("gridViewButton", C46503v.m146498b(companion2.m150067a())).m146486e(listM123530q2).m146484c(), new C46499t.a("listViewButton", C46503v.m146498b(companion2.m150067a())).m146486e(listM123530q3).m146484c());
        f349582f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m267088a() {
        return __root;
    }
}
