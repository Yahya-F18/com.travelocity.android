package p625ty;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.a12;
import md0.a23;
import md0.ef1;
import md0.o02;
import md0.tc2;
import md0.z13;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarPropertyPriceInfoSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lty/h4;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__qualifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__subText", "d", "__displayPrice", "e", "__options", PhoneLaunchActivity.TAG, "__price", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.h4 */
/* loaded from: classes15.dex */
public final class C74432h4 {

    /* renamed from: a */
    @NotNull
    public static final C74432h4 f300773a = new C74432h4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __qualifier;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subText;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayPrice;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f300780h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __qualifier = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __subText = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("formatted", C46503v.m146498b(companion.m149368a())).m146484c());
        __displayPrice = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("displayPrice", tc2.INSTANCE.m158518a()).m146486e(listM123518e3).m146484c());
        __options = listM123518e4;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146497a(C46503v.m146498b(a23.INSTANCE.m147043a()))).m146486e(listM123518e4).m146484c());
        __price = listM123518e5;
        __root = C41063f.m123530q(new C46499t.a("qualifier", o02.INSTANCE.m154764a()).m146486e(listM123518e).m146484c(), new C46499t.a("subText", a12.INSTANCE.m147021a()).m146486e(listM123518e2).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(z13.INSTANCE.m163167a())).m146486e(listM123518e5).m146484c());
        f300780h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234483a() {
        return __root;
    }
}
