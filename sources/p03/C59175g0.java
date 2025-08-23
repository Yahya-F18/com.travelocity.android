package p03;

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
import org.jetbrains.annotations.NotNull;
import x03.C81320l0;
import x03.C81360t0;
import x03.C81372v2;
import x03.C81378w3;
import x03.EnumC81380x0;

/* compiled from: IdentityImageSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lp03/g0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__image", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__overlayToolbar", "d", "__overlayToolbarAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: p03.g0 */
/* loaded from: classes3.dex */
public final class C59175g0 {

    /* renamed from: a */
    @NotNull
    public static final C59175g0 f235300a = new C59175g0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __overlayToolbar;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __overlayToolbarAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C59179h0.f235311a.m185147a()).m146494a());
        __image = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("UIToolbar", C41062e.m123518e("UIToolbar")).m146496c(C59217q2.f235434a.m185185a()).m146494a());
        __overlayToolbar = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("IdentityAnalyticsEvent", C41063f.m123530q("IdentityAnalyticsImpressionEvent", "IdentityAnalyticsInteractionEvent", "IdentityAnalyticsOutcomeEvent")).m146496c(C59166e.f235271a.m185134a()).m146494a());
        __overlayToolbarAnalytics = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C81372v2.INSTANCE.m257307a()).m146486e(listM123530q).m146484c(), new C46499t.a("overlayToolbar", C81378w3.INSTANCE.m257323a()).m146486e(listM123530q2).m146484c(), new C46499t.a("analyticsPayloadType", EnumC81380x0.INSTANCE.m257334a()).m146484c(), new C46499t.a("overlayToolbarAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C81360t0.INSTANCE.m257279a())))).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185143a() {
        return __root;
    }
}
