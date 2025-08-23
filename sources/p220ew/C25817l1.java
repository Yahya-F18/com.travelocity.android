package p220ew;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.google.android.gms.common.Scopes;
import gw.C30824l0;
import gw.C30829n;
import gw.C30832o;
import gw.C30842r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.EnumC47821fm;
import md0.ai1;
import md0.aj1;
import md0.d73;
import md0.ef1;
import md0.fz2;
import md0.h62;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserDetailsAndConsentSubmitSuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lew/l1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__backButtonATOWidgets", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__outcomeAnalytics", "d", "__loyaltyMembershipInfo", "e", "__profile", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ew.l1 */
/* loaded from: classes15.dex */
public final class C25817l1 {

    /* renamed from: a */
    @NotNull
    public static final C25817l1 f93395a = new C25817l1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __backButtonATOWidgets;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __outcomeAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyMembershipInfo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __profile;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f93401g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityAccountTakeOverWidgetAction", C41063f.m123530q("IdentityCaptchaArkoseMobileAppWidgetAction", "IdentityCaptchaSafetyNetAndroidWidgetAction", "IdentityCaptchaWebWidgetAction", "IdentityCsrfWidgetAction", "IdentityDeviceCheckWidgetAction", "IdentityTrustWidgetAction")).m146496c(C30829n.f115276a.m91920a()).m146494a());
        __backButtonATOWidgets = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityAnalyticsOutcomeEvent", C41062e.m123518e("IdentityAnalyticsOutcomeEvent")).m146496c(C30832o.f115285a.m91923a()).m146494a());
        __outcomeAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyMembershipInfo", C41062e.m123518e("LoyaltyMembershipInfo")).m146496c(C30824l0.f115252a.m91915a()).m146494a());
        __loyaltyMembershipInfo = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Profile", C41062e.m123518e("Profile")).m146496c(C30842r0.f115327a.m91933a()).m146494a());
        __profile = listM123530q4;
        C46499t c46499tM146484c = new C46499t.a("authStepIdentifier", EnumC47821fm.INSTANCE.m150050a()).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("authStepVariant", companion.m149368a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("backButtonATOWidgets", C46503v.m146497a(C46503v.m146498b(ai1.INSTANCE.m147261a()))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("cmsToken", companion.m149368a()).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("emailMarketingConsent", companion2.m162790a()).m146484c(), new C46499t.a("migrationContext", companion.m149368a()).m146484c(), new C46499t.a("migrationStepIdentifier", companion.m149368a()).m146484c(), new C46499t.a("outcomeAnalytics", C46503v.m146497a(C46503v.m146498b(aj1.INSTANCE.m147273a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("redirectURL", companion.m149368a()).m146484c(), new C46499t.a(ULScreensKt.SCENARIO, d73.INSTANCE.m148728a()).m146484c(), new C46499t.a("success", companion2.m162790a()).m146484c(), new C46499t.a("loyaltyMembershipInfo", h62.INSTANCE.m150926a()).m146486e(listM123530q3).m146484c(), new C46499t.a(Scopes.PROFILE, fz2.INSTANCE.m150240a()).m146486e(listM123530q4).m146484c());
        f93401g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m76589a() {
        return __root;
    }
}
