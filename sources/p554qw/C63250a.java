package p554qw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import gw.C30824l0;
import gw.C30842r0;
import gw.C30845s0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51324wk;
import md0.ef1;
import md0.fz2;
import md0.h62;
import md0.qk1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityMarkJourneyCompleteResponseFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lqw/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__loyaltyMembershipInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__profile", "d", "__redirectionContext", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qw.a */
/* loaded from: classes15.dex */
public final class C63250a {

    /* renamed from: a */
    @NotNull
    public static final C63250a f252249a = new C63250a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyMembershipInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __profile;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __redirectionContext;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f252254f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyMembershipInfo", C41062e.m123518e("LoyaltyMembershipInfo")).m146496c(C30824l0.f115252a.m91915a()).m146494a());
        __loyaltyMembershipInfo = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Profile", C41062e.m123518e("Profile")).m146496c(C30842r0.f115327a.m91933a()).m146494a());
        __profile = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityRedirectionContext", C41062e.m123518e("IdentityRedirectionContext")).m146496c(C30845s0.f115339a.m91936a()).m146494a());
        __redirectionContext = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("redirectURL", companion.m149368a()).m146484c(), new C46499t.a("success", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a("outcomeAnalytics", C51324wk.INSTANCE.m161773a()).m146484c(), new C46499t.a("migrationContext", companion.m149368a()).m146484c(), new C46499t.a("migrationStepIdentifier", companion.m149368a()).m146484c(), new C46499t.a("loyaltyMembershipInfo", h62.INSTANCE.m150926a()).m146486e(listM123530q).m146484c(), new C46499t.a(Scopes.PROFILE, fz2.INSTANCE.m150240a()).m146486e(listM123530q2).m146484c(), new C46499t.a("redirectionContext", qk1.INSTANCE.m156241a()).m146486e(listM123530q3).m146484c());
        f252254f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m196676a() {
        return __root;
    }
}
