package p184dp;

import com.expedia.bookings.utils.Constants;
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
import md0.g41;
import md0.l41;
import md0.n71;
import md0.yz0;
import mq.C52920b0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsFlexSearchResultCellSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ldp/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__nextSearchCriteria", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__accessibility", "d", "__selectAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dp.a */
/* loaded from: classes14.dex */
public final class C22841a {

    /* renamed from: a */
    @NotNull
    public static final C22841a f79084a = new C22841a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextSearchCriteria;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibility;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f79089f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsNextJourneyCriteriaValues", C41062e.m123518e("FlightsNextJourneyCriteriaValues")).m146496c(C22842b.f79090a.m66907a()).m146494a());
        __nextSearchCriteria = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("highlightDescription", companion.m149368a()).m146484c(), new C46499t.a("selectionDescription", companion.m149368a()).m146484c());
        __accessibility = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(C52920b0.f212046a.m166405a()).m146494a());
        __selectAnalytics = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("nextSearchCriteria", n71.INSTANCE.m154271a()).m146486e(listM123530q).m146484c(), new C46499t.a("valueText", companion.m149368a()).m146484c(), new C46499t.a("labelText", companion.m149368a()).m146484c(), new C46499t.a("theme", C46503v.m146498b(l41.INSTANCE.m153090a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(g41.INSTANCE.m150324a())).m146486e(listM123530q2).m146484c(), new C46499t.a("selectAnalytics", C46503v.m146498b(yz0.INSTANCE.m163129a())).m146486e(listM123530q3).m146484c());
        f79089f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m66906a() {
        return __root;
    }
}
