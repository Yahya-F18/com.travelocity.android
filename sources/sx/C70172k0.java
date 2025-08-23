package sx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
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
import md0.ou2;
import md0.pu2;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsTrackingToggleSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lsx/k0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__checkedAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__uncheckedAnalytics", "d", "__toggleOnAction", "e", "__toggleOffAction", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sx.k0 */
/* loaded from: classes15.dex */
public final class C70172k0 {

    /* renamed from: a */
    @NotNull
    public static final C70172k0 f280893a = new C70172k0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkedAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uncheckedAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toggleOnAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toggleOffAction;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __checkedAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __uncheckedAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UICreatePriceInsightsTrackingAction", C41062e.m123518e("UICreatePriceInsightsTrackingAction")).m146496c(C70152f.f280795a.m218861a()).m146494a(), new C46501u.a("UIValidateTravelerLoggedInAction", C41062e.m123518e("UIValidateTravelerLoggedInAction")).m146496c(C70184o0.f280950a.m218893a()).m146494a());
        __toggleOnAction = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceInsightsTrackingToggleOffAction", C41062e.m123518e("PriceInsightsTrackingToggleOffAction")).m146496c(C70169j0.f280872a.m218878a()).m146494a());
        __toggleOffAction = listM123530q4;
        ye1.Companion companion2 = ye1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("checked", C46503v.m146498b(companion2.m162790a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("checkedLabel", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("enabled", C46503v.m146498b(companion2.m162790a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("uncheckedLabel", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("uncheckedDescription", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("checkedDescription", C46503v.m146498b(companion.m149368a())).m146484c();
        a10.Companion companion3 = a10.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("checkedAnalytics", companion3.m147017a()).m146486e(listM123530q).m146484c(), new C46499t.a("uncheckedAnalytics", companion3.m147017a()).m146486e(listM123530q2).m146484c(), new C46499t.a("checkedAccessibilityDescription", companion.m149368a()).m146484c(), new C46499t.a("checkedAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("uncheckedAccessibilityDescription", companion.m149368a()).m146484c(), new C46499t.a("uncheckedAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("toggleOnAction", C46503v.m146498b(pu2.INSTANCE.m155826a())).m146486e(listM123530q3).m146484c(), new C46499t.a("toggleOffAction", C46503v.m146498b(ou2.INSTANCE.m155232a())).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m218881a() {
        return __root;
    }
}
