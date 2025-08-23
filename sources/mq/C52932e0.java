package mq;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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
import md0.k01;
import md0.k91;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p750xr.C83672p;

/* compiled from: FlightsAncillaryErrorMessageSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lmq/e0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__accessibilityMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analyticsList", "d", "__heading", "e", "__message", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.e0 */
/* loaded from: classes14.dex */
public final class C52932e0 {

    /* renamed from: a */
    @NotNull
    public static final C52932e0 f212104a = new C52932e0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibilityMessage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __message;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f212110g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("longMessage", companion.m149368a()).m146484c(), new C46499t.a("shortMessage", companion.m149368a()).m146484c());
        __accessibilityMessage = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C52927d.f212077a.m166412a()).m146494a());
        __analyticsList = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText"));
        C83672p c83672p = C83672p.f345077a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c83672p.m263610a()).m146494a());
        __heading = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(c83672p.m263610a()).m146494a());
        __message = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("accessibilityMessage", k91.INSTANCE.m152601a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("analyticsList", C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a()))).m146486e(listM123530q2).m146484c();
        zp0.Companion companion2 = zp0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("heading", companion2.m163516a()).m146486e(listM123530q3).m146484c(), new C46499t.a("id", C46503v.m146498b(k01.INSTANCE.m152463a())).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion2.m163516a())).m146486e(listM123530q4).m146484c());
        f212110g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166417a() {
        return __root;
    }
}
