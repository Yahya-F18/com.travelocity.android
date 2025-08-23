package d42;

import an0.EnumC1397c;
import an0.StepPresented;
import as.FlightsExperienceActionButtonFragment;
import as.FlightsSeatCellFragment;
import cm0.DetailsNoStepsPresented;
import cm0.EnumC8387d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hm0.EnumC32387c;
import hm0.SeatDetailsPresented;
import im0.EnumC34923c;
import im0.SeatDetailsSelected;
import iq.FlightStepperFragment;
import java.util.List;
import jm0.EnumC37202c;
import jm0.SeatMapPresented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lm0.EnumC44352c;
import lm0.SeatMutationFailurePresented;
import mm0.EnumC52578c;
import mm0.SeatmapNotAvailablePresented;
import mp.EGAnalyticsTrackingFragment;
import mp.FlightsClickStreamAnalyticsFragment;
import mp.FlightsPillFragment;
import nm0.EnumC55426c;
import nm0.SeatmapNotAvailableSelected;
import om0.EnumC57953c;
import om0.Event;
import om0.Experience;
import om0.SeatsBoundPillSelected;
import org.jetbrains.annotations.NotNull;
import p185dq.FlightClickActionFragment;
import p516pp.FlightsSeatAncillaryDetailsLoadedQuery;
import p516pp.SeatDetailsUpdateMutation;
import p517pq.JourneySummaryLoadedFragment;
import p582rp.FlightsJourneySeatMapCabinSectionsSuccessFragment;
import p582rp.FlightsTravelerTabsFragment;
import pm0.EnumC60563c;
import pm0.SeatsChooseSelected;
import qm0.EnumC62645c;
import qm0.SeatsForFeePresented;
import rm0.EnumC65722c;
import rm0.SeatsIncludedPresented;
import sm0.EnumC69343c;
import sm0.SeatsMixedInclusionsPresented;
import tm0.EnumC73653c;
import tm0.SeatsSpecialMessagePresented;
import tz2.InterfaceC74590v;
import um0.EnumC76071c;
import um0.SeatsTravellerTabSelected;
import vm0.EnumC78044c;
import vm0.SeatsUnavailablePresented;
import wm0.EnumC80053c;
import wm0.SeatsUnavailableSelected;
import xm0.EnumC83393c;
import xm0.SelectSeatDeselected;
import ym0.EnumC85716c;
import ym0.SelectSeatSelected;

/* compiled from: SeatDetailsTrackerHelper.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\n\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u000e\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0011\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00100\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0011\u0010\u000f\u001a)\u0010\u0012\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u000f\u001a)\u0010\u0013\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u000f\u001a)\u0010\u0015\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00140\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0015\u0010\u000f\u001a)\u0010\u0017\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00160\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0017\u0010\u000f\u001a)\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a)\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b!\u0010\"\u001a#\u0010#\u001a\u00020\u0006*\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b#\u0010\u001a\u001a#\u0010$\u001a\u00020\u0006*\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b$\u0010\u001e\u001a)\u0010&\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020%0\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b&\u0010\u000f\u001a)\u0010(\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020'0\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b(\u0010\u000f\u001a)\u0010*\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020)0\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b*\u0010\u000f¨\u0006+"}, m122960d2 = {"Lrp/j0$e;", "Ltz2/v;", "tracking", "", "tripType", "pageName", "", "p", "(Lrp/j0$e;Ltz2/v;Ljava/lang/String;Ljava/lang/String;)V", "Lpp/a$d;", "o", "(Lpp/a$d;Ltz2/v;Ljava/lang/String;)V", "", "Ldq/e$b;", PhoneLaunchActivity.TAG, "(Ljava/util/List;Ltz2/v;Ljava/lang/String;)V", "Las/x0$c;", "e", "m", "l", "Lmp/y5$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Las/g3$d;", "b", "egAnalytic", "j", "(Ldq/e$b;Ltz2/v;Ljava/lang/String;)V", "Lmp/s4;", "clickStreamFragment", "k", "(Lmp/s4;Ltz2/v;Ljava/lang/String;)V", "Lrp/g$d;", "egcsDisplayAnalytics", "g", "(Lrp/g$d;Ltz2/v;Ljava/lang/String;)V", "h", "i", "Liq/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpq/c1$a;", "n", "Lpp/c$c;", "d", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d42.g */
/* loaded from: classes19.dex */
public final class C21259g {
    /* renamed from: a */
    public static final void m62413a(@NotNull List<FlightsPillFragment.ActionAnalytic> list, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        for (FlightsPillFragment.ActionAnalytic actionAnalytic : list) {
            InterfaceC74590v.a.m234668b(tracking, new SeatsBoundPillSelected(new Event(actionAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, actionAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), actionAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new Experience("Product Details", "Product Details Flight " + tripType, EnumC57953c.f230448e)), null, 2, null);
        }
    }

    /* renamed from: b */
    public static final void m62414b(@NotNull List<FlightsSeatCellFragment.EgcsOnClickAnalytic> list, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        for (FlightsSeatCellFragment.EgcsOnClickAnalytic egcsOnClickAnalytic : list) {
            InterfaceC74590v.a.m234668b(tracking, new SeatsChooseSelected(new pm0.Event(egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new pm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC60563c.f240760e)), null, 2, null);
        }
    }

    /* renamed from: c */
    public static final void m62415c(@NotNull List<FlightStepperFragment.EgcsDisplayAnalytic> list, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        for (FlightStepperFragment.EgcsDisplayAnalytic egcsDisplayAnalytic : list) {
            tracking.track(new DetailsNoStepsPresented(new cm0.Event(egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new cm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC8387d.f42834e)), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }

    /* renamed from: d */
    public static final void m62416d(@NotNull List<SeatDetailsUpdateMutation.EgcsDisplayAnalytic> list, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        for (SeatDetailsUpdateMutation.EgcsDisplayAnalytic egcsDisplayAnalytic : list) {
            tracking.track(new SeatMutationFailurePresented(new lm0.Event(egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new lm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC44352c.f177925e)), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }

    /* renamed from: e */
    public static final void m62417e(@NotNull List<FlightsExperienceActionButtonFragment.EgcsOnClickAnalytic> list, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        for (FlightsExperienceActionButtonFragment.EgcsOnClickAnalytic egcsOnClickAnalytic : list) {
            tracking.track(new SeatDetailsPresented(new hm0.Event(egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new hm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC32387c.f121830e)), egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }

    /* renamed from: f */
    public static final void m62418f(@NotNull List<FlightClickActionFragment.EgcsAnalytic> list, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        for (FlightClickActionFragment.EgcsAnalytic egcsAnalytic : list) {
            tracking.track(new SeatDetailsSelected(new im0.Event(egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new im0.Experience("Product Details", "Product Details Flight " + tripType, EnumC34923c.f133098e)), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: g */
    public static final void m62419g(@NotNull FlightsJourneySeatMapCabinSectionsSuccessFragment.EgcsDisplayAnalytic egcsDisplayAnalytics, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytics, "egcsDisplayAnalytics");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        String strM165597h = egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h();
        switch (strM165597h.hashCode()) {
            case -2144977540:
                if (strM165597h.equals("seats_special_message.presented")) {
                    tracking.track(new SeatsSpecialMessagePresented(new tm0.Event(egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new tm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC73653c.f297539e)), egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getPayload());
                    break;
                }
                break;
            case -1128910261:
                if (strM165597h.equals("seats_for_fee.presented")) {
                    tracking.track(new SeatsForFeePresented(new qm0.Event(egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new qm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC62645c.f249479e)), egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getPayload());
                    break;
                }
                break;
            case 993020089:
                if (strM165597h.equals("seats_included.presented")) {
                    tracking.track(new SeatsIncludedPresented(new rm0.Event(egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new rm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC65722c.f263820e)), egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getPayload());
                    break;
                }
                break;
            case 1811049422:
                if (strM165597h.equals("seat_map.presented")) {
                    tracking.track(new SeatMapPresented(new jm0.Event(egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new jm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC37202c.f142966e)), egcsDisplayAnalytics.getFlightsClickStreamAnalyticsFragment().getPayload());
                    break;
                }
                break;
        }
    }

    /* renamed from: h */
    public static final void m62420h(@NotNull FlightClickActionFragment.EgcsAnalytic egcsAnalytic, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(egcsAnalytic, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        EGAnalyticsTrackingFragment eGAnalyticsTrackingFragment = egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment();
        tracking.track(new SeatmapNotAvailableSelected(new nm0.Event(eGAnalyticsTrackingFragment.getEventType(), eGAnalyticsTrackingFragment.getEventCategory(), eGAnalyticsTrackingFragment.getEventName(), eGAnalyticsTrackingFragment.getEventVersion(), null, 16, null), new nm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC55426c.f219489e)), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
    }

    /* renamed from: i */
    public static final void m62421i(@NotNull FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(flightsClickStreamAnalyticsFragment, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        EGAnalyticsTrackingFragment eGAnalyticsTrackingFragment = flightsClickStreamAnalyticsFragment.getEvent().getEGAnalyticsTrackingFragment();
        tracking.track(new SeatmapNotAvailablePresented(new mm0.Event(eGAnalyticsTrackingFragment.getEventType(), eGAnalyticsTrackingFragment.getEventCategory(), eGAnalyticsTrackingFragment.getEventName(), eGAnalyticsTrackingFragment.getEventVersion(), null, 16, null), new mm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC52578c.f210525e)), flightsClickStreamAnalyticsFragment.getPayload());
    }

    /* renamed from: j */
    public static final void m62422j(FlightClickActionFragment.EgcsAnalytic egcsAnalytic, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment;
        FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment2;
        FlightsClickStreamAnalyticsFragment.Event event;
        EGAnalyticsTrackingFragment eGAnalyticsTrackingFragment;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        wm0.Event event2 = new wm0.Event(null, null, null, null, null, 31, null);
        if (egcsAnalytic != null && (flightsClickStreamAnalyticsFragment2 = egcsAnalytic.getFlightsClickStreamAnalyticsFragment()) != null && (event = flightsClickStreamAnalyticsFragment2.getEvent()) != null && (eGAnalyticsTrackingFragment = event.getEGAnalyticsTrackingFragment()) != null) {
            new wm0.Event(eGAnalyticsTrackingFragment.m165598i(), eGAnalyticsTrackingFragment.m165596g(), eGAnalyticsTrackingFragment.m165597h(), eGAnalyticsTrackingFragment.m165599j(), null, 16, null);
        }
        tracking.track(new SeatsUnavailableSelected(event2, new wm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC80053c.f330708e)), (egcsAnalytic == null || (flightsClickStreamAnalyticsFragment = egcsAnalytic.getFlightsClickStreamAnalyticsFragment()) == null) ? null : flightsClickStreamAnalyticsFragment.getPayload());
    }

    /* renamed from: k */
    public static final void m62423k(FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        FlightsClickStreamAnalyticsFragment.Event event;
        EGAnalyticsTrackingFragment eGAnalyticsTrackingFragment;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        tracking.track(new SeatsUnavailablePresented((flightsClickStreamAnalyticsFragment == null || (event = flightsClickStreamAnalyticsFragment.getEvent()) == null || (eGAnalyticsTrackingFragment = event.getEGAnalyticsTrackingFragment()) == null) ? new vm0.Event(null, null, null, null, null, 31, null) : new vm0.Event(eGAnalyticsTrackingFragment.m165598i(), eGAnalyticsTrackingFragment.m165596g(), eGAnalyticsTrackingFragment.m165597h(), eGAnalyticsTrackingFragment.m165599j(), null, 16, null), new vm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC78044c.f319731e)), flightsClickStreamAnalyticsFragment != null ? flightsClickStreamAnalyticsFragment.getPayload() : null);
    }

    /* renamed from: l */
    public static final void m62424l(@NotNull List<FlightClickActionFragment.EgcsAnalytic> list, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        for (FlightClickActionFragment.EgcsAnalytic egcsAnalytic : list) {
            tracking.track(new SelectSeatDeselected(new xm0.Event(egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new xm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC83393c.f343887e)), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }

    /* renamed from: m */
    public static final void m62425m(@NotNull List<FlightClickActionFragment.EgcsAnalytic> list, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        for (FlightClickActionFragment.EgcsAnalytic egcsAnalytic : list) {
            tracking.track(new SelectSeatSelected(new ym0.Event(egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new ym0.Experience("Product Details", "Product Details Flight " + tripType, EnumC85716c.f353574e)), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }

    /* renamed from: n */
    public static final void m62426n(@NotNull List<JourneySummaryLoadedFragment.EgcsDisplayAnalytic> list, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        for (JourneySummaryLoadedFragment.EgcsDisplayAnalytic egcsDisplayAnalytic : list) {
            tracking.track(new StepPresented(new an0.Event(egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new an0.Experience("Product Details", "Product Details Flight " + tripType, EnumC1397c.f6958e)), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }

    /* renamed from: o */
    public static final void m62427o(@NotNull FlightsSeatAncillaryDetailsLoadedQuery.EgcsDisplayAnalytic egcsDisplayAnalytic, @NotNull InterfaceC74590v tracking, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytic, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        String strM165597h = egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h();
        if (Intrinsics.m123810e(strM165597h, "step.presented")) {
            tracking.track(new StepPresented(new an0.Event(egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new an0.Experience("Product Details", "Product Details Flight " + tripType, EnumC1397c.f6958e)), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
            return;
        }
        if (Intrinsics.m123810e(strM165597h, "seats_mixed_inclusions.presented")) {
            tracking.track(new SeatsMixedInclusionsPresented(new sm0.Event(egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new sm0.Experience("Product Details", "Product Details Flight " + tripType, EnumC69343c.f277864e)), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }

    /* renamed from: p */
    public static final void m62428p(@NotNull FlightsTravelerTabsFragment.Tab tab, @NotNull InterfaceC74590v tracking, @NotNull String tripType, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(tab, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        for (FlightsTravelerTabsFragment.EgcsOnClickAnalytic egcsOnClickAnalytic : tab.m206651c()) {
            tracking.track(new SeatsTravellerTabSelected(new um0.Event(egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new um0.Experience(pageName, pageName + " Flight " + tripType, EnumC76071c.f308386e)), egcsOnClickAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }
}
