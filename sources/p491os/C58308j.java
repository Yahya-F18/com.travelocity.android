package p491os;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bf1;
import md0.ef1;
import md0.kx2;
import md0.ym1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductImageInfoSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Los/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__image", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__lowResImage", "d", "__analytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: os.j */
/* loaded from: classes14.dex */
public final class C58308j {

    /* renamed from: a */
    @NotNull
    public static final C58308j f232035a = new C58308j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lowResImage;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f232040f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ProductImage", C41062e.m123518e("ProductImage"));
        C58309k c58309k = C58309k.f232041a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c58309k.m182490a()).m146494a());
        __image = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductImage", C41062e.m123518e("ProductImage")).m146496c(c58309k.m182490a()).m146494a());
        __lowResImage = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("trackingId", companion.m149368a()).m146484c(), new C46499t.a("imageId", companion.m149368a()).m146484c(), new C46499t.a("subjectId", bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __analytics = listM123530q3;
        kx2.Companion companion2 = kx2.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(companion2.m152971a())).m146486e(listM123530q).m146484c(), new C46499t.a("lowResImage", companion2.m152971a()).m146486e(listM123530q2).m146484c(), new C46499t.a("analytics", ym1.INSTANCE.m162908a()).m146486e(listM123530q3).m146484c(), new C46499t.a("actionAccessibility", companion.m149368a()).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        f232040f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m182489a() {
        return __root;
    }
}
