package io;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.C48108gz;
import md0.a20;
import md0.an1;
import md0.b73;
import md0.bf1;
import md0.ef1;
import md0.gy2;
import md0.vw2;
import md0.xw2;
import md0.ye1;
import md0.ze1;
import md0.zm1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionClickstreamPayloadSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lio/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__categoryList", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__productUseDates", "d", "__pricing", "e", "__productList", PhoneLaunchActivity.TAG, "__imageList", "g", "__imageGallery", "h", "__saveToTrip", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: io.b */
/* loaded from: classes14.dex */
public final class C35114b {

    /* renamed from: a */
    @NotNull
    public static final C35114b f133626a = new C35114b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __categoryList;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productUseDates;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricing;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productList;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __imageList;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __imageGallery;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveToTrip;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("categoryId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("categoryPosition", companion.m149368a()).m146484c(), new C46499t.a("destinationGeoId", companion.m149368a()).m146484c(), new C46499t.a("productLine", companion.m149368a()).m146484c());
        __categoryList = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("startDate", companion.m149368a()).m146484c(), new C46499t.a("endDate", companion.m149368a()).m146484c());
        __productUseDates = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("currencyDisplayed", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("priceDiscountPercent", companion.m149368a()).m146484c(), new C46499t.a("priceDisplayedDouble", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c(), new C46499t.a("priceStrikethrough", companion.m149368a()).m146484c(), new C46499t.a("priceType", companion.m149368a()).m146484c());
        __pricing = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("productId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("productLine", companion.m149368a()).m146484c(), new C46499t.a("productUseDates", xw2.INSTANCE.m162523a()).m146486e(listM123530q2).m146484c(), new C46499t.a("pricing", gy2.INSTANCE.m150782a()).m146486e(listM123530q3).m146484c());
        __productList = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("imageId", companion.m149368a()).m146484c(), new C46499t.a("imageUrl", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("galleryPosition", companion.m149368a()).m146484c());
        __imageList = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("galleryName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("galleryMaxPosition", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("galleryType", C46503v.m146498b(companion.m149368a())).m146484c());
        __imageGallery = listM123530q6;
        C46499t c46499tM146484c = new C46499t.a("componentName", C46503v.m146498b(companion.m149368a())).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c, new C46499t.a("savedInMultipleTrips", companion2.m162790a()).m146484c(), new C46499t.a("toggleState", C46503v.m146498b(companion2.m162790a())).m146484c());
        __saveToTrip = listM123530q7;
        __root = C41063f.m123530q(new C46499t.a("collectionId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("collectionType", C46503v.m146498b(a20.INSTANCE.m147036a())).m146484c(), new C46499t.a("productId", companion.m149368a()).m146484c(), new C46499t.a("destinationGeoId", companion.m149368a()).m146484c(), new C46499t.a("trackingId", companion.m149368a()).m146484c(), new C46499t.a("componentPosition", bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a("componentName", companion.m149368a()).m146484c(), new C46499t.a("componentId", companion.m149368a()).m146484c(), new C46499t.a("categoryId", companion.m149368a()).m146484c(), new C46499t.a("globalResponseId", companion.m149368a()).m146484c(), new C46499t.a("responseId", companion.m149368a()).m146484c(), new C46499t.a("categoryList", C46503v.m146497a(C46503v.m146498b(C48108gz.INSTANCE.m150788a()))).m146486e(listM123530q).m146484c(), new C46499t.a("productList", C46503v.m146497a(C46503v.m146498b(vw2.INSTANCE.m161430a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("imageList", C46503v.m146497a(C46503v.m146498b(zm1.INSTANCE.m163474a()))).m146486e(listM123530q5).m146484c(), new C46499t.a("imageGallery", an1.INSTANCE.m147358a()).m146486e(listM123530q6).m146484c(), new C46499t.a("saveToTrip", b73.INSTANCE.m147682a()).m146486e(listM123530q7).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m104755a() {
        return __root;
    }
}
