package s70;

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
import md0.bp4;
import md0.cn4;
import md0.ef1;
import md0.mf4;
import md0.p44;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCancellationPolicySuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ls70/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__impressionAnalytics", "d", "__manageBookingButton", "e", "__trackRefundButton", PhoneLaunchActivity.TAG, "__viewPolicyDetailsButton", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s70.b */
/* loaded from: classes16.dex */
public final class C68010b {

    /* renamed from: a */
    @NotNull
    public static final C68010b f271973a = new C68010b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __manageBookingButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trackRefundButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __viewPolicyDetailsButton;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f271980h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUICancellationPolicyContent", C41062e.m123518e("TripsUICancellationPolicyContent")).m146496c(C68011c.f271981a.m213476a()).m146494a());
        __content = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(C42997b.f171405a.m135618a()).m146494a());
        __impressionAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIManageBookingButton", C41062e.m123518e("TripsUIManageBookingButton")).m146496c(C68014f.f271998a.m213479a()).m146494a());
        __manageBookingButton = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUITrackRefundButton", C41062e.m123518e("TripsUITrackRefundButton")).m146496c(C68021m.f272026a.m213486a()).m146494a());
        __trackRefundButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIViewPolicyDetailsButton", C41062e.m123518e("TripsUIViewPolicyDetailsButton")).m146496c(C68012d.f271987a.m213477a()).m146494a());
        __viewPolicyDetailsButton = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(p44.INSTANCE.m155412a())).m146486e(listM123530q).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(a54.INSTANCE.m147094a())).m146486e(listM123530q2).m146484c(), new C46499t.a("manageBookingButton", mf4.INSTANCE.m153837a()).m146486e(listM123530q3).m146484c(), new C46499t.a("trackRefundButton", cn4.INSTANCE.m148416a()).m146486e(listM123530q4).m146484c(), new C46499t.a("viewPolicyDetailsButton", C46503v.m146498b(bp4.INSTANCE.m147928a())).m146486e(listM123530q5).m146484c());
        f271980h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m213475a() {
        return __root;
    }
}
