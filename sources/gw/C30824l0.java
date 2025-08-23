package gw;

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
import md0.ef1;
import md0.hb0;
import md0.k42;
import md0.xn3;
import md0.ye1;
import md0.yn3;
import md0.ze1;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityLoyaltyMembershipInfoSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lgw/l0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__currentLoyaltyTierCredits", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__currentTierCredits", "d", "__loyaltyMonetaryValue", "e", "__reqUpgradeCredits", PhoneLaunchActivity.TAG, "__tierProgressionCredit", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw.l0 */
/* loaded from: classes15.dex */
public final class C30824l0 {

    /* renamed from: a */
    @NotNull
    public static final C30824l0 f115252a = new C30824l0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __currentLoyaltyTierCredits;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __currentTierCredits;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyMonetaryValue;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reqUpgradeCredits;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tierProgressionCredit;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f115259h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("TierMaintenanceAndProgressCriteria", C41062e.m123518e("TierMaintenanceAndProgressCriteria"));
        C30806f1 c30806f1 = C30806f1.f115174a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c30806f1.m91897a()).m146494a());
        __currentLoyaltyTierCredits = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CurrentTierCredits", C41062e.m123518e("CurrentTierCredits")).m146496c(C30862y.f115415a.m91953a()).m146494a());
        __currentTierCredits = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyAmount", C41062e.m123518e("LoyaltyAmount")).m146496c(C30821k0.f115241a.m91912a()).m146494a());
        __loyaltyMonetaryValue = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TierMaintenanceAndProgressCriteria", C41062e.m123518e("TierMaintenanceAndProgressCriteria")).m146496c(c30806f1.m91897a()).m146494a());
        __reqUpgradeCredits = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TierMaintenanceAndProgressCriteria", C41062e.m123518e("TierMaintenanceAndProgressCriteria")).m146496c(c30806f1.m91897a()).m146494a());
        __tierProgressionCredit = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a("bookingCurrency", companion.m149368a()).m146484c();
        xn3.Companion companion2 = xn3.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("currentLoyaltyTierCredits", companion2.m162393a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("currentTierCredits", hb0.INSTANCE.m150986a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("currentTierCreditsEndDate", companion.m149368a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("enrolledInRewardsDate", companion.m149368a()).m146484c();
        ye1.Companion companion3 = ye1.INSTANCE;
        C46499t c46499tM146484c7 = new C46499t.a("isAllowedToShopWithPoints", companion3.m162790a()).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("isUserOneKey", companion3.m162790a()).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("loyaltyAccountNumber", companion.m149368a()).m146484c();
        ze1.Companion companion4 = ze1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, new C46499t.a("loyaltyAmountAvailable", companion4.m163346a()).m146484c(), new C46499t.a("loyaltyMembershipActive", C46503v.m146498b(companion3.m162790a())).m146484c(), new C46499t.a("loyaltyMembershipName", companion.m149368a()).m146484c(), new C46499t.a("loyaltyMembershipNumber", companion.m149368a()).m146484c(), new C46499t.a("loyaltyMonetaryValue", k42.INSTANCE.m152540a()).m146486e(listM123530q3).m146484c(), new C46499t.a("loyaltyPointsAvailable", companion4.m163346a()).m146484c(), new C46499t.a("loyaltyPointsPending", companion4.m163346a()).m146484c(), new C46499t.a("membershipTierName", companion.m149368a()).m146484c(), new C46499t.a("reqUpgradeCredits", yn3.INSTANCE.m162923a()).m146486e(listM123530q4).m146484c(), new C46499t.a("tierProgressionCredit", companion2.m162393a()).m146486e(listM123530q5).m146484c());
        f115259h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m91915a() {
        return __root;
    }
}
