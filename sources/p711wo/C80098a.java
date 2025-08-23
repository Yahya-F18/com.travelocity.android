package p711wo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.b31;
import md0.ef1;
import md0.qr4;
import md0.v41;
import md0.w71;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p750xr.C83681r0;

/* compiled from: CodeShareFlightsStandardOfferSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lwo/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__detailsAndFares", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__image", "d", "__airlines", "e", "__journeys", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wo.a */
/* loaded from: classes14.dex */
public final class C80098a {

    /* renamed from: a */
    @NotNull
    public static final C80098a f330908a = new C80098a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsAndFares;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __airlines;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeys;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDetailsAndFaresPresentation", C41062e.m123518e("FlightsDetailsAndFaresPresentation")).m146496c(C83681r0.f345134a.m263619a()).m146494a());
        __detailsAndFares = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c());
        __image = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(xm1.INSTANCE.m162376a())).m146486e(listM123518e).m146484c());
        __airlines = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("detailsAndFares", b31.INSTANCE.m147618a()).m146486e(listM123530q).m146484c(), new C46499t.a("airlines", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(v41.INSTANCE.m160994a())))).m146486e(listM123530q2).m146484c());
        __journeys = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("journeys", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(w71.INSTANCE.m161605a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("journeyContinuationId", companion.m149368a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m252979a() {
        return __root;
    }
}
