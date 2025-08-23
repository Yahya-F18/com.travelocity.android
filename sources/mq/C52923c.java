package mq;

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
import md0.a10;
import md0.ef1;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p750xr.C83625d0;
import p750xr.C83662m1;

/* compiled from: ClientActionFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lmq/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analyticsList", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.c */
/* loaded from: classes14.dex */
public final class C52923c {

    /* renamed from: a */
    @NotNull
    public static final C52923c f212054a = new C52923c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analyticsList = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("analyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a())))).m146486e(listM123530q).m146484c(), new C46501u.a("FlightsResourceLinkAction", C41062e.m123518e("FlightsResourceLinkAction")).m146496c(C53003w1.f212481a.m166488a()).m146494a(), new C46501u.a("FlightsRedirectOrDialog", C41062e.m123518e("FlightsRedirectOrDialog")).m146496c(C53000v1.f212439a.m166485a()).m146494a(), new C46501u.a("FlightsSelectionAction", C41062e.m123518e("FlightsSelectionAction")).m146496c(C52922b2.f212051a.m166407a()).m146494a(), new C46501u.a("InsuranceSwitchToggleAction", C41062e.m123518e("InsuranceSwitchToggleAction")).m146496c(C52938f2.f212148a.m166423a()).m146494a(), new C46501u.a("FlightsSearchCriteriaChangeAction", C41062e.m123518e("FlightsSearchCriteriaChangeAction")).m146496c(C52918a2.f212038a.m166403a()).m146494a(), new C46501u.a("FlightsNavigateToDetails", C41062e.m123518e("FlightsNavigateToDetails")).m146496c(C83662m1.f345027a.m263600a()).m146494a(), new C46501u.a("FlightsBoundNavigation", C41062e.m123518e("FlightsBoundNavigation")).m146496c(C83625d0.f344836a.m263563a()).m146494a(), new C46501u.a("FlightsClickAction", C41062e.m123518e("FlightsClickAction")).m146496c(C52952j0.f212209a.m166437a()).m146494a(), new C46501u.a("FlightsDialogCloseAction", C41062e.m123518e("FlightsDialogCloseAction")).m146496c(C52972o0.f212299a.m166457a()).m146494a(), new C46501u.a("MultiItemSelectProducts", C41062e.m123518e("MultiItemSelectProducts")).m146496c(C52942g2.f212165a.m166427a()).m146494a());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166408a() {
        return __root;
    }
}
