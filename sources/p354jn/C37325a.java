package p354jn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import in.C34966b;
import in.C34967c;
import in.C34969e;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.ef1;
import md0.le0;
import md0.pm0;
import md0.re0;
import md0.te0;
import md0.v33;
import md0.zq4;
import org.jetbrains.annotations.NotNull;
import p215en.C25209n;
import p215en.C25215q;

/* compiled from: DestinationGuideHeadingQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljn/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__button", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__destinationBadges", "d", "__expandoPeek", "e", "__gallery", PhoneLaunchActivity.TAG, "__impression", "g", "__destinationHeading", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jn.a */
/* loaded from: classes14.dex */
public final class C37325a {

    /* renamed from: a */
    @NotNull
    public static final C37325a f143338a = new C37325a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destinationBadges;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expandoPeek;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __gallery;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destinationHeading;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f143346i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(C34969e.f133308a.m104541a()).m146494a());
        __button = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationBadges", C41062e.m123518e("DestinationBadges")).m146496c(C25209n.f90732a.m74878a()).m146494a());
        __destinationBadges = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSExpandoPeek", C41062e.m123518e("EGDSExpandoPeek")).m146496c(C34966b.f133292a.m104538a()).m146494a());
        __expandoPeek = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationGallery", C41062e.m123518e("DestinationGallery")).m146496c(C34967c.f133297a.m104539a()).m146494a());
        __gallery = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C25215q.f90752a.m74884a()).m146494a());
        __impression = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("button", zq4.INSTANCE.m163540a()).m146486e(listM123530q).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion.m149368a()).m146484c(), new C46499t.a("destinationBadges", C46503v.m146498b(le0.INSTANCE.m153227a())).m146486e(listM123530q2).m146484c(), new C46499t.a("expandoPeek", pm0.INSTANCE.m155710a()).m146486e(listM123530q3).m146484c(), new C46499t.a("gallery", C46503v.m146498b(re0.INSTANCE.m156738a())).m146486e(listM123530q4).m146484c(), new C46499t.a("impression", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q5).m146484c());
        __destinationHeading = listM123530q6;
        C46499t.a aVar = new C46499t.a("destinationHeading", te0.INSTANCE.m158542a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160443N2()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160457O2()).m146463b(C41077t.m123594n(TuplesKt.m122991a("imageLimit", new C46464b0("imageLimit")), TuplesKt.m122991a(ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, new C46464b0(ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME)), TuplesKt.m122991a("source", new C46464b0("source")))).m146462a())).m146486e(listM123530q6).m146484c());
        f143346i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m111565a() {
        return __root;
    }
}
