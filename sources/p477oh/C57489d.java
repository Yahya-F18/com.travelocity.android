package p477oh;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bf1;
import md0.dk3;
import md0.ef1;
import md0.fk3;
import md0.k04;
import org.jetbrains.annotations.NotNull;
import t30.C71480h4;

/* compiled from: SaveSocialInteractionElementSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Loh/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__removeTripActionAnalytic", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__saveTripActionAnalytic", "d", "__tripsSaveItem", "e", "__socialInteractionTripsSaveItem", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oh.d */
/* loaded from: classes13.dex */
public final class C57489d {

    /* renamed from: a */
    @NotNull
    public static final C57489d f228471a = new C57489d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __removeTripActionAnalytic;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveTripActionAnalytic;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsSaveItem;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __socialInteractionTripsSaveItem;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f228477g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("SocialInteractionElementAnalyticEvent", C41062e.m123518e("SocialInteractionElementAnalyticEvent"));
        C57491f c57491f = C57491f.f228486a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c57491f.m179605a()).m146494a());
        __removeTripActionAnalytic = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SocialInteractionElementAnalyticEvent", C41062e.m123518e("SocialInteractionElementAnalyticEvent")).m146496c(c57491f.m179605a()).m146494a());
        __saveTripActionAnalytic = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsSaveItem", C41062e.m123518e("TripsSaveItem")).m146496c(C71480h4.f286462a.m223365a()).m146494a());
        __tripsSaveItem = listM123530q3;
        dk3.Companion companion2 = dk3.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("removeTripActionAnalytic", C46503v.m146498b(companion2.m148891a())).m146486e(listM123530q).m146484c(), new C46499t.a("saveTripActionAnalytic", C46503v.m146498b(companion2.m148891a())).m146486e(listM123530q2).m146484c(), new C46499t.a("tripsSaveItem", C46503v.m146498b(k04.INSTANCE.m152472a())).m146486e(listM123530q3).m146484c());
        __socialInteractionTripsSaveItem = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("saveText", companion.m149368a()).m146484c(), new C46499t.a("savedText", companion.m149368a()).m146484c(), new C46499t.a("count", bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a("propertyId", companion.m149368a()).m146484c(), new C46499t.a("socialInteractionTripsSaveItem", C46503v.m146498b(fk3.INSTANCE.m150027a())).m146486e(listM123530q4).m146484c());
        f228477g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m179603a() {
        return __root;
    }
}
