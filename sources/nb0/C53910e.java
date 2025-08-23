package nb0;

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
import md0.df4;
import md0.ef1;
import md0.sq4;
import md0.th1;
import mq.C52990s2;
import org.jetbrains.annotations.NotNull;
import se.C68500r7;
import u50.C74839q0;

/* compiled from: TripsUIItemCardLinkContextualContentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lnb0/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__trailingIcon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__linkAction", "d", "__leadingGraphic", "e", "__impressionAnalytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nb0.e */
/* loaded from: classes16.dex */
public final class C53910e {

    /* renamed from: a */
    @NotNull
    public static final C53910e f216095a = new C53910e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trailingIcon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __linkAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leadingGraphic;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f216101g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C68500r7.f274445a.m214408a()).m146494a());
        __trailingIcon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUILinkAction", C41062e.m123518e("TripsUILinkAction")).m146496c(C74839q0.f302587a.m235114a()).m146494a());
        __linkAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIGraphic", C41063f.m123530q("Icon", "Illustration", "Mark")).m146496c(C52990s2.f212365a.m166475a()).m146494a());
        __leadingGraphic = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(C42997b.f171405a.m135618a()).m146494a());
        __impressionAnalytics = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("trailingIcon", th1.INSTANCE.m158586a()).m146486e(listM123530q).m146484c(), new C46499t.a("linkAction", C46503v.m146498b(df4.INSTANCE.m148833a())).m146486e(listM123530q2).m146484c(), new C46499t.a("leadingGraphic", sq4.INSTANCE.m158149a()).m146486e(listM123530q3).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(a54.INSTANCE.m147094a())).m146482a("clickstreamAnalytics").m146486e(listM123530q4).m146484c());
        f216101g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m168915a() {
        return __root;
    }
}
