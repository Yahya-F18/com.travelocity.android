package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.k33;
import md0.o02;
import md0.th1;
import md0.u13;
import org.jetbrains.annotations.NotNull;
import py.C61600k0;

/* compiled from: PropertySummaryHeaderSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lty/p3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__starRatingIcon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__overview", "d", "__featuredMessages", "e", "__summary", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.p3 */
/* loaded from: classes15.dex */
public final class C74479p3 {

    /* renamed from: a */
    @NotNull
    public static final C74479p3 f301060a = new C74479p3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __starRatingIcon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __overview;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __featuredMessages;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f301066g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c());
        __starRatingIcon = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyOverview", C41062e.m123518e("PropertyOverview")).m146496c(C74407d3.f300580a.m234458a()).m146494a());
        __overview = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage")).m146496c(C61600k0.f244984a.m192313a()).m146494a());
        __featuredMessages = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("name", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("latinAlphabetName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tagline", companion.m149368a()).m146484c(), new C46499t.a("starRatingIcon", th1.INSTANCE.m158586a()).m146486e(listM123518e).m146484c(), new C46499t.a("overview", u13.INSTANCE.m158894a()).m146486e(listM123530q).m146484c(), new C46499t.a("featuredMessages", C46503v.m146497a(C46503v.m146498b(o02.INSTANCE.m154764a()))).m146486e(listM123530q2).m146484c());
        __summary = listM123530q3;
        __root = C41062e.m123518e(new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, k33.INSTANCE.m152522a()).m146486e(listM123530q3).m146484c());
        f301066g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234530a() {
        return __root;
    }
}
