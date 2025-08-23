package hm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.BookingChangeFlightInput;
import md0.BookingServicingChangeSelectionInput;
import md0.DateInput;
import md0.FlightSearchCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.ud1;
import ml1.C52494l;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import re.BookingChangeFlightInputType;
import re.BookingServicingClientActionFragment;
import re.FlightSearchCriteriaInputType;
import re.FlightsJourneyCriteriaInputType;
import re.PrimaryFlightCriteriaInputType;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: BookingServicingExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a1\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\r0\u00002\u0006\u0010\u0011\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a=\u0010\u001d\u001a\u00020\u0017*\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00170\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010 \u001a\u00020\u0015*\u00020\u001fH\u0000¢\u0006\u0004\b \u0010!\u001a\u0013\u0010$\u001a\u00020#*\u00020\"H\u0000¢\u0006\u0004\b$\u0010%\u001a1\u0010+\u001a\u00020**\u00020&2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0000H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010.\u001a\u00020\u0001*\u00020-H\u0000¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"", "Lmd0/j51;", "Lmd0/ud1;", "j", "(Ljava/util/List;)Lmd0/ud1;", "Ljava/time/LocalDate;", "Lmd0/fc0;", "g", "(Ljava/time/LocalDate;)Lmd0/fc0;", "", "Lmd0/t11;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/t11;", "Lml1/l;", "Lmd0/np;", "e", "(Lml1/l;)Lmd0/np;", "departJourney", "returnJourney", "i", "(Ljava/util/List;Lmd0/j51;Lmd0/j51;)Ljava/util/List;", "Lre/g3;", "Lkotlin/Function0;", "", "refreshAction", "Lkotlin/Function1;", "otherActionHandler", "Ltz2/v;", "tracking", "b", "(Lre/g3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ltz2/v;)V", "Lke/s3;", PhoneLaunchActivity.TAG, "(Lke/s3;)Lre/g3;", "Lre/mv;", "Lre/bb0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/mv;)Lre/bb0;", "Lre/y;", "Lmd0/uy0;", "updatedCriteria", "changes", "Lmd0/nn;", "d", "(Lre/y;Lmd0/uy0;Ljava/util/List;)Lmd0/nn;", "Lre/bb0$a;", "h", "(Lre/bb0$a;)Lmd0/j51;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hm1.a */
/* loaded from: classes18.dex */
public final class C32389a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
    
        if (r1.equals("premium_coach") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0029, code lost:
    
        return md0.t11.f201228k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r1.equals("premium_economy") == false) goto L23;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final md0.t11 m95907a(java.lang.String r1) {
        /*
            if (r1 == 0) goto L36
            int r0 = r1.hashCode()
            switch(r0) {
                case -1146830912: goto L2a;
                case -4990798: goto L1e;
                case 97440432: goto L13;
                case 943535190: goto La;
                default: goto L9;
            }
        L9:
            goto L36
        La:
            java.lang.String r0 = "premium_economy"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L27
            goto L36
        L13:
            java.lang.String r0 = "first"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L36
            md0.t11 r1 = md0.t11.f201227j
            return r1
        L1e:
            java.lang.String r0 = "premium_coach"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L27
            goto L36
        L27:
            md0.t11 r1 = md0.t11.f201228k
            return r1
        L2a:
            java.lang.String r0 = "business"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L33
            goto L36
        L33:
            md0.t11 r1 = md0.t11.f201225h
            return r1
        L36:
            md0.t11 r1 = md0.t11.f201226i
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: hm1.C32389a.m95907a(java.lang.String):md0.t11");
    }

    /* renamed from: b */
    public static final void m95908b(@NotNull BookingServicingClientActionFragment bookingServicingClientActionFragment, @NotNull Function0<Unit> refreshAction, @NotNull Function1<? super BookingServicingClientActionFragment, Unit> otherActionHandler, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(bookingServicingClientActionFragment, "<this>");
        Intrinsics.checkNotNullParameter(refreshAction, "refreshAction");
        Intrinsics.checkNotNullParameter(otherActionHandler, "otherActionHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (bookingServicingClientActionFragment.getOnBookingServicingRefetch() == null) {
            otherActionHandler.invoke(bookingServicingClientActionFragment);
            return;
        }
        Iterator<T> it = bookingServicingClientActionFragment.m200379b().iterator();
        while (it.hasNext()) {
            C68042r.m213549l(tracking, ((BookingServicingClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
        }
        refreshAction.invoke();
    }

    @NotNull
    /* renamed from: c */
    public static final PrimaryFlightCriteriaInputType m95909c(@NotNull FlightSearchCriteriaInputType flightSearchCriteriaInputType) {
        Intrinsics.checkNotNullParameter(flightSearchCriteriaInputType, "<this>");
        return flightSearchCriteriaInputType.getPrimary().getPrimaryFlightCriteriaInputType();
    }

    @NotNull
    /* renamed from: d */
    public static final BookingChangeFlightInput m95910d(@NotNull BookingChangeFlightInputType bookingChangeFlightInputType, FlightSearchCriteriaInput flightSearchCriteriaInput, List<BookingServicingChangeSelectionInput> list) {
        Intrinsics.checkNotNullParameter(bookingChangeFlightInputType, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(bookingChangeFlightInputType.getAirRecordLocator());
        String tripId = bookingChangeFlightInputType.getTripId();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(bookingChangeFlightInputType.getTripViewId());
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(bookingChangeFlightInputType.getTripItemId());
        return new BookingChangeFlightInput(abstractC46506w0M146519c, null, null, companion.m146519c(flightSearchCriteriaInput), null, companion.m146519c(list), tripId, abstractC46506w0M146519c3, abstractC46506w0M146519c2, 22, null);
    }

    @NotNull
    /* renamed from: e */
    public static final BookingServicingChangeSelectionInput m95911e(@NotNull C52494l c52494l) {
        Intrinsics.checkNotNullParameter(c52494l, "<this>");
        String name = c52494l.getName();
        if (name == null) {
            name = "";
        }
        String value = c52494l.getValue();
        return new BookingServicingChangeSelectionInput(name, value != null ? value : "");
    }

    @NotNull
    /* renamed from: f */
    public static final BookingServicingClientActionFragment m95912f(@NotNull UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "<this>");
        return new BookingServicingClientActionFragment("BookingServicingResourceLinkAction", uiLinkAction.getAccessibility(), C41062e.m123518e(new BookingServicingClientActionFragment.AnalyticsList(uiLinkAction.getAnalytics().get__typename(), uiLinkAction.getAnalytics().getClientSideAnalytics())), null, null, null, null, new BookingServicingClientActionFragment.OnBookingServicingResourceLinkAction("BookingServicingResourceLinkAction", new BookingServicingClientActionFragment.Resource(uiLinkAction.getResource().get__typename(), uiLinkAction.getResource().getUri())), null, null);
    }

    @NotNull
    /* renamed from: g */
    public static final DateInput m95913g(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        int year = localDate.getYear();
        return new DateInput(localDate.getDayOfMonth(), localDate.getMonthValue(), year);
    }

    @NotNull
    /* renamed from: h */
    public static final FlightsJourneyCriteriaInput m95914h(@NotNull PrimaryFlightCriteriaInputType.JourneyCriteria journeyCriteria) {
        Intrinsics.checkNotNullParameter(journeyCriteria, "<this>");
        FlightsJourneyCriteriaInputType.DepartureDate departureDate = journeyCriteria.getFlightsJourneyCriteriaInputType().getDepartureDate();
        return new FlightsJourneyCriteriaInput(null, new DateInput(departureDate.getDay(), departureDate.getMonth(), departureDate.getYear()), journeyCriteria.getFlightsJourneyCriteriaInputType().getDestination(), null, null, journeyCriteria.getFlightsJourneyCriteriaInputType().getOrigin(), null, 89, null);
    }

    @NotNull
    /* renamed from: i */
    public static final List<FlightsJourneyCriteriaInput> m95915i(@NotNull List<C52494l> list, @NotNull FlightsJourneyCriteriaInput departJourney, FlightsJourneyCriteriaInput flightsJourneyCriteriaInput) {
        String value;
        List listS0;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(departJourney, "departJourney");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C52494l) obj).getState() == EnumC78664a.On) {
                arrayList.add(obj);
            }
        }
        List listS02 = null;
        str = null;
        String str = null;
        listS02 = null;
        if (arrayList.size() == 1) {
            if (flightsJourneyCriteriaInput == null) {
                return C41062e.m123518e(departJourney);
            }
            String value2 = ((C52494l) arrayList.get(0)).getValue();
            if (value2 != null && (listS0 = StringsKt.m130298S0(value2, new char[]{'/'}, false, 0, 6, null)) != null) {
                str = (String) CollectionsKt.m123365x0(listS0, 2);
            }
            return Intrinsics.m123810e(str, "0") ? C41062e.m123518e(departJourney) : C41062e.m123518e(flightsJourneyCriteriaInput);
        }
        if (arrayList.size() != 2) {
            return C41063f.m123532s(departJourney, flightsJourneyCriteriaInput);
        }
        C52494l c52494l = (C52494l) CollectionsKt.m123365x0(arrayList, 0);
        if (c52494l != null && (value = c52494l.getValue()) != null) {
            listS02 = StringsKt.m130298S0(value, new char[]{'/'}, false, 0, 6, null);
        }
        return (listS02 == null || listS02.size() <= 1 || !Intrinsics.m123810e(listS02.get(2), "0")) ? C41063f.m123532s(flightsJourneyCriteriaInput, departJourney) : C41063f.m123532s(departJourney, flightsJourneyCriteriaInput);
    }

    @NotNull
    /* renamed from: j */
    public static final ud1 m95916j(@NotNull List<FlightsJourneyCriteriaInput> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() == 1) {
            return list.get(0).m151980a().m146515a() == null ? ud1.f202150h : ud1.f202151i;
        }
        if (list.size() != 2) {
            return list.size() > 2 ? ud1.f202149g : ud1.f202152j;
        }
        String origin = list.get(0).getOrigin();
        return (Intrinsics.m123810e(list.get(1).getOrigin(), list.get(0).getDestination()) && Intrinsics.m123810e(list.get(1).getDestination(), origin)) ? ud1.f202151i : ud1.f202149g;
    }
}
