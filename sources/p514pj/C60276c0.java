package p514pj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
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
import md0.kr4;
import md0.t63;
import md0.v00;
import org.jetbrains.annotations.NotNull;
import p405le.C43639b;

/* compiled from: LoyaltyTierTripElementsDetailsFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lpj/c0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__modalButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__details", "d", "__openAnalytics", "e", "__closeAnalytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pj.c0 */
/* loaded from: classes13.dex */
public final class C60276c0 {

    /* renamed from: a */
    @NotNull
    public static final C60276c0 f239603a = new C60276c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __modalButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __details;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __openAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f239609g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C60314v0.f239820a.m188226a()).m146494a());
        __modalButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("RewardsTripElementsSheet", C41062e.m123518e("RewardsTripElementsSheet")).m146496c(C60302p0.f239753a.m188214a()).m146494a());
        __details = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClickstreamAnalyticsData", C41062e.m123518e("ClickstreamAnalyticsData"));
        C43639b c43639b = C43639b.f174753a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43639b.m137075a()).m146494a());
        __openAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClickstreamAnalyticsData", C41062e.m123518e("ClickstreamAnalyticsData")).m146496c(c43639b.m137075a()).m146494a());
        __closeAnalytics = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("modalButton", kr4.INSTANCE.m152872a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("details", t63.INSTANCE.m158424a()).m146486e(listM123530q2).m146484c();
        v00.Companion companion2 = v00.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("openAnalytics", companion2.m159464a()).m146486e(listM123530q3).m146484c(), new C46499t.a("closeAnalytics", companion2.m159464a()).m146486e(listM123530q4).m146484c());
        f239609g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m188188a() {
        return __root;
    }
}
