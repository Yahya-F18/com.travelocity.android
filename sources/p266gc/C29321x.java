package p266gc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46911b7;
import md0.ef1;
import md0.iz1;
import md0.z13;
import org.jetbrains.annotations.NotNull;
import p625ty.C74425g3;
import py.C61618q0;

/* compiled from: AffiliatesTravelerCollectionItemLodgingInfoFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lgc/x;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__priceSummary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__rating", "d", "__priceSection", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc.x */
/* loaded from: classes12.dex */
public final class C29321x {

    /* renamed from: a */
    @NotNull
    public static final C29321x f109387a = new C29321x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSummary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rating;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSection;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f109392f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyPrice", C41062e.m123518e("PropertyPrice")).m146496c(C74425g3.f300703a.m234476a()).m146494a());
        __priceSummary = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesBadge", C41062e.m123518e("AffiliatesBadge")).m146496c(C29284c.f109154a.m87182a()).m146494a());
        __rating = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCardPriceSection", C41062e.m123518e("LodgingCardPriceSection")).m146496c(C61618q0.f245054a.m192331a()).m146494a());
        __priceSection = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("city", companion.m149368a()).m146484c(), new C46499t.a("priceSummary", z13.INSTANCE.m163167a()).m146486e(listM123530q).m146484c(), new C46499t.a("rating", C46911b7.INSTANCE.m147674a()).m146486e(listM123530q2).m146484c(), new C46499t.a("priceSection", iz1.INSTANCE.m151864a()).m146486e(listM123530q3).m146484c(), new C46499t.a("ratingDescription", companion.m149368a()).m146484c(), new C46499t.a("visuallyHiddenPropertyDetailsHeadingAccessibilityLabel", companion.m149368a()).m146484c());
        f109392f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m87219a() {
        return __root;
    }
}
