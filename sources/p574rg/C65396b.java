package p574rg;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import dz.C23690a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.cl3;
import md0.e23;
import md0.ef1;
import md0.o23;
import md0.oe1;
import md0.ze1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyReviewsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lrg/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__totalCount", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__summary", "d", "__reviews", "e", "__sortAndFilter", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rg.b */
/* loaded from: classes13.dex */
public final class C65396b {

    /* renamed from: a */
    @NotNull
    public static final C65396b f262070a = new C65396b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totalCount;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviews;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sortAndFilter;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("raw", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c());
        __totalCount = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("totalCount", C46503v.m146498b(oe1.INSTANCE.m154995a())).m146486e(listM123518e).m146484c());
        __summary = listM123518e2;
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyReview", C41062e.m123518e("PropertyReview")).m146496c(C23690a.f82958a.m69641a()).m146494a());
        __reviews = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SortAndFilterViewModel", C41062e.m123518e("SortAndFilterViewModel")).m146496c(C65397c.f262076a.m204597a()).m146494a());
        __sortAndFilter = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C46503v.m146498b(o23.INSTANCE.m154805a())).m146486e(listM123518e2).m146484c(), new C46499t.a(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(e23.INSTANCE.m149199a())))).m146486e(listM123530q).m146484c(), new C46499t.a("sortAndFilter", C46503v.m146498b(cl3.INSTANCE.m148386a())).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m204596a() {
        return __root;
    }
}
