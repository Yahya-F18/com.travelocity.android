package se;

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
import md0.b90;
import md0.bf1;
import md0.ef1;
import md0.o70;
import md0.sm0;
import md0.u70;
import org.jetbrains.annotations.NotNull;
import p288he.C31916m0;

/* compiled from: CreditCardInactivityAndTimeoutSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lse/f5;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__counter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__buttons", "d", "__inactivityWarningScreen", "e", "__buttons1", PhoneLaunchActivity.TAG, "__sessionTimeoutScreen", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.f5 */
/* loaded from: classes13.dex */
public final class C68342f5 {

    /* renamed from: a */
    @NotNull
    public static final C68342f5 f273626a = new C68342f5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __counter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttons;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inactivityWarningScreen;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttons1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sessionTimeoutScreen;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f273633h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSGraphicText", C41062e.m123518e("EGDSGraphicText")).m146496c(C31916m0.f119956a.m94603a()).m146494a());
        __counter = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("CreditCardCtaButton", C41062e.m123518e("CreditCardCtaButton"));
        C68594z4 c68594z4 = C68594z4.f274929a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c68594z4.m214502a()).m146494a());
        __buttons = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("content", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("counter", C46503v.m146498b(sm0.INSTANCE.m158074a())).m146486e(listM123530q).m146484c();
        b90.Companion companion2 = b90.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a(OTUXParamsKeys.OT_UX_BUTTONS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m147704a())))).m146486e(listM123530q2).m146484c());
        __inactivityWarningScreen = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardCtaButton", C41062e.m123518e("CreditCardCtaButton")).m146496c(c68594z4.m214502a()).m146494a());
        __buttons1 = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("content", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_BUTTONS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m147704a())))).m146486e(listM123530q4).m146484c());
        __sessionTimeoutScreen = listM123530q5;
        bf1.Companion companion3 = bf1.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("inactivityWarningSeconds", C46503v.m146498b(companion3.m147782a())).m146484c(), new C46499t.a("expiringSessionTimerSeconds", C46503v.m146498b(companion3.m147782a())).m146484c(), new C46499t.a("inactivityWarningScreen", C46503v.m146498b(o70.INSTANCE.m154886a())).m146486e(listM123530q3).m146484c(), new C46499t.a("sessionTimeoutScreen", C46503v.m146498b(u70.INSTANCE.m159013a())).m146486e(listM123530q5).m146484c());
        f273633h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214250a() {
        return __root;
    }
}
