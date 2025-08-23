package mq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.lz0;
import md0.no0;
import md0.s81;
import md0.zu2;
import org.jetbrains.annotations.NotNull;
import p016ak.C1200k;
import p288he.C31901i1;

/* compiled from: FlightsPMPJourneyFareFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lmq/q1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__priceMatchPromiseToggleCard", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__priceDisplay", "d", "__priceLockupWithPMP", "e", "__selectFareActionWithPMP", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.q1 */
/* loaded from: classes14.dex */
public final class C52981q1 {

    /* renamed from: a */
    @NotNull
    public static final C52981q1 f212334a = new C52981q1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceMatchPromiseToggleCard;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceDisplay;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceLockupWithPMP;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectFareActionWithPMP;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceMatchPromiseToggleableCard", C41062e.m123518e("PriceMatchPromiseToggleableCard")).m146496c(C52970n2.f212290a.m166455a()).m146494a());
        __priceMatchPromiseToggleCard = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPriceDisplay", C41062e.m123518e("FlightsPriceDisplay")).m146496c(C1200k.f6116a.m3745a()).m146494a());
        __priceDisplay = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPriceLockup", C41062e.m123518e("EGDSPriceLockup")).m146496c(C31901i1.f119911a.m94588a()).m146494a());
        __priceLockupWithPMP = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction")).m146496c(C53007y.f212499a.m166492a()).m146494a());
        __selectFareActionWithPMP = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("priceMatchPromiseToggleCard", zu2.INSTANCE.m163606a()).m146486e(listM123530q).m146484c(), new C46499t.a("priceDisplay", s81.INSTANCE.m157179a()).m146486e(listM123530q2).m146484c(), new C46499t.a("priceLockupWithPMP", C46503v.m146498b(no0.INSTANCE.m154523a())).m146486e(listM123530q3).m146484c(), new C46499t.a("selectFareActionWithPMP", C46503v.m146498b(lz0.INSTANCE.m153558a())).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166466a() {
        return __root;
    }
}
