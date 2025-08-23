package lu;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.pm0;
import md0.rn3;
import org.jetbrains.annotations.NotNull;
import p288he.C31896h0;
import p288he.C31928p0;

/* compiled from: InsurtechTestimonialFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Llu/w1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__expando", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onTestimonialHeadingElements", "d", "__header", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lu.w1 */
/* loaded from: classes15.dex */
public final class C45389w1 {

    /* renamed from: a */
    @NotNull
    public static final C45389w1 f182366a = new C45389w1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expando;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTestimonialHeadingElements;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSExpandoPeek", C41062e.m123518e("EGDSExpandoPeek")).m146496c(C31896h0.f119896a.m94583a()).m146494a());
        __expando = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSIconText", C41062e.m123518e("EGDSIconText")).m146496c(C31928p0.f119997a.m94615a()).m146494a());
        __onTestimonialHeadingElements = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TestimonialHeadingElements", C41063f.m123530q("EGDSIconText", "EGDSPlainText")).m146496c(listM123530q2).m146494a());
        __header = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("expando", pm0.INSTANCE.m155710a()).m146486e(listM123530q).m146484c(), new C46499t.a("header", rn3.INSTANCE.m156877a()).m146486e(listM123530q3).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.m149368a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m143166a() {
        return __root;
    }
}
