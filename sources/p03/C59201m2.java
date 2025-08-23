package p03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;
import x03.C81300h0;
import x03.C81305i0;
import x03.C81320l0;
import x03.C81343p3;
import x03.C81382x2;

/* compiled from: TravelerLoyaltyMembershipInfoSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lp03/m2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__currentLoyaltyTierCredits", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__loyaltyMonetaryValue", "d", "__tierProgressionCredit", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: p03.m2 */
/* loaded from: classes3.dex */
public final class C59201m2 {

    /* renamed from: a */
    @NotNull
    public static final C59201m2 f235388a = new C59201m2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __currentLoyaltyTierCredits;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyMonetaryValue;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tierProgressionCredit;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c();
        C46501u.a aVar = new C46501u.a("TierMaintenanceAndProgressCriteria", C41062e.m123518e("TierMaintenanceAndProgressCriteria"));
        C59189j2 c59189j2 = C59189j2.f235345a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c59189j2.m185157a()).m146494a());
        __currentLoyaltyTierCredits = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("LoyaltyAmount", C41062e.m123518e("LoyaltyAmount")).m146496c(C59197l2.f235374a.m185165a()).m146494a());
        __loyaltyMonetaryValue = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("TierMaintenanceAndProgressCriteria", C41062e.m123518e("TierMaintenanceAndProgressCriteria")).m146496c(c59189j2.m185157a()).m146494a());
        __tierProgressionCredit = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("bookingCurrency", companion.m257161a()).m146484c();
        C81343p3.Companion companion2 = C81343p3.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("currentLoyaltyTierCredits", companion2.m257233a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("enrolledInRewardsDate", companion.m257161a()).m146484c();
        C81300h0.Companion companion3 = C81300h0.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("isAllowedToShopWithPoints", companion3.m257083a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("loyaltyMembershipActive", C46503v.m146498b(companion3.m257083a())).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("loyaltyMonetaryValue", C81382x2.INSTANCE.m257339a()).m146486e(listM123530q2).m146484c();
        C81305i0.Companion companion4 = C81305i0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("loyaltyPointsAvailable", companion4.m257105a()).m146484c(), new C46499t.a("loyaltyPointsPending", companion4.m257105a()).m146484c(), new C46499t.a("membershipTierName", companion.m257161a()).m146484c(), new C46499t.a("tierProgressionCredit", companion2.m257233a()).m146486e(listM123530q3).m146484c(), new C46499t.a("isUserOneKey", companion3.m257083a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185169a() {
        return __root;
    }
}
