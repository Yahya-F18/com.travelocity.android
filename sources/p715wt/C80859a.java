package p715wt;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fm.C27539v;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.cd3;
import md0.ef1;
import md0.fa3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductHighlightSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lwt/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__adaptExCampaignEvents", "d", "__onProductHighlightsSection", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wt.a */
/* loaded from: classes14.dex */
public final class C80859a {

    /* renamed from: a */
    @NotNull
    public static final C80859a f334034a = new C80859a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adaptExCampaignEvents;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onProductHighlightsSection;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f334039f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingProductContent", C41062e.m123518e("ShoppingProductContent")).m146496c(C27539v.f101318a.m81880a()).m146494a());
        __content = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingAdaptExCampaignEvents", C41062e.m123518e("ShoppingAdaptExCampaignEvents")).m146496c(C80860b.f334040a.m255851a()).m146494a());
        __adaptExCampaignEvents = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("highlightsType", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("content", cd3.INSTANCE.m148274a()).m146486e(listM123530q).m146484c(), new C46499t.a("adaptExCampaignEvents", fa3.INSTANCE.m149860a()).m146486e(listM123530q2).m146484c());
        __onProductHighlightsSection = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductHighlightsSection", C41062e.m123518e("ProductHighlightsSection")).m146496c(listM123530q3).m146494a());
        f334039f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m255850a() {
        return __root;
    }
}
