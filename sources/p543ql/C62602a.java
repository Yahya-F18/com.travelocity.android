package p543ql;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46503v;
import md0.C50769tu;
import md0.C50969uu;
import md0.ef1;
import md0.ih2;
import md0.qr4;
import md0.rr4;
import md0.u43;
import md0.v33;
import md0.w43;
import md0.xm1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CampaignRecommendationsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lql/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__offersUrl", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__description", "d", "__banner", "e", "__campaigns", PhoneLaunchActivity.TAG, "__campaignRecommendations", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ql.a */
/* loaded from: classes13.dex */
public final class C62602a {

    /* renamed from: a */
    @NotNull
    public static final C62602a f249280a = new C62602a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offersUrl;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __description;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __banner;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __campaigns;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __campaignRecommendations;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        w43.Companion companion = w43.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("type", C46503v.m146498b(companion.m161568a())).m146484c());
        __offersUrl = listM123518e;
        ef1.Companion companion2 = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("short", companion2.m149368a()).m146484c());
        __description = listM123518e2;
        qr4.Companion companion3 = qr4.INSTANCE;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(companion3.m156363a())).m146484c());
        __banner = listM123518e3;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("offersUrl", C46503v.m146498b(ih2.INSTANCE.m151622a())).m146486e(listM123518e).m146484c(), new C46499t.a("headline", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(C50769tu.INSTANCE.m158774a())).m146486e(listM123518e2).m146484c(), new C46499t.a("banner", C46503v.m146498b(xm1.INSTANCE.m162376a())).m146486e(listM123518e3).m146484c(), new C46499t.a("recommendedType", C46503v.m146498b(companion.m161568a())).m146484c(), new C46499t.a("landingPageUrl", companion3.m156363a()).m146484c());
        __campaigns = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("responseId", C46503v.m146498b(rr4.INSTANCE.m156934a())).m146484c(), new C46499t.a("campaigns", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50969uu.INSTANCE.m159375a())))).m146486e(listM123530q).m146484c());
        __campaignRecommendations = listM123530q2;
        C46499t.a aVar = new C46499t.a("campaignRecommendations", u43.INSTANCE.m158978a());
        v33.Companion companion4 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion4.m160329F0()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion4.m160343G0()).m146463b(new C46464b0("modulePlacement")).m146462a(), new C46491p.a(companion4.m160357H0()).m146463b(new C46464b0("numberOfCampaigns")).m146462a(), new C46491p.a(companion4.m160371I0()).m146463b(new C46464b0("productType")).m146462a())).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m194870a() {
        return __root;
    }
}
