package aw;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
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
import md0.C48056gq;
import md0.a10;
import md0.ef1;
import md0.fs2;
import md0.qr4;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p405le.C43672r0;

/* compiled from: PrepareChangeCheckoutMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Law/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__displayAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__error", "d", "__prepareChangeCheckout", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "common-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw.a */
/* loaded from: classes15.dex */
public final class C5469a {

    /* renamed from: a */
    @NotNull
    public static final C5469a f29392a = new C5469a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __error;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __prepareChangeCheckout;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43672r0.f174872a.m137108a()).m146494a());
        __displayAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("displayAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a())))).m146486e(listM123530q).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c());
        __error = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a(PackagesConstants.PACKAGES_CHECKOUT_URL, qr4.INSTANCE.m156363a()).m146484c(), new C46499t.a("error", C48056gq.INSTANCE.m150656a()).m146486e(listM123530q2).m146484c());
        __prepareChangeCheckout = listM123530q3;
        C46499t.a aVar = new C46499t.a("prepareChangeCheckout", C46503v.m146498b(fs2.INSTANCE.m150144a()));
        sd2.Companion companion2 = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m157710R2()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m157716S2()).m146463b(new C46464b0("lodgingInput")).m146462a(), new C46491p.a(companion2.m157722T2()).m146463b(new C46464b0(UrlParamsAndKeys.optionsParam)).m146462a(), new C46491p.a(companion2.m157728U2()).m146463b(new C46464b0("tripId")).m146462a())).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m25221a() {
        return __root;
    }
}
