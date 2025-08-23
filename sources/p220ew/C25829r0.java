package p220ew;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import gw.C30824l0;
import gw.C30828m1;
import gw.C30831n1;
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
import md0.ak1;
import md0.d73;
import md0.ef1;
import md0.fz2;
import md0.h62;
import md0.hk1;
import md0.mk1;
import md0.xi1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityVerifyPasswordAuthenticationSuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lew/r0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__loyaltyMembershipInfo", "d", "__profile", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ew.r0 */
/* loaded from: classes15.dex */
public final class C25829r0 {

    /* renamed from: a */
    @NotNull
    public static final C25829r0 f93466a = new C25829r0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyMembershipInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __profile;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f93471f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityAnalyticsImpressionEvent", C41062e.m123518e("IdentityAnalyticsImpressionEvent")).m146496c(C30828m1.f115273a.m91919a()).m146494a(), new C46501u.a("IdentityAnalyticsInteractionEvent", C41062e.m123518e("IdentityAnalyticsInteractionEvent")).m146496c(C30831n1.f115282a.m91922a()).m146494a(), new C46501u.a("IdentityAnalyticsOutcomeEvent", C41062e.m123518e("IdentityAnalyticsOutcomeEvent")).m146496c(C30832o.f115285a.m91923a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyMembershipInfo", C41062e.m123518e("LoyaltyMembershipInfo")).m146496c(C30824l0.f115252a.m91915a()).m146494a());
        __loyaltyMembershipInfo = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Profile", C41062e.m123518e("Profile")).m146496c(C30842r0.f115327a.m91933a()).m146494a());
        __profile = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("analytics", C46503v.m146497a(C46503v.m146498b(xi1.INSTANCE.m162320a()))).m146486e(listM123530q).m146484c(), new C46499t.a("loyaltyMembershipInfo", h62.INSTANCE.m150926a()).m146486e(listM123530q2).m146484c(), new C46499t.a(Scopes.PROFILE, fz2.INSTANCE.m150240a()).m146486e(listM123530q3).m146484c(), new C46499t.a("success", ye1.INSTANCE.m162790a()).m146484c(), new C46499t.a("redirectionContext", companion.m149368a()).m146484c(), new C46499t.a("flowType", ak1.INSTANCE.m147288a()).m146484c(), new C46499t.a("loginType", hk1.INSTANCE.m151103a()).m146484c(), new C46499t.a("pageName", mk1.INSTANCE.m153893a()).m146484c(), new C46499t.a("loginStepIdentifier", EnumC47821fm.INSTANCE.m150050a()).m146484c(), new C46499t.a("authStepVariant", companion.m149368a()).m146484c(), new C46499t.a("cmsToken", companion.m149368a()).m146484c(), new C46499t.a("flowScenario", d73.INSTANCE.m148728a()).m146484c());
        f93471f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m76601a() {
        return __root;
    }
}
