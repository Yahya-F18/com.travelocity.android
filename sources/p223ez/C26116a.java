package p223ez;

import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dz.C23690a;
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
import md0.b13;
import md0.e23;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidPropertyTranslateReviewQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lez/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__review", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__propertyInfo", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez.a */
/* loaded from: classes15.dex */
public final class C26116a {

    /* renamed from: a */
    @NotNull
    public static final C26116a f94631a = new C26116a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __review;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("PropertyReview", C41062e.m123518e("PropertyReview")).m146496c(C23690a.f82958a.m69641a()).m146494a());
        __review = listM123530q;
        C46499t.a aVar = new C46499t.a(Navigation.NAV_CUSTOMER_RECOMMENDATION, e23.INSTANCE.m149199a());
        b13.Companion companion = b13.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m147585k()).m146463b(new C46464b0("reviewId")).m146462a(), new C46491p.a(companion.m147586l()).m146463b(new C46464b0("targetLocale")).m146462a())).m146486e(listM123530q).m146484c());
        __propertyInfo = listM123518e;
        C46499t.a aVar2 = new C46499t.a("propertyInfo", C46503v.m146498b(companion.m147575a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160490Q7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160504R7()).m146463b(new C46464b0("propertyId")).m146462a())).m146486e(listM123518e).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m77430a() {
        return __root;
    }
}
