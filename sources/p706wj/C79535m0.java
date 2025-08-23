package p706wj;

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
import md0.c62;
import md0.d62;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import se.C68319d8;

/* compiled from: LoyaltyInitialOnboardingScreensQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lwj/m0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onLoyaltyAnonymousOnboardingScreen", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__screen", "d", "__loyaltyInitialOnboardingScreens", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.m0 */
/* loaded from: classes13.dex */
public final class C79535m0 {

    /* renamed from: a */
    @NotNull
    public static final C79535m0 f328084a = new C79535m0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onLoyaltyAnonymousOnboardingScreen;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __screen;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyInitialOnboardingScreens;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f328089f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyAnonymousOnboardingScreen", C41062e.m123518e("LoyaltyAnonymousOnboardingScreen")).m146496c(C68319d8.f273485a.m214227a()).m146494a());
        __onLoyaltyAnonymousOnboardingScreen = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyAnonymousOnboardingScreen", C41062e.m123518e("LoyaltyAnonymousOnboardingScreen")).m146496c(listM123530q).m146494a());
        __screen = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("screen", C46503v.m146498b(d62.INSTANCE.m148709a())).m146486e(listM123530q2).m146484c());
        __loyaltyInitialOnboardingScreens = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("loyaltyInitialOnboardingScreens", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(c62.INSTANCE.m148156a())))).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160334F5()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
        f328089f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250711a() {
        return __root;
    }
}
