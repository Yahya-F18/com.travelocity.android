package dx2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb2.TripsRoomData;
import java.util.ArrayList;
import java.util.List;
import kb2.AbstractC39099o1;
import kb2.C39124x;
import kb2.TripsSaveItemPropertiesData;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import ke.ClientSideIncludeUISPrimeAnalytics;
import ke.Date;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.mt0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.DateRange;
import s30.TripsSaveActivityAttributes;
import s30.TripsSaveItem;
import s30.TripsSaveItemProperties;
import s30.TripsSaveStayAttributes;
import s30.TripsToast;
import tz2.InterfaceC74590v;
import za2.C86989i;
import za2.DateData;
import za2.DateRangeData;

/* compiled from: ShoppingSaveTripItem.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ar\u0010\u0012\u001a\u00020\t2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2)\b\u0002\u0010\u0011\u001a#\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\t0\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0015\u001a\u00020\r*\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0001¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010%\u001a\u00020$*\u00020#H\u0001¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010*\u001a\u00020\t2\u0006\u0010'\u001a\u00020\f2\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lrc0/a$b;", "state", "Lmd0/mt0;", "lob", "", "subscriberId", "Lkotlin/Function0;", "", "onItemClicked", "Lkotlin/Function2;", "Lkb2/k2;", "Lkb2/s1;", "Lkotlin/ParameterName;", "name", "data", "onResult", "e", "(Ln0/d3;Lmd0/mt0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ls30/zj;", "m", "(Ls30/zj;Lmd0/mt0;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lkb2/s1;", "Ls30/zj$a;", "Lkb2/o1;", "j", "(Ls30/zj$a;)Lkb2/o1;", "Lke/z;", "Lza2/f;", "k", "(Lke/z;)Lza2/f;", "Ls30/mk;", "Lkb2/r1;", "l", "(Ls30/mk;)Lkb2/r1;", "Ls30/mk$a;", "Lke/m4;", "n", "(Ls30/mk$a;)Lke/m4;", "viewData", "Ltz2/v;", "tracking", "o", "(Lkb2/k2;Ltz2/v;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dx2.h */
/* loaded from: classes2.dex */
public final class C23659h {
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69576e(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<rc0.SharedUIAndroid_ShoppingSaveTripItemQuery.Data>> r16, @org.jetbrains.annotations.NotNull final md0.mt0 r17, java.lang.String r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function2<? super kb2.TripsViewData, ? super kb2.TripsSaveItemVM, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dx2.C23659h.m69576e(n0.d3, md0.mt0, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m69577f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m69578g(TripsViewData tripsViewData, TripsSaveItemVM tripsSaveItemVM) {
        Intrinsics.checkNotNullParameter(tripsViewData, "<unused var>");
        Intrinsics.checkNotNullParameter(tripsSaveItemVM, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m69579h(InterfaceC74590v interfaceC74590v, Function2 function2, TripsSaveItemVM tripsSaveItemVM, TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m69586o(it, interfaceC74590v);
        function2.invoke(it, tripsSaveItemVM);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m69580i(InterfaceC53426d3 interfaceC53426d3, mt0 mt0Var, String str, Function0 function0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m69576e(interfaceC53426d3, mt0Var, str, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final AbstractC39099o1 m69581j(@NotNull TripsSaveItem.Attributes attributes) {
        TripsSaveActivityAttributes tripsSaveActivityAttributes;
        DateRange dateRange;
        Date date;
        Date date2;
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        DateRangeData dateRangeDataM272995a = null;
        ArrayList arrayList = null;
        dateRangeDataM272995a = null;
        if (attributes.getTripsSaveStayAttributes() == null) {
            if (attributes.getTripsSaveActivityAttributes() == null || (tripsSaveActivityAttributes = attributes.getTripsSaveActivityAttributes()) == null) {
                return null;
            }
            TripsSaveActivityAttributes.DateRange dateRange2 = tripsSaveActivityAttributes.getDateRange();
            if (dateRange2 != null && (dateRange = dateRange2.getDateRange()) != null) {
                dateRangeDataM272995a = C86989i.m272995a(dateRange);
            }
            return new AbstractC39099o1.ActivityAttributes(dateRangeDataM272995a, tripsSaveActivityAttributes.getRegionId());
        }
        TripsSaveStayAttributes tripsSaveStayAttributes = attributes.getTripsSaveStayAttributes();
        if (tripsSaveStayAttributes == null) {
            return null;
        }
        TripsSaveStayAttributes.CheckInDate checkInDate = tripsSaveStayAttributes.getCheckInDate();
        DateData dateDataM69582k = (checkInDate == null || (date2 = checkInDate.getDate()) == null) ? null : m69582k(date2);
        TripsSaveStayAttributes.CheckoutDate checkoutDate = tripsSaveStayAttributes.getCheckoutDate();
        DateData dateDataM69582k2 = (checkoutDate == null || (date = checkoutDate.getDate()) == null) ? null : m69582k(date);
        String regionId = tripsSaveStayAttributes.getRegionId();
        List<TripsSaveStayAttributes.RoomConfiguration> listM211860d = tripsSaveStayAttributes.m211860d();
        if (listM211860d != null) {
            List<TripsSaveStayAttributes.RoomConfiguration> list = listM211860d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (TripsSaveStayAttributes.RoomConfiguration roomConfiguration : list) {
                arrayList.add(new TripsRoomData(roomConfiguration.getPropertyRoom().m211877a(), roomConfiguration.getPropertyRoom().getNumberOfAdults()));
            }
        }
        return new AbstractC39099o1.StayAttributes(dateDataM69582k, dateDataM69582k2, regionId, arrayList);
    }

    @NotNull
    /* renamed from: k */
    public static final DateData m69582k(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return new DateData(date.getDay(), date.getMonth(), date.getYear());
    }

    @NotNull
    /* renamed from: l */
    public static final TripsSaveItemPropertiesData m69583l(@NotNull TripsSaveItemProperties tripsSaveItemProperties) {
        Intrinsics.checkNotNullParameter(tripsSaveItemProperties, "<this>");
        String accessibility = tripsSaveItemProperties.getAccessibility();
        TripsSaveItemProperties.Analytics analytics = tripsSaveItemProperties.getAnalytics();
        return new TripsSaveItemPropertiesData(accessibility, analytics != null ? m69585n(analytics) : null);
    }

    @NotNull
    /* renamed from: m */
    public static final TripsSaveItemVM m69584m(@NotNull TripsSaveItem tripsSaveItem, @NotNull mt0 lob, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripsSaveItem, "<this>");
        Intrinsics.checkNotNullParameter(lob, "lob");
        interfaceC3048a.mo12271u(451772765);
        String str2 = (i15 & 2) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(451772765, i14, -1, "com.eg.shareduicomponents.trips.tripsSaveItem.toTripsSaveItemVM (ShoppingSaveTripItem.kt:66)");
        }
        TripsSaveItem.Attributes attributes = tripsSaveItem.getAttributes();
        AbstractC39099o1 abstractC39099o1M69581j = attributes != null ? m69581j(attributes) : null;
        interfaceC3048a.mo12271u(-555973963);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.valueOf(tripsSaveItem.getInitialChecked()), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        TripsSaveItemVM tripsSaveItemVM = new TripsSaveItemVM(abstractC39099o1M69581j, (InterfaceC53449i1) objMo12199O, tripsSaveItem.getItemId(), m69583l(tripsSaveItem.getRemove().getTripsSaveItemProperties()), m69583l(tripsSaveItem.getSave().getTripsSaveItemProperties()), C39124x.m116886a(tripsSaveItem.getSource()), null, lob, str2, null, null, null, 2624, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return tripsSaveItemVM;
    }

    @NotNull
    /* renamed from: n */
    public static final UisPrimeClientSideAnalytics m69585n(@NotNull TripsSaveItemProperties.Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c = analytics.getUisPrimeClientSideAnalytics().m120756c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM120756c, 10));
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : listM120756c) {
            arrayList.add(new UisPrimeClientSideAnalytics.UisPrimeMessage(uisPrimeMessage.getMessageContent(), uisPrimeMessage.getSchemaName()));
        }
        return new UisPrimeClientSideAnalytics(analytics.getUisPrimeClientSideAnalytics().getLinkName(), analytics.getUisPrimeClientSideAnalytics().getReferrerId(), arrayList);
    }

    /* renamed from: o */
    public static final void m69586o(@NotNull TripsViewData viewData, @NotNull InterfaceC74590v tracking) {
        TripsToast.ImpressionTracking impressionTracking;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics;
        ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics;
        Intrinsics.checkNotNullParameter(viewData, "viewData");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        TripsToast toast = viewData.getToast();
        if (toast == null || (impressionTracking = toast.getImpressionTracking()) == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null || (uisPrimeAnalytics = clientSideImpressionAnalytics.getUisPrimeAnalytics()) == null || (clientSideIncludeUISPrimeAnalytics = uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics()) == null) {
            return;
        }
        String referrerId = clientSideIncludeUISPrimeAnalytics.getReferrerId();
        String linkName = clientSideIncludeUISPrimeAnalytics.getLinkName();
        vr0 eventType = clientSideIncludeUISPrimeAnalytics.getEventType();
        InterfaceC74590v.a.m234672f(tracking, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
    }
}
