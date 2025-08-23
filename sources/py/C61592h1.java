package py;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.c22;
import md0.d22;
import md0.ef1;
import md0.tc2;
import md0.xq4;
import md0.ze1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyPriceOptionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lpy/h1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__strikeOut", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__disclaimer", "d", "__primaryUIButton", "e", "__priceDisclaimer", PhoneLaunchActivity.TAG, "__displayPrice", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py.h1 */
/* loaded from: classes15.dex */
public final class C61592h1 {

    /* renamed from: a */
    @NotNull
    public static final C61592h1 f244948a = new C61592h1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __strikeOut;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryUIButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceDisclaimer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayPrice;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C46499t c46499tM146484c = new C46499t.a("amount", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c();
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a("formatted", C46503v.m146498b(companion.m149368a())).m146484c());
        __strikeOut = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __disclaimer = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
        __primaryUIButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("primaryUIButton", xq4.INSTANCE.m162441a()).m146486e(listM123530q2).m146484c());
        __priceDisclaimer = listM123530q3;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("formatted", C46503v.m146498b(companion.m149368a())).m146484c());
        __displayPrice = listM123518e2;
        tc2.Companion companion2 = tc2.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("strikeOut", companion2.m158518a()).m146486e(listM123530q).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c(), new C46499t.a("disclaimer", d22.INSTANCE.m148650a()).m146486e(listM123518e).m146484c(), new C46499t.a("priceDisclaimer", c22.INSTANCE.m148102a()).m146486e(listM123530q3).m146484c(), new C46499t.a("formattedDisplayPrice", companion.m149368a()).m146484c(), new C46499t.a("displayPrice", companion2.m158518a()).m146486e(listM123518e2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m192305a() {
        return __root;
    }
}
