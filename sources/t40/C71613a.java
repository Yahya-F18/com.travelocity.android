package t40;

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
import md0.c34;
import md0.ef1;
import md0.fh4;
import md0.i10;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p405le.C43645e;
import s40.C67903h;

/* compiled from: TripsAttachSavingsBannerQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lt40/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__impressionAnalytics", "d", "__onTripsUIAttachSavingsBanner", "e", "__tripsAttachSavings", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t40.a */
/* loaded from: classes16.dex */
public final class C71613a {

    /* renamed from: a */
    @NotNull
    public static final C71613a f286989a = new C71613a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripsUIAttachSavingsBanner;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsAttachSavings;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f286995g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIMessagingActionCard", C41062e.m123518e("TripsUIMessagingActionCard")).m146496c(C67903h.f271481a.m213176a()).m146494a());
        __content = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C43645e.f174773a.m137081a()).m146494a());
        __impressionAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("content", C46503v.m146498b(fh4.INSTANCE.m149988a())).m146486e(listM123530q).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(i10.INSTANCE.m151380a())).m146486e(listM123530q2).m146484c());
        __onTripsUIAttachSavingsBanner = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIAttachSavingsBanner", C41062e.m123518e("TripsUIAttachSavingsBanner")).m146496c(listM123530q3).m146494a());
        __tripsAttachSavings = listM123530q4;
        C46499t.a aVar = new C46499t.a("tripsAttachSavings", c34.INSTANCE.m148120a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160438Mb()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160452Nb()).m146463b(new C46464b0("lob")).m146462a(), new C46491p.a(companion2.m160466Ob()).m146463b(new C46464b0("orderId")).m146462a(), new C46491p.a(companion2.m160480Pb()).m146463b(new C46464b0("tripId")).m146462a(), new C46491p.a(companion2.m160494Qb()).m146463b(new C46464b0("variant")).m146462a())).m146486e(listM123530q4).m146484c());
        f286995g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223501a() {
        return __root;
    }
}
