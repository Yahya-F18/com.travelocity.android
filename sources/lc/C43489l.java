package lc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47949g7;
import md0.C51062vb;
import md0.C51449x6;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesAccountDashboardFailureResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Llc/l;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__backButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__errorView", "d", "__impressionAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.l */
/* loaded from: classes12.dex */
public final class C43489l {

    /* renamed from: a */
    @NotNull
    public static final C43489l f173934a = new C43489l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __backButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorView;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f173939f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(C43412c.f173525a.m136816a()).m146494a());
        __backButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesErrorView", C41062e.m123518e("AffiliatesErrorView")).m146496c(C43603z1.f174607a.m137007a()).m146494a());
        __errorView = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesAnalyticEvent", C41063f.m123530q("AffiliatesImpressionAnalyticEvent", "AffiliatesInteractionAnalyticEvent")).m146496c(C43561u.f174381a.m136965a()).m146494a());
        __impressionAnalytics = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("backButton", C46503v.m146498b(C47949g7.INSTANCE.m150370a())).m146486e(listM123530q).m146484c(), new C46499t.a("errorView", C46503v.m146498b(C51062vb.INSTANCE.m161090a())).m146486e(listM123530q2).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C51449x6.INSTANCE.m162136a())))).m146486e(listM123530q3).m146484c());
        f173939f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136893a() {
        return __root;
    }
}
