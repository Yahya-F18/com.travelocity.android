package ml;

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
import md0.tm0;
import md0.tr0;
import md0.vp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31941s1;
import p405le.C43643d;
import p750xr.C83636g;

/* compiled from: EgMagazineResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lml/p;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__impression", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__heading", "d", "__bottomLink", "e", "__cards", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ml.p */
/* loaded from: classes13.dex */
public final class C52435p {

    /* renamed from: a */
    @NotNull
    public static final C52435p f209963a = new C52435p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bottomLink;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f209969g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __impression = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(C83636g.f344881a.m263574a()).m146494a());
        __heading = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardLink", C41062e.m123518e("EGDSStandardLink")).m146496c(C31941s1.f120045a.m94628a()).m146494a());
        __bottomLink = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGMagazineCard", C41062e.m123518e("EGMagazineCard")).m146496c(C52434o.f209953a.m164884a()).m146494a());
        __cards = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("impression", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q).m146484c(), new C46499t.a("heading", C46503v.m146498b(tm0.INSTANCE.m158659a())).m146486e(listM123530q2).m146484c(), new C46499t.a("bottomLink", vp0.INSTANCE.m161314a()).m146486e(listM123530q3).m146484c(), new C46499t.a("cards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(tr0.INSTANCE.m158737a())))).m146486e(listM123530q4).m146484c());
        f209969g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m164885a() {
        return __root;
    }
}
