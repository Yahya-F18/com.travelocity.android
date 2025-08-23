package p540qi;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.lq2;
import md0.mo0;
import md0.mp2;
import md0.uq2;
import md0.xm3;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentInstrumentElementSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lqi/q0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__logo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__fopText", "d", "__storedCardConfig", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qi.q0 */
/* loaded from: classes13.dex */
public final class C62414q0 {

    /* renamed from: a */
    @NotNull
    public static final C62414q0 f248720a = new C62414q0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __logo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fopText;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __storedCardConfig;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f248725f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentTypeLogo", C41062e.m123518e("PaymentTypeLogo")).m146496c(C62388e1.f248614a.m194445a()).m146494a());
        __logo = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __fopText = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, companion.m149368a()).m146484c(), new C46499t.a("postalCode", companion.m149368a()).m146484c(), new C46499t.a("storedPaymentInstrumentId", C46503v.m146498b(companion.m149368a())).m146484c());
        __storedCardConfig = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("elementId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("fopId", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("logo", C46503v.m146498b(uq2.INSTANCE.m159319a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("fopText", C46503v.m146498b(mo0.INSTANCE.m153949a())).m146486e(listM123518e).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("isDefault", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("state", C46503v.m146498b(lq2.INSTANCE.m153413a())).m146484c(), new C46499t.a("isExpired", companion2.m162790a()).m146484c(), new C46499t.a("isStoredCard", companion2.m162790a()).m146484c(), new C46499t.a(CarsTestingTags.CHECKBOX_COMPONENT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("paymentMethod", mp2.INSTANCE.m153972a()).m146484c(), new C46499t.a("paymentMethodUrn", companion.m149368a()).m146484c(), new C46499t.a("viewType", companion.m149368a()).m146484c(), new C46499t.a("paymentInstrumentType", companion.m149368a()).m146484c(), new C46499t.a("storedCardConfig", xm3.INSTANCE.m162381a()).m146486e(listM123530q2).m146484c());
        f248725f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m194471a() {
        return __root;
    }
}
