package p249fu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import eu.C25689g;
import io.C35062a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import ma.CompiledCondition;
import md0.ef1;
import md0.i10;
import md0.p10;
import md0.qn3;
import md0.un1;
import md0.v33;
import md0.vn1;
import md0.wn1;
import org.jetbrains.annotations.NotNull;
import p405le.C43645e;

/* compiled from: DiscoveryPackageCollectionQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lfu/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onTermsAndConditions", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__termsAndConditionsDialog", "d", "__collectionHeader", "e", "__collectionBody", PhoneLaunchActivity.TAG, "__impressionAnalytics", "g", "__presentedAnalytics", "h", "__collectionPackagesCarousel", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fu.c */
/* loaded from: classes14.dex */
public final class C28014c {

    /* renamed from: a */
    @NotNull
    public static final C28014c f103845a = new C28014c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTermsAndConditions;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __termsAndConditionsDialog;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collectionHeader;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collectionBody;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __presentedAnalytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collectionPackagesCarousel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("linkText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("body", C46503v.m146498b(companion.m149368a())).m146484c());
        __onTermsAndConditions = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TermsAndConditions", C41062e.m123518e("TermsAndConditions")).m146496c(listM123530q).m146494a());
        __termsAndConditionsDialog = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion.m149368a()).m146485d(C41062e.m123518e(new CompiledCondition("hideCollectionHeaderSubTitle", true))).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("termsAndConditionsDialog", qn3.INSTANCE.m156299a()).m146486e(listM123530q2).m146484c());
        __collectionHeader = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CollectionTabbedCarouselMediaTilesBody", C41062e.m123518e("CollectionTabbedCarouselMediaTilesBody")).m146496c(C25689g.f92852a.m76310a()).m146494a());
        __collectionBody = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C43645e.f174773a.m137081a()).m146494a());
        __impressionAnalytics = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CollectionClickstreamAnalytics", C41062e.m123518e("CollectionClickstreamAnalytics")).m146496c(C35062a.f133609a.m104737a()).m146494a());
        __presentedAnalytics = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("collectionHeader", wn1.INSTANCE.m161819a()).m146486e(listM123530q3).m146484c(), new C46499t.a("collectionBody", vn1.INSTANCE.m161272a()).m146486e(listM123530q4).m146484c(), new C46499t.a("impressionAnalytics", i10.INSTANCE.m151380a()).m146486e(listM123530q5).m146484c(), new C46499t.a("presentedAnalytics", p10.INSTANCE.m155350a()).m146486e(listM123530q6).m146484c(), new C46499t.a("egRecommendationResponseId", companion.m149368a()).m146484c());
        __collectionPackagesCarousel = listM123530q7;
        C46499t.a aVar = new C46499t.a("collectionPackagesCarousel", C46503v.m146498b(un1.INSTANCE.m159251a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160915v1()).m146463b(new C46464b0("collectionGroupsPageSize")).m146462a(), new C46491p.a(companion2.m160929w1()).m146463b(new C46464b0("collectionId")).m146462a(), new C46491p.a(companion2.m160943x1()).m146463b(new C46464b0("collectionItemsPerGroupPageSize")).m146462a(), new C46491p.a(companion2.m160957y1()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160971z1()).m146463b(new C46464b0("pageContext")).m146462a(), new C46491p.a(companion2.m160260A1()).m146463b(new C46464b0("paginationContext")).m146462a())).m146486e(listM123530q7).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m83424a() {
        return __root;
    }
}
