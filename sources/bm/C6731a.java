package bm;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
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
import ma.C46503v;
import md0.ef1;
import md0.gs2;
import md0.nw0;
import md0.qr4;
import md0.rr4;
import md0.sd2;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidLodgingPrepareCheckoutMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lbm/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__failureReason", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__prepareCheckout", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bm.a */
/* loaded from: classes14.dex */
public final class C6731a {

    /* renamed from: a */
    @NotNull
    public static final C6731a f35232a = new C6731a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __failureReason;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __prepareCheckout;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c());
        __failureReason = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(PackagesConstants.PACKAGES_CHECKOUT_URL, qr4.INSTANCE.m156363a()).m146484c(), new C46499t.a("checkoutSessionToken", companion.m149368a()).m146484c(), new C46499t.a("checkoutSessionId", companion.m149368a()).m146484c(), new C46499t.a("tripId", rr4.INSTANCE.m156934a()).m146484c(), new C46499t.a("checkoutErrorToken", companion.m149368a()).m146484c(), new C46499t.a("failureReason", nw0.INSTANCE.m154700a()).m146486e(listM123530q).m146484c());
        __prepareCheckout = listM123530q2;
        C46499t.a aVar = new C46499t.a("prepareCheckout", C46503v.m146498b(gs2.INSTANCE.m150695a()));
        sd2.Companion companion2 = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m157752Y2()).m146463b(new C46464b0("activities")).m146462a(), new C46491p.a(companion2.m157758Z2()).m146463b(new C46464b0(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS)).m146462a(), new C46491p.a(companion2.m157765a3()).m146463b(new C46464b0("checkoutOptions")).m146462a(), new C46491p.a(companion2.m157772b3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m157779c3()).m146463b(new C46464b0("flights")).m146462a(), new C46491p.a(companion2.m157786d3()).m146463b(new C46464b0("groundTransfers")).m146462a(), new C46491p.a(companion2.m157793e3()).m146463b(new C46464b0("offerTokens")).m146462a(), new C46491p.a(companion2.m157807g3()).m146463b(new C46464b0("properties")).m146462a(), new C46491p.a(companion2.m157821i3()).m146463b(new C46464b0("totalPrice")).m146462a())).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m29127a() {
        return __root;
    }
}
