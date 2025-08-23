package kb2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb2.C7834b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb2.AbstractC39099o1;
import kb2.AbstractC39105q1;
import kb2.AbstractC39132z1;
import ke.Date;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.EnumC49272mm;
import md0.IdentityInput;
import md0.mt0;
import md0.wf1;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import s30.DateRange;
import s30.TripsAction;
import s30.TripsActionOrActionContainerAction;
import s30.TripsButton;
import s30.TripsCoachmark;
import s30.TripsInlineActionToast;
import s30.TripsOpenSaveToTripDrawerAction;
import s30.TripsSaveActivityAttributes;
import s30.TripsSaveCarOfferAttributes;
import s30.TripsSaveFlightSearchAttributes;
import s30.TripsSaveItem;
import s30.TripsSaveItemButtonView;
import s30.TripsSaveItemHeartView;
import s30.TripsSaveItemProperties;
import s30.TripsSavePackageAttributes;
import s30.TripsSaveStayAttributes;
import s30.TripsToast;
import za2.C86987g;
import za2.C86989i;
import za2.DateData;

/* compiled from: TripsSaveItemVM.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\u0012*\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0012*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010%\u001a\u00020$*\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010)\u001a\u00020(*\u00020'H\u0002¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010-\u001a\u00020,*\u00020+H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0013\u00101\u001a\u000200*\u00020/H\u0002¢\u0006\u0004\b1\u00102\u001a'\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\n2\u0006\u00103\u001a\u00020\u00032\u0006\u00105\u001a\u000204H\u0001¢\u0006\u0004\b7\u00108\"\u0017\u0010=\u001a\u0004\u0018\u00010:*\u0002098F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, m122960d2 = {"Ls30/zj;", "Lmd0/mt0;", "lob", "Lkb2/s1;", "n", "(Ls30/zj;Lmd0/mt0;)Lkb2/s1;", "Ls30/zj$b;", "Ls30/w4;", "s", "(Ls30/zj$b;)Ls30/w4;", "Ln0/d3;", "t", "(Ls30/zj;Lmd0/mt0;Landroidx/compose/runtime/a;I)Ln0/d3;", "Ls30/dk;", "Lkb2/z1$b;", "r", "(Ls30/dk;)Lkb2/z1$b;", "Ls30/ak;", "Lkb2/z1$a;", "q", "(Ls30/ak;)Lkb2/z1$a;", "Lke/w3;", "o", "(Lke/w3;)Lkb2/z1$a;", "Lke/c4;", "p", "(Lke/c4;)Lkb2/z1$a;", "Ls30/mj;", "Lkb2/o1$a;", "h", "(Ls30/mj;)Lkb2/o1$a;", "Ls30/ml;", "Lkb2/o1$e;", "l", "(Ls30/ml;)Lkb2/o1$e;", "Ls30/wj;", "Lkb2/o1$b;", "i", "(Ls30/wj;)Lkb2/o1$b;", "Ls30/mk;", "Lkb2/r1;", "m", "(Ls30/mk;)Lkb2/r1;", "Ls30/pj;", "Lkb2/o1$c;", "j", "(Ls30/pj;)Lkb2/o1$c;", "Ls30/kl;", "Lkb2/o1$d;", "k", "(Ls30/kl;)Lkb2/o1$d;", "data", "Lmd0/u40;", "context", "Lmd0/mm;", PhoneLaunchActivity.TAG, "(Lkb2/s1;Lmd0/u40;Landroidx/compose/runtime/a;I)Ln0/d3;", "Lkb2/k2;", "Ls30/uh;", "g", "(Lkb2/k2;)Ls30/uh;", "tripsOpenSaveToTripDrawerAction", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.y1 */
/* loaded from: classes19.dex */
public final class C39129y1 {
    @NotNull
    /* renamed from: f */
    public static final InterfaceC53426d3<EnumC49272mm> m116902f(@NotNull TripsSaveItemVM data, @NotNull ContextInput context, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC53426d3<EnumC49272mm> interfaceC53426d3M167631r;
        AbstractC46506w0<EnumC49272mm> abstractC46506w0M148362a;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        interfaceC3048a.mo12271u(911444338);
        if (C3049b.m12463J()) {
            C3049b.m12472S(911444338, i14, -1, "com.eg.shareduicomponents.legacy.trips.model.getAuthStateByPageLocation (TripsSaveItemVM.kt:437)");
        }
        IdentityInput identityInputM146515a = context.m158964h().m146515a();
        EnumC49272mm enumC49272mmM146515a = (identityInputM146515a == null || (abstractC46506w0M148362a = identityInputM146515a.m148362a()) == null) ? null : abstractC46506w0M148362a.m146515a();
        if (data.getSource() == EnumC39121w.f151716l) {
            interfaceC3048a.mo12271u(506251588);
            interfaceC3048a.mo12271u(1817446014);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(enumC49272mmM146515a, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC53426d3M167631r = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1817447543);
            interfaceC53426d3M167631r = C53493s2.m167631r(enumC49272mmM146515a, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    /* renamed from: g */
    public static final TripsOpenSaveToTripDrawerAction m116903g(@NotNull TripsViewData tripsViewData) {
        TripsInlineActionToast tripsInlineActionToast;
        TripsInlineActionToast.Button button;
        TripsButton tripsButton;
        TripsButton.ButtonAction buttonAction;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        TripsAction tripsAction;
        Intrinsics.checkNotNullParameter(tripsViewData, "<this>");
        TripsToast toast = tripsViewData.getToast();
        if (toast == null || (tripsInlineActionToast = toast.getTripsInlineActionToast()) == null || (button = tripsInlineActionToast.getButton()) == null || (tripsButton = button.getTripsButton()) == null || (buttonAction = tripsButton.getButtonAction()) == null || (tripsActionOrActionContainerAction = buttonAction.getTripsActionOrActionContainerAction()) == null || (tripsAction = tripsActionOrActionContainerAction.getTripsAction()) == null) {
            return null;
        }
        return tripsAction.getTripsOpenSaveToTripDrawerAction();
    }

    /* renamed from: h */
    public static final AbstractC39099o1.ActivityAttributes m116904h(TripsSaveActivityAttributes tripsSaveActivityAttributes) {
        DateRange dateRange;
        TripsSaveActivityAttributes.DateRange dateRange2 = tripsSaveActivityAttributes.getDateRange();
        return new AbstractC39099o1.ActivityAttributes((dateRange2 == null || (dateRange = dateRange2.getDateRange()) == null) ? null : C86989i.m272995a(dateRange), tripsSaveActivityAttributes.getRegionId());
    }

    /* renamed from: i */
    public static final AbstractC39099o1.FlightSearchAttributes m116905i(TripsSaveFlightSearchAttributes tripsSaveFlightSearchAttributes) {
        return new AbstractC39099o1.FlightSearchAttributes(C39097o.m116781a(tripsSaveFlightSearchAttributes.getSearchCriteria().getFlightSearchCriteria()));
    }

    /* renamed from: j */
    public static final AbstractC39099o1.SaveCarOfferAttributes m116906j(TripsSaveCarOfferAttributes tripsSaveCarOfferAttributes) {
        String categoryCode = tripsSaveCarOfferAttributes.getCategoryCode();
        String fuelAcCode = tripsSaveCarOfferAttributes.getFuelAcCode();
        String offerToken = tripsSaveCarOfferAttributes.getOfferToken();
        String typeCode = tripsSaveCarOfferAttributes.getTypeCode();
        return new AbstractC39099o1.SaveCarOfferAttributes(categoryCode, fuelAcCode, offerToken, C39058e.m116628b(tripsSaveCarOfferAttributes.getSearchCriteria()), tripsSaveCarOfferAttributes.getTransmissionDriveCode(), typeCode, tripsSaveCarOfferAttributes.getVendorCode());
    }

    /* renamed from: k */
    public static final AbstractC39099o1.SavePackageAttributes m116907k(TripsSavePackageAttributes tripsSavePackageAttributes) {
        return new AbstractC39099o1.SavePackageAttributes(tripsSavePackageAttributes.getPackageOfferId(), tripsSavePackageAttributes.getSessionId());
    }

    /* renamed from: l */
    public static final AbstractC39099o1.StayAttributes m116908l(TripsSaveStayAttributes tripsSaveStayAttributes) {
        Date date;
        Date date2;
        TripsSaveStayAttributes.CheckInDate checkInDate = tripsSaveStayAttributes.getCheckInDate();
        ArrayList arrayList = null;
        DateData dateDataM272991a = (checkInDate == null || (date2 = checkInDate.getDate()) == null) ? null : C86987g.m272991a(date2);
        TripsSaveStayAttributes.CheckoutDate checkoutDate = tripsSaveStayAttributes.getCheckoutDate();
        DateData dateDataM272991a2 = (checkoutDate == null || (date = checkoutDate.getDate()) == null) ? null : C86987g.m272991a(date);
        String regionId = tripsSaveStayAttributes.getRegionId();
        List<TripsSaveStayAttributes.RoomConfiguration> listM211860d = tripsSaveStayAttributes.m211860d();
        if (listM211860d != null) {
            List<TripsSaveStayAttributes.RoomConfiguration> list = listM211860d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C7834b.m32274b(((TripsSaveStayAttributes.RoomConfiguration) it.next()).getPropertyRoom()));
            }
        }
        return new AbstractC39099o1.StayAttributes(dateDataM272991a, dateDataM272991a2, regionId, arrayList);
    }

    /* renamed from: m */
    public static final TripsSaveItemPropertiesData m116909m(TripsSaveItemProperties tripsSaveItemProperties) {
        TripsSaveItemProperties.Analytics analytics = tripsSaveItemProperties.getAnalytics();
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = analytics != null ? analytics.getUisPrimeClientSideAnalytics() : null;
        return new TripsSaveItemPropertiesData(tripsSaveItemProperties.getAccessibility(), uisPrimeClientSideAnalytics != null ? new UisPrimeClientSideAnalytics(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.m120756c()) : null);
    }

    @NotNull
    /* renamed from: n */
    public static final TripsSaveItemVM m116910n(@NotNull TripsSaveItem tripsSaveItem, @NotNull mt0 lob) {
        TripsSaveItemButtonView tripsSaveItemButtonView;
        TripsSaveItemHeartView tripsSaveItemHeartView;
        TripsSavePackageAttributes tripsSavePackageAttributes;
        TripsSaveCarOfferAttributes tripsSaveCarOfferAttributes;
        TripsSaveFlightSearchAttributes tripsSaveFlightSearchAttributes;
        TripsSaveStayAttributes tripsSaveStayAttributes;
        TripsSaveActivityAttributes tripsSaveActivityAttributes;
        Intrinsics.checkNotNullParameter(tripsSaveItem, "<this>");
        Intrinsics.checkNotNullParameter(lob, "lob");
        TripsSaveItem.Attributes attributes = tripsSaveItem.getAttributes();
        AbstractC39099o1 abstractC39099o1M116904h = (attributes == null || (tripsSaveActivityAttributes = attributes.getTripsSaveActivityAttributes()) == null) ? null : m116904h(tripsSaveActivityAttributes);
        TripsSaveItem.Attributes attributes2 = tripsSaveItem.getAttributes();
        AbstractC39099o1 abstractC39099o1M116908l = (attributes2 == null || (tripsSaveStayAttributes = attributes2.getTripsSaveStayAttributes()) == null) ? null : m116908l(tripsSaveStayAttributes);
        TripsSaveItem.Attributes attributes3 = tripsSaveItem.getAttributes();
        AbstractC39099o1 abstractC39099o1M116905i = (attributes3 == null || (tripsSaveFlightSearchAttributes = attributes3.getTripsSaveFlightSearchAttributes()) == null) ? null : m116905i(tripsSaveFlightSearchAttributes);
        TripsSaveItem.Attributes attributes4 = tripsSaveItem.getAttributes();
        AbstractC39099o1 abstractC39099o1M116906j = (attributes4 == null || (tripsSaveCarOfferAttributes = attributes4.getTripsSaveCarOfferAttributes()) == null) ? null : m116906j(tripsSaveCarOfferAttributes);
        TripsSaveItem.Attributes attributes5 = tripsSaveItem.getAttributes();
        AbstractC39099o1 abstractC39099o1M116907k = (attributes5 == null || (tripsSavePackageAttributes = attributes5.getTripsSavePackageAttributes()) == null) ? null : m116907k(tripsSavePackageAttributes);
        if (abstractC39099o1M116904h == null) {
            abstractC39099o1M116904h = abstractC39099o1M116908l != null ? abstractC39099o1M116908l : abstractC39099o1M116905i != null ? abstractC39099o1M116905i : abstractC39099o1M116906j != null ? abstractC39099o1M116906j : abstractC39099o1M116907k != null ? abstractC39099o1M116907k : null;
        }
        TripsSaveItem.ViewType viewType = tripsSaveItem.getViewType();
        AbstractC39132z1 abstractC39132z1M116914r = (viewType == null || (tripsSaveItemHeartView = viewType.getTripsSaveItemHeartView()) == null) ? null : m116914r(tripsSaveItemHeartView);
        TripsSaveItem.ViewType viewType2 = tripsSaveItem.getViewType();
        AbstractC39132z1 abstractC39132z1M116913q = (viewType2 == null || (tripsSaveItemButtonView = viewType2.getTripsSaveItemButtonView()) == null) ? null : m116913q(tripsSaveItemButtonView);
        return new TripsSaveItemVM(abstractC39099o1M116904h, C53513x2.m167685f(Boolean.valueOf(tripsSaveItem.getInitialChecked()), null, 2, null), tripsSaveItem.getItemId(), m116909m(tripsSaveItem.getRemove().getTripsSaveItemProperties()), m116909m(tripsSaveItem.getSave().getTripsSaveItemProperties()), C39124x.m116886a(tripsSaveItem.getSource()), tripsSaveItem.getSubscriptionAttributes(), lob, null, abstractC39132z1M116913q != null ? abstractC39132z1M116913q : abstractC39132z1M116914r, m116915s(tripsSaveItem.getCoachmark()), null, 2304, null);
    }

    /* renamed from: o */
    public static final AbstractC39132z1.TripsSaveItemButtonView m116911o(UiPrimaryButton uiPrimaryButton) {
        return new AbstractC39132z1.TripsSaveItemButtonView(new AbstractC39105q1.PrimaryButton(uiPrimaryButton.getPrimary(), null, 2, null));
    }

    /* renamed from: p */
    public static final AbstractC39132z1.TripsSaveItemButtonView m116912p(UiSecondaryButton uiSecondaryButton) {
        return new AbstractC39132z1.TripsSaveItemButtonView(new AbstractC39105q1.SecondaryButton(uiSecondaryButton.getPrimary(), null, 2, null));
    }

    /* renamed from: q */
    public static final AbstractC39132z1.TripsSaveItemButtonView m116913q(TripsSaveItemButtonView tripsSaveItemButtonView) {
        UiSecondaryButton uiSecondaryButton;
        UiPrimaryButton uiPrimaryButton;
        TripsSaveItemButtonView.Button button = tripsSaveItemButtonView.getButton();
        AbstractC39132z1.TripsSaveItemButtonView tripsSaveItemButtonViewM116912p = null;
        AbstractC39132z1.TripsSaveItemButtonView tripsSaveItemButtonViewM116911o = (button == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null) ? null : m116911o(uiPrimaryButton);
        TripsSaveItemButtonView.Button button2 = tripsSaveItemButtonView.getButton();
        if (button2 != null && (uiSecondaryButton = button2.getUiSecondaryButton()) != null) {
            tripsSaveItemButtonViewM116912p = m116912p(uiSecondaryButton);
        }
        return tripsSaveItemButtonViewM116911o == null ? tripsSaveItemButtonViewM116912p : tripsSaveItemButtonViewM116911o;
    }

    /* renamed from: r */
    public static final AbstractC39132z1.TripsSaveItemHeartView m116914r(TripsSaveItemHeartView tripsSaveItemHeartView) {
        wf1 heartOutlineType = tripsSaveItemHeartView.getHeartOutlineType();
        if (heartOutlineType != null) {
            return new AbstractC39132z1.TripsSaveItemHeartView(heartOutlineType);
        }
        return null;
    }

    /* renamed from: s */
    public static final TripsCoachmark m116915s(TripsSaveItem.Coachmark coachmark) {
        if (coachmark != null) {
            return coachmark.getTripsCoachmark();
        }
        return null;
    }

    @NotNull
    /* renamed from: t */
    public static final InterfaceC53426d3<TripsSaveItemVM> m116916t(@NotNull final TripsSaveItem tripsSaveItem, @NotNull final mt0 lob, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(tripsSaveItem, "<this>");
        Intrinsics.checkNotNullParameter(lob, "lob");
        interfaceC3048a.mo12271u(2126575526);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2126575526, i14, -1, "com.eg.shareduicomponents.legacy.trips.model.rememberTripsSaveItemVM (TripsSaveItemVM.kt:338)");
        }
        Object[] objArr = {tripsSaveItem};
        interfaceC3048a.mo12271u(-1032248733);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new Function2() { // from class: kb2.t1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C39129y1.m116917u((InterfaceC81235m) obj, (InterfaceC53426d3) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function2 function2 = (Function2) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1032245847);
        int i15 = (i14 & 112) ^ 48;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(tripsSaveItem) | ((i15 > 32 && interfaceC3048a.mo12268t(lob)) || (i14 & 48) == 32);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: kb2.u1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C39129y1.m116918v(tripsSaveItem, lob, (InterfaceC53449i1) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        InterfaceC81233k interfaceC81233kM256829a = C81234l.m256829a(function2, (Function1) objMo12199O2);
        interfaceC3048a.mo12271u(-1032242207);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(tripsSaveItem) | ((i15 > 32 && interfaceC3048a.mo12268t(lob)) || (i14 & 48) == 32);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function0() { // from class: kb2.v1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C39129y1.m116920x(tripsSaveItem, lob);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3 = (InterfaceC53426d3) C81225c.m256795d(objArr, interfaceC81233kM256829a, null, (Function0) objMo12199O3, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3;
    }

    /* renamed from: u */
    public static final InterfaceC53449i1 m116917u(InterfaceC81235m Saver, InterfaceC53426d3 saveItemVM) {
        Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
        Intrinsics.checkNotNullParameter(saveItemVM, "saveItemVM");
        return ((TripsSaveItemVM) saveItemVM.getValue()).m116839f();
    }

    /* renamed from: v */
    public static final InterfaceC53426d3 m116918v(final TripsSaveItem tripsSaveItem, final mt0 mt0Var, final InterfaceC53449i1 initialChecked) {
        Intrinsics.checkNotNullParameter(initialChecked, "initialChecked");
        return C53493s2.m167617d(new Function0() { // from class: kb2.w1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C39129y1.m116919w(tripsSaveItem, mt0Var, initialChecked);
            }
        });
    }

    /* renamed from: w */
    public static final TripsSaveItemVM m116919w(TripsSaveItem tripsSaveItem, mt0 mt0Var, InterfaceC53449i1 interfaceC53449i1) {
        return TripsSaveItemVM.m116823b(m116910n(tripsSaveItem, mt0Var), null, interfaceC53449i1, null, null, null, null, null, null, null, null, null, null, 4093, null);
    }

    /* renamed from: x */
    public static final InterfaceC53426d3 m116920x(final TripsSaveItem tripsSaveItem, final mt0 mt0Var) {
        return C53493s2.m167617d(new Function0() { // from class: kb2.x1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C39129y1.m116921y(tripsSaveItem, mt0Var);
            }
        });
    }

    /* renamed from: y */
    public static final TripsSaveItemVM m116921y(TripsSaveItem tripsSaveItem, mt0 mt0Var) {
        return m116910n(tripsSaveItem, mt0Var);
    }
}
