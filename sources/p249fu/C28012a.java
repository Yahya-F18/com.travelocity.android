package p249fu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eu.C25693k;
import eu.C25694l;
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
import md0.ef1;
import md0.i10;
import md0.un1;
import md0.v33;
import md0.wn1;
import md0.xn1;
import org.jetbrains.annotations.NotNull;
import p405le.C43645e;

/* compiled from: CollectionCarouselQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lfu/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__collectionHeader", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__collectionItems", "d", "__impressionAnalytics", "e", "__incentivesCollection", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fu.a */
/* loaded from: classes14.dex */
public final class C28012a {

    /* renamed from: a */
    @NotNull
    public static final C28012a f103827a = new C28012a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collectionHeader;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collectionItems;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __incentivesCollection;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesCollectionHeader", C41062e.m123518e("IncentivesCollectionHeader")).m146496c(C25693k.f92869a.m76314a()).m146494a());
        __collectionHeader = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesContentItem", C41062e.m123518e("IncentivesContentItem")).m146496c(C25694l.f92875a.m76315a()).m146494a());
        __collectionItems = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C43645e.f174773a.m137081a()).m146494a());
        __impressionAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("collectionHeader", wn1.INSTANCE.m161819a()).m146486e(listM123530q).m146484c(), new C46499t.a("collectionItems", C46503v.m146497a(C46503v.m146498b(xn1.INSTANCE.m162389a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("egRecommendationResponseId", companion.m149368a()).m146484c(), new C46499t.a("impressionAnalytics", i10.INSTANCE.m151380a()).m146486e(listM123530q3).m146484c());
        __incentivesCollection = listM123530q4;
        C46499t.a aVar = new C46499t.a("incentivesCollection", C46503v.m146498b(un1.INSTANCE.m159251a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160277B4()).m146463b(new C46464b0("collectionId")).m146462a(), new C46491p.a(companion2.m160291C4()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160305D4()).m146463b(new C46464b0("pageContext")).m146462a())).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m83422a() {
        return __root;
    }
}
