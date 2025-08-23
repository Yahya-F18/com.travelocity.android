package ig2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import ge.EgdsFilterPill;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jg2.InterfaceC36605c;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import oh2.PillFilterModel;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import sy.ListingsToggle;
import sy.LodgingOfferFilters;
import sy.PropertyUnitCategorization;
import tz2.InterfaceC74590v;

/* compiled from: PropertyUnitCategorizationViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0011*\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u0019\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0000*\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"", "Lsy/np$b;", "categorizedListings", "Ljg2/c;", "galleryAnalyticsHandler", "Lsy/v3;", "showMoreRoomsData", "Lsy/w6;", "lodgingOfferFilters", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "onShowFewerRooms", "Lig2/c7;", PhoneLaunchActivity.TAG, "(Ljava/util/List;Ljg2/c;Lsy/v3;Lsy/w6;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Lig2/c7;", "", "d", "(Lsy/np$b;)Z", "e", "Loh2/a;", "i", "(Lsy/w6;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.g7 */
/* loaded from: classes19.dex */
public final class C34301g7 {
    /* renamed from: d */
    public static final boolean m102111d(@NotNull PropertyUnitCategorization.CategorizedListing categorizedListing) {
        Intrinsics.checkNotNullParameter(categorizedListing, "<this>");
        return categorizedListing.getLodgingHeader() != null;
    }

    /* renamed from: e */
    public static final boolean m102112e(@NotNull PropertyUnitCategorization.CategorizedListing categorizedListing) {
        Intrinsics.checkNotNullParameter(categorizedListing, "<this>");
        return categorizedListing.getLodgingCategorizedUnit() != null;
    }

    @NotNull
    /* renamed from: f */
    public static final C34253c7 m102113f(@NotNull List<PropertyUnitCategorization.CategorizedListing> categorizedListings, @NotNull InterfaceC36605c galleryAnalyticsHandler, ListingsToggle listingsToggle, LodgingOfferFilters lodgingOfferFilters, @NotNull InterfaceC74590v tracking, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Function0<Unit> function02;
        Intrinsics.checkNotNullParameter(categorizedListings, "categorizedListings");
        Intrinsics.checkNotNullParameter(galleryAnalyticsHandler, "galleryAnalyticsHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        interfaceC3048a.mo12271u(-1499987851);
        if ((i15 & 4) != 0) {
            listingsToggle = null;
        }
        LodgingOfferFilters lodgingOfferFilters2 = (i15 & 8) != 0 ? null : lodgingOfferFilters;
        if ((i15 & 32) != 0) {
            interfaceC3048a.mo12271u(-1517366225);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ig2.e7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34301g7.m102114g();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            function02 = (Function0) objMo12199O;
        } else {
            function02 = function0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1499987851, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.propertyCategorizationViewModel (PropertyUnitCategorizationViewModel.kt:35)");
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-1517363795);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: ig2.f7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C34301g7.m102115h();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        String str = (String) objM256795d;
        C34265d7 c34265d7 = new C34265d7(categorizedListings, galleryAnalyticsHandler, listingsToggle, lodgingOfferFilters2, tracking, function02);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C34253c7.class), interfaceC4101i1M258235a, str, c34265d7, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C34253c7 c34253c7 = (C34253c7) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c34253c7;
    }

    /* renamed from: g */
    public static final Unit m102114g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final String m102115h() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: i */
    public static final List<PillFilterModel> m102116i(LodgingOfferFilters lodgingOfferFilters) {
        ArrayList arrayList = new ArrayList();
        List<LodgingOfferFilters.FilterPill> listM222323b = lodgingOfferFilters.m222323b();
        if (listM222323b != null) {
            ArrayList<EgdsFilterPill> arrayList2 = new ArrayList();
            Iterator<T> it = listM222323b.iterator();
            while (it.hasNext()) {
                EgdsFilterPill egdsFilterPill = ((LodgingOfferFilters.FilterPill) it.next()).getEgdsFilterPill();
                if (egdsFilterPill != null) {
                    arrayList2.add(egdsFilterPill);
                }
            }
            for (EgdsFilterPill egdsFilterPill2 : arrayList2) {
                EgdsFilterPill.SelectAnalytics selectAnalytics = egdsFilterPill2.getSelectAnalytics();
                ClientSideAnalytics clientSideAnalytics = selectAnalytics != null ? selectAnalytics.getClientSideAnalytics() : null;
                EgdsFilterPill.DeselectAnalytics deselectAnalytics = egdsFilterPill2.getDeselectAnalytics();
                ClientSideAnalytics clientSideAnalytics2 = deselectAnalytics != null ? deselectAnalytics.getClientSideAnalytics() : null;
                String primary = egdsFilterPill2.getPrimary();
                String str = primary == null ? "" : primary;
                boolean selected = egdsFilterPill2.getSelected();
                String id4 = egdsFilterPill2.getId();
                PillFilterModel pillFilterModel = new PillFilterModel(str, id4 == null ? "" : id4, selected, clientSideAnalytics, clientSideAnalytics2);
                if (pillFilterModel.m179649h()) {
                    arrayList.add(pillFilterModel);
                }
            }
        }
        return arrayList;
    }
}
