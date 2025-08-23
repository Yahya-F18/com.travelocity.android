package p041bc;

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
import md0.C50063qe;
import md0.C50267re;
import md0.ef1;
import md0.xm1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesHeroCarouselImageItemFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lbc/v;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__prevAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__nextAction", "d", "__image", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bc.v */
/* loaded from: classes12.dex */
public final class C6344v {

    /* renamed from: a */
    @NotNull
    public static final C6344v f33087a = new C6344v();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __prevAction;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f33092f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesPagingPrevAction", C41062e.m123518e("AffiliatesPagingPrevAction")).m146496c(C6317e0.f32917a.m27679a()).m146494a());
        __prevAction = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesPagingNextAction", C41062e.m123518e("AffiliatesPagingNextAction")).m146496c(C6315d0.f32907a.m27677a()).m146494a());
        __nextAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C6333m0.f33001a.m27695a()).m146494a());
        __image = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("prevAction", C50267re.INSTANCE.m156736a()).m146486e(listM123530q).m146484c(), new C46499t.a("nextAction", C50063qe.INSTANCE.m156158a()).m146486e(listM123530q2).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(xm1.INSTANCE.m162376a())).m146486e(listM123530q3).m146484c());
        f33092f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m27706a() {
        return __root;
    }
}
