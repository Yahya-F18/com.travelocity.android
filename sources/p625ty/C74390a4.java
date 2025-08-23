package p625ty;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.e23;
import md0.ef1;
import md0.o23;
import md0.oe1;
import md0.ze1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsListSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lty/a4;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__reviews", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__totalCount", "d", "__summary", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.a4 */
/* loaded from: classes15.dex */
public final class C74390a4 {

    /* renamed from: a */
    @NotNull
    public static final C74390a4 f300493a = new C74390a4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviews;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totalCount;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f300498f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyReview", C41062e.m123518e("PropertyReview")).m146496c(C74535z3.f301487a.m234586a()).m146494a());
        __reviews = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("raw", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c());
        __totalCount = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("totalCount", C46503v.m146498b(oe1.INSTANCE.m154995a())).m146486e(listM123518e).m146484c());
        __summary = listM123518e2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(e23.INSTANCE.m149199a())))).m146486e(listM123530q).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C46503v.m146498b(o23.INSTANCE.m154805a())).m146486e(listM123518e2).m146484c(), new C46501u.a("PropertyReviews", C41062e.m123518e("PropertyReviews")).m146496c(C74393b1.f300512a.m234444a()).m146494a());
        f300498f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234441a() {
        return __root;
    }
}
