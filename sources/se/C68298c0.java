package se;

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
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingChangeRedirectPresentationFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lse/c0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onBookingServicingChangeRedirectAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onBookingServicingErrorSummary", "d", "__onBookingServicingAppNavigation", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.c0 */
/* loaded from: classes13.dex */
public final class C68298c0 {

    /* renamed from: a */
    @NotNull
    public static final C68298c0 f273390a = new C68298c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onBookingServicingChangeRedirectAction;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onBookingServicingErrorSummary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onBookingServicingAppNavigation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f273395f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("BookingServicingClientAction", C41063f.m123530q("BookingServicingAppNavigation", "BookingServicingCancellationAction", "BookingServicingChangeRedirectAction", "BookingServicingCloseAction", "BookingServicingDeeplinkAction", "BookingServicingDialogAction", "BookingServicingNavigateAction", "BookingServicingRefetch", "BookingServicingResourceLinkAction", "BookingServicingShoppingAction", "BookingServicingSignalAction", "BookingServicingSubmitAction", "BookingServicingVirtualAgentIntentAction"));
        C68337f0 c68337f0 = C68337f0.f273588a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c68337f0.m214245a()).m146494a());
        __onBookingServicingChangeRedirectAction = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingErrorSummary", C41062e.m123518e("BookingServicingErrorSummary")).m146496c(C68441n0.f274144a.m214349a()).m146494a());
        __onBookingServicingErrorSummary = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingClientAction", C41063f.m123530q("BookingServicingAppNavigation", "BookingServicingCancellationAction", "BookingServicingChangeRedirectAction", "BookingServicingCloseAction", "BookingServicingDeeplinkAction", "BookingServicingDialogAction", "BookingServicingNavigateAction", "BookingServicingRefetch", "BookingServicingResourceLinkAction", "BookingServicingShoppingAction", "BookingServicingSignalAction", "BookingServicingSubmitAction", "BookingServicingVirtualAgentIntentAction")).m146496c(c68337f0.m214245a()).m146494a());
        __onBookingServicingAppNavigation = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingChangeRedirectAction", C41062e.m123518e("BookingServicingChangeRedirectAction")).m146496c(listM123530q).m146494a(), new C46501u.a("BookingServicingErrorSummary", C41062e.m123518e("BookingServicingErrorSummary")).m146496c(listM123530q2).m146494a(), new C46501u.a("BookingServicingAppNavigation", C41062e.m123518e("BookingServicingAppNavigation")).m146496c(listM123530q3).m146494a());
        f273395f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214206a() {
        return __root;
    }
}
