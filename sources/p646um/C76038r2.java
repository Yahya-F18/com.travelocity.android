package p646um;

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
import md0.dk0;
import md0.ef1;
import md0.ky4;
import md0.os4;
import md0.zq0;
import org.jetbrains.annotations.NotNull;
import p288he.C31910k2;
import p405le.C43637a;

/* compiled from: UniversalProfileSuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lum/r2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__toast", "d", "__message", "e", "__clickstreamAnalytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: um.r2 */
/* loaded from: classes14.dex */
public final class C76038r2 {

    /* renamed from: a */
    @NotNull
    public static final C76038r2 f308197a = new C76038r2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toast;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __message;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickstreamAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f308203g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGClickstreamEvent", C41062e.m123518e("EGClickstreamEvent")).m146496c(C43637a.f174749a.m137073a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSToast", C41062e.m123518e("EGDSToast")).m146496c(C31910k2.f119938a.m94597a()).m146494a());
        __toast = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("toast", C46503v.m146498b(zq0.INSTANCE.m163532a())).m146486e(listM123530q2).m146484c());
        __message = listM123518e;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileAnalyticEvent", C41063f.m123530q("UniversalProfileCheckboxAnalyticEvent", "UniversalProfileImpressionAnalyticEvent", "UniversalProfileInteractionAnalyticEvent", "UniversalProfileOutcomeAnalyticEvent", "UniversalProfilePageViewAnalyticEvent")).m146496c(C76035r.f308186a.m238108a()).m146494a());
        __clickstreamAnalytics = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("analytics", C46503v.m146497a(C46503v.m146498b(dk0.INSTANCE.m148885a()))).m146486e(listM123530q).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(ky4.INSTANCE.m152991a())).m146486e(listM123518e).m146484c(), new C46499t.a("clickstreamAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(os4.INSTANCE.m155200a())))).m146486e(listM123530q3).m146484c());
        f308203g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m238111a() {
        return __root;
    }
}
