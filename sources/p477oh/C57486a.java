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
import md0.th1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LikeSocialInteractionElementSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Loh/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__likeActionAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__unlikeActionAnalytics", "d", "__primaryIcon", "e", "__selectedIcon", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oh.a */
/* loaded from: classes13.dex */
public final class C57486a {

    /* renamed from: a */
    @NotNull
    public static final C57486a f228451a = new C57486a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __likeActionAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __unlikeActionAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryIcon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectedIcon;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f228457g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("SocialInteractionElementAnalyticEvent", C41062e.m123518e("SocialInteractionElementAnalyticEvent"));
        C57491f c57491f = C57491f.f228486a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c57491f.m179605a()).m146494a());
        __likeActionAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SocialInteractionElementAnalyticEvent", C41062e.m123518e("SocialInteractionElementAnalyticEvent")).m146496c(c57491f.m179605a()).m146494a());
        __unlikeActionAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __primaryIcon = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c());
        __selectedIcon = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("count", bf1.INSTANCE.m147782a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("isSelected", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c();
        dk3.Companion companion2 = dk3.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("likeActionAnalytics", companion2.m148891a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("unlikeActionAnalytics", companion2.m148891a()).m146486e(listM123530q2).m146484c();
        th1.Companion companion3 = th1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("primaryIcon", C46503v.m146498b(companion3.m158586a())).m146486e(listM123530q3).m146484c(), new C46499t.a("selectedIcon", companion3.m158586a()).m146486e(listM123530q4).m146484c());
        f228457g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m179600a() {
        return __root;
    }
}
