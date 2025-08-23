package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ib2.C33993a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsComposableDrawer;
import s30.TripsViewHeader;
import za2.C86984d;

/* compiled from: TripsComposableDrawerVM.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ls30/b5;", "Lkb2/q0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/b5;)Lkb2/q0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.r0 */
/* loaded from: classes19.dex */
public final class C39107r0 {
    @NotNull
    /* renamed from: a */
    public static final TripsComposableDrawerVM m116817a(@NotNull TripsComposableDrawer tripsComposableDrawer) {
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        TripsViewHeader tripsViewHeader;
        Intrinsics.checkNotNullParameter(tripsComposableDrawer, "<this>");
        TripsComposableDrawer.TripsViewHeader tripsViewHeader2 = tripsComposableDrawer.getTripsViewHeader();
        za2.ClientSideImpressionAnalytics clientSideImpressionAnalyticsM272987a = null;
        TripsViewHeaderVM tripsViewHeaderVMM116769a = (tripsViewHeader2 == null || (tripsViewHeader = tripsViewHeader2.getTripsViewHeader()) == null) ? null : C39093m2.m116769a(tripsViewHeader);
        List<TripsComposableDrawer.Element> listM210654a = tripsComposableDrawer.m210654a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM210654a.iterator();
        while (it.hasNext()) {
            InterfaceC39110s0 interfaceC39110s0M101151a = C33993a.f128972a.m101151a(((TripsComposableDrawer.Element) it.next()).getTripsComposableElementOrContainer());
            if (interfaceC39110s0M101151a != null) {
                arrayList.add(interfaceC39110s0M101151a);
            }
        }
        TripsComposableDrawer.ImpressionTracking impressionTracking = tripsComposableDrawer.getImpressionTracking();
        if (impressionTracking != null && (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) != null) {
            clientSideImpressionAnalyticsM272987a = C86984d.m272987a(clientSideImpressionAnalytics);
        }
        return new TripsComposableDrawerVM(tripsViewHeaderVMM116769a, arrayList, clientSideImpressionAnalyticsM272987a);
    }
}
