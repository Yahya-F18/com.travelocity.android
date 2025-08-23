package py;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.bf1;
import md0.ef1;
import md0.qr4;
import md0.xm1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyImageSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lpy/c1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__fallbackImage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__image", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py.c1 */
/* loaded from: classes15.dex */
public final class C61575c1 {

    /* renamed from: a */
    @NotNull
    public static final C61575c1 f244805a = new C61575c1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fallbackImage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        qr4.Companion companion = qr4.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(companion.m156363a())).m146484c());
        __fallbackImage = listM123518e;
        ef1.Companion companion2 = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(companion.m156363a())).m146484c());
        __image = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("alt", companion2.m149368a()).m146484c();
        xm1.Companion companion3 = xm1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("fallbackImage", companion3.m162376a()).m146486e(listM123518e).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(companion3.m162376a())).m146486e(listM123530q).m146484c(), new C46499t.a("subjectId", bf1.INSTANCE.m147782a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m192288a() {
        return __root;
    }
}
