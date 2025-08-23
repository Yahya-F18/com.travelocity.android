package p220ew;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gw.C30829n;
import gw.C30831n1;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ai1;
import md0.ef1;
import md0.tl1;
import md0.xi1;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentitySocialAuthButtonActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lew/e0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__accountTakeOverWidgets", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__interactionAnalytics", "d", "__preAction", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ew.e0 */
/* loaded from: classes15.dex */
public final class C25795e0 {

    /* renamed from: a */
    @NotNull
    public static final C25795e0 f93278a = new C25795e0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accountTakeOverWidgets;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __interactionAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __preAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f93283f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityAccountTakeOverWidgetAction", C41063f.m123530q("IdentityCaptchaArkoseMobileAppWidgetAction", "IdentityCaptchaSafetyNetAndroidWidgetAction", "IdentityCaptchaWebWidgetAction", "IdentityCsrfWidgetAction", "IdentityDeviceCheckWidgetAction", "IdentityTrustWidgetAction")).m146496c(C30829n.f115276a.m91920a()).m146494a());
        __accountTakeOverWidgets = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityAnalyticsInteractionEvent", C41062e.m123518e("IdentityAnalyticsInteractionEvent")).m146496c(C30831n1.f115282a.m91922a()).m146494a());
        __interactionAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentitySubmitPreAction", C41062e.m123518e("IdentitySubmitPreAction")).m146496c(C25801g0.f93313a.m76573a()).m146494a());
        __preAction = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("accountTakeOverWidgets", C46503v.m146497a(C46503v.m146498b(ai1.INSTANCE.m147261a()))).m146486e(listM123530q).m146484c(), new C46499t.a("context", companion.m149368a()).m146484c(), new C46499t.a("inputIds", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("interactionAnalytics", C46503v.m146497a(C46503v.m146498b(xi1.INSTANCE.m162320a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("nonce", companion.m149368a()).m146484c(), new C46499t.a("retrieveAtoLayout", companion.m149368a()).m146484c(), new C46499t.a("preAction", tl1.INSTANCE.m158649a()).m146486e(listM123530q3).m146484c());
        f93283f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m76567a() {
        return __root;
    }
}
