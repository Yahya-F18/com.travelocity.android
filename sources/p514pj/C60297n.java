package p514pj;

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
import md0.tq4;
import md0.v00;
import md0.wp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31945t1;
import p405le.C43639b;
import p405le.C43664n0;

/* compiled from: LoyaltyRewardsAdditionalInformationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lpj/n;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__card", "d", "__onClickAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pj.n */
/* loaded from: classes13.dex */
public final class C60297n {

    /* renamed from: a */
    @NotNull
    public static final C60297n f239730a = new C60297n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onClick;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onClickAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f239735f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C43664n0.f174841a.m137100a()).m146494a());
        __onClick = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C31945t1.f120060a.m94632a()).m146494a());
        __card = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClickstreamAnalyticsData", C41062e.m123518e("ClickstreamAnalyticsData")).m146496c(C43639b.f174753a.m137075a()).m146494a());
        __onClickAnalytics = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("onClick", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q).m146484c(), new C46499t.a("card", C46503v.m146498b(wp0.INSTANCE.m161845a())).m146486e(listM123530q2).m146484c(), new C46499t.a("onClickAnalytics", v00.INSTANCE.m159464a()).m146486e(listM123530q3).m146484c());
        f239735f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m188209a() {
        return __root;
    }
}
