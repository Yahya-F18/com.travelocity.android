package mt;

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
import md0.cq3;
import md0.ef1;
import md0.th1;
import md0.uh1;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p405le.C43682z;

/* compiled from: HelpCenterTripCategoryFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lmt/u;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__bookingIcons", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__image", "d", "__tripBookings", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mt.u */
/* loaded from: classes14.dex */
public final class C53150u {

    /* renamed from: a */
    @NotNull
    public static final C53150u f213138a = new C53150u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingIcons;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripBookings;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f213143f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("size", uh1.INSTANCE.m159157a()).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c());
        __bookingIcons = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a());
        __image = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingDetail", C41062e.m123518e("BookingDetail")).m146496c(C53155z.f213162a.m166794a()).m146494a());
        __tripBookings = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("backToTripButton", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("bookingIcons", C46503v.m146497a(C46503v.m146498b(th1.INSTANCE.m158586a()))).m146486e(listM123530q).m146484c(), new C46499t.a("header", companion.m149368a()).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123530q2).m146484c(), new C46499t.a("numberOfBooking", companion.m149368a()).m146484c(), new C46499t.a("timePeriod", companion.m149368a()).m146484c(), new C46499t.a("tripBookings", C46503v.m146497a(C46503v.m146498b(cq3.INSTANCE.m148457a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("tripId", companion.m149368a()).m146484c(), new C46499t.a("tripName", companion.m149368a()).m146484c(), new C46499t.a("yearOfTrip", companion.m149368a()).m146484c());
        f213143f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166789a() {
        return __root;
    }
}
