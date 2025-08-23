package mk2;

import c52.FlightDetailsLinkData;
import c52.FlightDetailsSheetData;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import ge.EgdsFullScreenDialog;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsTextWrapper;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.h31;
import md0.uh1;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p415lq.ChangeFlightDialog;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p415lq.FlightsJourneyAmenities;
import p415lq.FlightsJourneyDetails;
import p415lq.FlightsJourneyDetailsInformation;
import p415lq.FlightsJourneyDetailsSection;
import p415lq.FlightsMessageAndAccessibility;
import p415lq.UIGraphicFragment;
import p714wr.FareDetailsFragment;
import p714wr.FareJourneySummaryFragment;
import p714wr.FlightDetailsDialogFragment;
import p714wr.FlightDetailsTriggerDialogOrSheetActionFragment;
import p714wr.FlightsExperienceActionLinkFragment;
import p714wr.FlightsExperienceDialogTriggerFragment;
import re.FlightsJourneyDetailsFragment;
import re.FlightsJourneyHeadersFragment;
import re.FlightsJourneyHighlightsFragment;
import re.FlightsJourneySummaryInfoFragment;
import re.FlightsStandardFareSelectedJourneyDetailsFragment;

/* compiled from: FlightsCardDataExt.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\"*\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010)\u001a\u00020(*\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u0004\u0018\u00010+*\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020/*\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u0013\u00104\u001a\u000203*\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\b\u0012\u0004\u0012\u0002070\"*\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\"*\u00020:H\u0002¢\u0006\u0004\b<\u0010=¨\u0006>"}, m122960d2 = {"Lmk2/e;", "", "<init>", "()V", "Lwb/i0$b;", "data", "", "isOutboundFlight", "Lmk2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwb/i0$b;Z)Lmk2/d;", "Lre/nw;", "Lmk2/i;", "n", "(Lre/nw;)Lmk2/i;", "Lre/sw;", "Lmk2/c;", "i", "(Lre/sw;)Lmk2/c;", "Lre/tv$d;", "Lmk2/b;", "g", "(Lre/tv$d;Z)Lmk2/b;", "Lc52/b;", "h", "(Lre/tv$d;Z)Lc52/b;", "Lwr/f7;", "Lc52/a;", PhoneLaunchActivity.TAG, "(Lwr/f7;)Lc52/a;", "Lre/sw$e;", "Llq/f;", "b", "(Lre/sw$e;)Llq/f;", "", "Lre/sw$a;", "Llq/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Lre/sw$f;", "Llq/f$b;", "d", "(Lre/sw$f;)Llq/f$b;", "Lre/bw;", "l", "(Lre/bw;)Lre/bw;", "Llq/q2;", "Lke/l;", "e", "(Llq/q2;)Lke/l;", "Lre/tv;", "Lmk2/g;", "m", "(Lre/tv;)Lmk2/g;", "Llq/r8;", "Lmk2/h;", "j", "(Llq/r8;)Ljava/util/List;", "Llq/r8$e;", "Llq/l9$d;", "k", "(Llq/r8$e;)Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mk2.e */
/* loaded from: classes2.dex */
public final class C52403e {

    /* renamed from: a */
    @NotNull
    public static final C52403e f209837a = new C52403e();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final mk2.FlightsCardData m164822a(@org.jetbrains.annotations.NotNull p699wb.FlightsProductCardQuery.Data r4, boolean r5) {
        /*
            r3 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 0
            if (r5 == 0) goto L1b
            wb.i0$c r4 = r4.getFlightsDetail()
            java.util.List r4 = r4.m248613a()
            if (r4 == 0) goto L19
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r4)
            wb.i0$d r4 = (p699wb.FlightsProductCardQuery.FlightsSelectedJourneyDetail) r4
            goto L2b
        L19:
            r4 = r0
            goto L2b
        L1b:
            wb.i0$c r4 = r4.getFlightsDetail()
            java.util.List r4 = r4.m248613a()
            if (r4 == 0) goto L19
            java.lang.Object r4 = kotlin.collections.CollectionsKt.m123306I0(r4)
            wb.i0$d r4 = (p699wb.FlightsProductCardQuery.FlightsSelectedJourneyDetail) r4
        L2b:
            if (r4 == 0) goto L32
            re.nw r1 = r4.getFlightsJourneySummaryInfoFragment()
            goto L33
        L32:
            r1 = r0
        L33:
            if (r4 == 0) goto L3a
            re.tv r4 = r4.getFlightsJourneyDetailsFragment()
            goto L3b
        L3a:
            r4 = r0
        L3b:
            if (r4 == 0) goto L4e
            re.tv$e r2 = r4.getFlightsJourneyInformation()
            if (r2 == 0) goto L4e
            re.tv$d r2 = r2.getFlightJourneyDetails()
            if (r2 == 0) goto L4e
            mk2.b r5 = r3.m164828g(r2, r5)
            goto L4f
        L4e:
            r5 = r0
        L4f:
            if (r1 == 0) goto L60
            if (r4 == 0) goto L60
            mk2.d r0 = new mk2.d
            mk2.i r1 = r3.m164835n(r1)
            mk2.g r3 = r3.m164834m(r4)
            r0.<init>(r1, r3, r5)
        L60:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: mk2.C52403e.m164822a(wb.i0$b, boolean):mk2.d");
    }

    /* renamed from: b */
    public final ChangeFlightDialog m164823b(FlightsStandardFareSelectedJourneyDetailsFragment.ChangeFlightDialog changeFlightDialog) {
        String message = changeFlightDialog.getMessage();
        h31 h31Var = h31.f192088h;
        FlightsStandardFareSelectedJourneyDetailsFragment.DisplayedAnalytics displayedAnalytics = changeFlightDialog.getDisplayedAnalytics();
        return new ChangeFlightDialog("", "", message, h31Var, displayedAnalytics != null ? m164825d(displayedAnalytics) : null, m164824c(changeFlightDialog.m202917a()));
    }

    /* renamed from: c */
    public final List<ChangeFlightDialog.Action> m164824c(List<FlightsStandardFareSelectedJourneyDetailsFragment.Action> list) {
        ArrayList arrayList = new ArrayList();
        for (FlightsStandardFareSelectedJourneyDetailsFragment.Action action : list) {
            arrayList.add(new ChangeFlightDialog.Action(action.get__typename(), action.getFlightsAction()));
        }
        return arrayList;
    }

    /* renamed from: d */
    public final ChangeFlightDialog.DisplayedAnalytics m164825d(FlightsStandardFareSelectedJourneyDetailsFragment.DisplayedAnalytics displayedAnalytics) {
        return new ChangeFlightDialog.DisplayedAnalytics(displayedAnalytics.get__typename(), displayedAnalytics.getFlightsAnalytics());
    }

    /* renamed from: e */
    public final ClientSideAnalytics m164826e(FlightsAnalytics flightsAnalytics) {
        return new ClientSideAnalytics(String.valueOf(flightsAnalytics != null ? flightsAnalytics.getLinkName() : null), String.valueOf(flightsAnalytics != null ? flightsAnalytics.getReferrerId() : null), vr0.f205000g);
    }

    /* renamed from: f */
    public final FlightDetailsLinkData m164827f(FlightsExperienceActionLinkFragment flightsExperienceActionLinkFragment) {
        String primary;
        List<FlightDetailsTriggerDialogOrSheetActionFragment.AnalyticsList> listM254786a;
        FlightDetailsTriggerDialogOrSheetActionFragment.AnalyticsList analyticsList;
        ClientSideAnalytics clientSideAnalytics = null;
        if (flightsExperienceActionLinkFragment == null || (primary = flightsExperienceActionLinkFragment.getPrimary()) == null) {
            return null;
        }
        FlightDetailsTriggerDialogOrSheetActionFragment flightDetailsTriggerDialogOrSheetActionFragment = flightsExperienceActionLinkFragment.getClientAction().getFlightDetailsTriggerDialogOrSheetActionFragment();
        if (flightDetailsTriggerDialogOrSheetActionFragment != null && (listM254786a = flightDetailsTriggerDialogOrSheetActionFragment.m254786a()) != null && (analyticsList = (FlightDetailsTriggerDialogOrSheetActionFragment.AnalyticsList) CollectionsKt.firstOrNull(listM254786a)) != null) {
            clientSideAnalytics = analyticsList.getClientSideAnalytics();
        }
        return new FlightDetailsLinkData(primary, clientSideAnalytics);
    }

    /* renamed from: g */
    public final FlightDetailsSectionData m164828g(FlightsJourneyDetailsFragment.FlightJourneyDetails flightJourneyDetails, boolean z14) {
        FlightsJourneyDetailsFragment.Trigger trigger;
        FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment;
        FlightsExperienceDialogTriggerFragment.Trigger trigger2;
        FlightDetailsLinkData flightDetailsLinkDataM164827f = m164827f((flightJourneyDetails == null || (trigger = flightJourneyDetails.getTrigger()) == null || (flightsExperienceDialogTriggerFragment = trigger.getFlightsExperienceDialogTriggerFragment()) == null || (trigger2 = flightsExperienceDialogTriggerFragment.getTrigger()) == null) ? null : trigger2.getFlightsExperienceActionLinkFragment());
        if (flightDetailsLinkDataM164827f != null) {
            return new FlightDetailsSectionData(flightDetailsLinkDataM164827f, f209837a.m164829h(flightJourneyDetails, z14));
        }
        return null;
    }

    /* renamed from: h */
    public final FlightDetailsSheetData m164829h(FlightsJourneyDetailsFragment.FlightJourneyDetails flightJourneyDetails, boolean z14) {
        FlightsJourneyDetailsFragment.Trigger trigger;
        FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment;
        FlightsJourneyDetailsFragment.Dialog dialog;
        FlightDetailsDialogFragment flightDetailsDialogFragment;
        FlightDetailsDialogFragment.Dialog dialog2;
        EgdsFullScreenDialog egdsFullScreenDialog = (flightJourneyDetails == null || (dialog = flightJourneyDetails.getDialog()) == null || (flightDetailsDialogFragment = dialog.getFlightDetailsDialogFragment()) == null || (dialog2 = flightDetailsDialogFragment.getDialog()) == null) ? null : dialog2.getEgdsFullScreenDialog();
        String dynamicDialogId = (flightJourneyDetails == null || (trigger = flightJourneyDetails.getTrigger()) == null || (flightsExperienceDialogTriggerFragment = trigger.getFlightsExperienceDialogTriggerFragment()) == null) ? null : flightsExperienceDialogTriggerFragment.getDynamicDialogId();
        if (egdsFullScreenDialog == null) {
            return null;
        }
        int i14 = !z14 ? 1 : 0;
        String title = egdsFullScreenDialog.getToolbar().getEgdsDialogToolbar().getTitle();
        String closeText = egdsFullScreenDialog.getToolbar().getEgdsDialogToolbar().getCloseText();
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics = egdsFullScreenDialog.getCloseAnalytics();
        return new FlightDetailsSheetData(i14, new Toolbar(title, closeText, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null), dynamicDialogId);
    }

    /* renamed from: i */
    public final FlightFooterButtonsSection m164830i(FlightsStandardFareSelectedJourneyDetailsFragment flightsStandardFareSelectedJourneyDetailsFragment) {
        FlightsAction flightsAction = flightsStandardFareSelectedJourneyDetailsFragment.getChangeFlight().getFlightsAction();
        FlightsStandardFareSelectedJourneyDetailsFragment.ChangeFlightDialog changeFlightDialog = flightsStandardFareSelectedJourneyDetailsFragment.getChangeFlightDialog();
        ChangeFlightDialog changeFlightDialogM164823b = changeFlightDialog != null ? m164823b(changeFlightDialog) : null;
        FlightsStandardFareSelectedJourneyDetailsFragment.ChangeFare changeFare = flightsStandardFareSelectedJourneyDetailsFragment.getChangeFare();
        return new FlightFooterButtonsSection(flightsAction, changeFlightDialogM164823b, changeFare != null ? changeFare.getFlightsAction() : null);
    }

    /* renamed from: j */
    public final List<FlightsJourneyDetailsInfo> m164831j(FlightsJourneyDetails flightsJourneyDetails) {
        ArrayList arrayList;
        FlightsJourneyAmenities flightsJourneyAmenities;
        List<FlightsJourneyAmenities.Amenity> listM141054b;
        List<FlightsJourneyDetails.JourneyPart> listM141582a = flightsJourneyDetails.m141582a();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM141582a, 10));
        for (FlightsJourneyDetails.JourneyPart journeyPart : listM141582a) {
            FlightsJourneyDetails.JourneyAmenities journeyAmenities = journeyPart.getFlightsConnectionInformation().getFlightsConnection().getJourneyAmenities();
            if (journeyAmenities == null || (flightsJourneyAmenities = journeyAmenities.getFlightsJourneyAmenities()) == null || (listM141054b = flightsJourneyAmenities.m141054b()) == null) {
                arrayList = null;
            } else {
                List<FlightsJourneyAmenities.Amenity> list = listM141054b;
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                for (FlightsJourneyAmenities.Amenity amenity : list) {
                    arrayList3.add(new FlightsJourneyDetailsSection.Amenity("", new EgdsGraphicText("", new EgdsGraphicText.Graphic("", new UIGraphicFragment("", new UIGraphicFragment.OnIcon("", new Icon(amenity.getFlightsIconAndLabel().getIcon().getIcon().getId(), amenity.getFlightsIconAndLabel().getIcon().getIcon().getDescription(), amenity.getFlightsIconAndLabel().getIcon().getIcon().getSize(), amenity.getFlightsIconAndLabel().getIcon().getIcon().getToken(), null, null, null)), null, null)), C41063f.m123527n())));
                }
                arrayList = arrayList3;
            }
            FlightsJourneyDetails.ConnectionAdditionalInformation connectionAdditionalInformation = journeyPart.getConnectionAdditionalInformation();
            String durationAndStop = connectionAdditionalInformation != null ? connectionAdditionalInformation.getDurationAndStop() : null;
            List<FlightsJourneyDetailsSection.Detail> listM164832k = f209837a.m164832k(journeyPart.getFlightsConnectionInformation().getFlightsConnection());
            String id4 = journeyPart.getFlightsConnectionInformation().getFlightsConnection().getConnectionArrival().getIcon().getId();
            uh1 uh1Var = uh1.SMALL;
            arrayList2.add(new FlightsJourneyDetailsInfo(arrayList, new FlightsCoordinateInformation(new Icon(id4, "", uh1Var, journeyPart.getFlightsConnectionInformation().getFlightsConnection().getConnectionArrival().getIcon().getId(), null, null, null), journeyPart.getFlightsConnectionInformation().getFlightsConnection().getConnectionArrival().getSubtitle(), null, new FlightsMessageAndAccessibility(journeyPart.getFlightsConnectionInformation().getFlightsConnection().getConnectionArrival().getTitleAndAccessibilityMessage().getText(), journeyPart.getFlightsConnectionInformation().getFlightsConnection().getConnectionArrival().getTitleAndAccessibilityMessage().getAccessibilityMessage())), new FlightsCoordinateInformation(new Icon(journeyPart.getFlightsConnectionInformation().getFlightsConnection().getConnectionDeparture().getIcon().getId(), "", uh1Var, journeyPart.getFlightsConnectionInformation().getFlightsConnection().getConnectionDeparture().getIcon().getId(), null, null, null), journeyPart.getFlightsConnectionInformation().getFlightsConnection().getConnectionDeparture().getSubtitle(), null, new FlightsMessageAndAccessibility(journeyPart.getFlightsConnectionInformation().getFlightsConnection().getConnectionDeparture().getTitleAndAccessibilityMessage().getText(), journeyPart.getFlightsConnectionInformation().getFlightsConnection().getConnectionDeparture().getTitleAndAccessibilityMessage().getAccessibilityMessage())), listM164832k, durationAndStop));
        }
        return arrayList2;
    }

    /* renamed from: k */
    public final List<FlightsJourneyDetailsSection.Detail> m164832k(FlightsJourneyDetails.FlightsConnection flightsConnection) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FlightsJourneyDetailsSection.Detail("", new EgdsTextWrapper("EGDSSpannableText", null, null, null, null, null, null, null, new EgdsSpannableText(C41062e.m123518e(new EgdsSpannableText.Content("", null, null, new EgdsPlainText(flightsConnection.getDuration(), null), null, null, null, null, null)), C41063f.m123527n(), flightsConnection.getDuration()), null)));
        arrayList.add(new FlightsJourneyDetailsSection.Detail("", new EgdsTextWrapper("EGDSSpannableText", null, null, null, null, null, null, null, new EgdsSpannableText(C41062e.m123518e(new EgdsSpannableText.Content("", null, null, new EgdsPlainText(flightsConnection.getAirlineInfo(), null), null, null, null, null, null)), C41063f.m123527n(), flightsConnection.getAirlineInfo()), null)));
        arrayList.add(new FlightsJourneyDetailsSection.Detail("", new EgdsTextWrapper("EGDSSpannableText", null, null, null, null, null, null, null, new EgdsSpannableText(C41062e.m123518e(new EgdsSpannableText.Content("", null, null, new EgdsPlainText(flightsConnection.getCabinClassAndBookingCode(), null), null, null, null, null, null)), C41063f.m123527n(), flightsConnection.getCabinClassAndBookingCode()), null)));
        return arrayList;
    }

    /* renamed from: l */
    public final FlightsJourneyHeadersFragment m164833l(FlightsJourneyHeadersFragment flightsJourneyHeadersFragment) {
        if (flightsJourneyHeadersFragment == null) {
            return null;
        }
        String flightsJourneySubheading = flightsJourneyHeadersFragment.getFlightsJourneySubheading();
        FlightsJourneyHeadersFragment.FlightsJourneySubheadingMark flightsJourneySubheadingMark = flightsJourneyHeadersFragment.getFlightsJourneySubheadingMark();
        return new FlightsJourneyHeadersFragment(flightsJourneySubheading, flightsJourneyHeadersFragment.getHeading(), flightsJourneySubheadingMark, flightsJourneyHeadersFragment.getJourneyTimeAndStopsSubheading(), flightsJourneyHeadersFragment.getJourneyDurationAndStopsSubheading());
    }

    /* renamed from: m */
    public final FlightsJourneyDetailsData m164834m(FlightsJourneyDetailsFragment flightsJourneyDetailsFragment) {
        FlightDetailsSection flightDetailsSection;
        FareJourneySummaryFragment.DetailsAndFares detailsAndFares;
        FareJourneySummaryFragment.AdditionalDetails additionalDetails;
        FlightsJourneyDetailsFragment.Details details;
        List<FlightsJourneyDetailsInfo> listM123527n;
        FareDetailsFragment.FareSummary fareSummary = flightsJourneyDetailsFragment.getFareDetails().getFareDetailsFragment().getFareSummary();
        FareJourneySummaryFragment fareJourneySummaryFragment = fareSummary != null ? fareSummary.getFareJourneySummaryFragment() : null;
        FareDetailsFragment.DefaultBaggageInformation defaultBaggageInformation = flightsJourneyDetailsFragment.getFareDetails().getFareDetailsFragment().getDefaultBaggageInformation();
        FareDetailsFragment.ChangeAndCancellationFees changeAndCancellationFees = flightsJourneyDetailsFragment.getFareDetails().getFareDetailsFragment().getChangeAndCancellationFees();
        FlightsJourneyDetailsFragment.FlightsJourneyInformation flightsJourneyInformation = flightsJourneyDetailsFragment.getFlightsJourneyInformation();
        if (flightsJourneyInformation == null || (details = flightsJourneyInformation.getDetails()) == null) {
            flightDetailsSection = null;
        } else {
            C52403e c52403e = f209837a;
            FlightsJourneyDetailsInformation.Expando expando = new FlightsJourneyDetailsInformation.Expando(new FlightsJourneyDetailsInformation.CollapseAnalytics("", c52403e.m164826e(details.getFlightsToggle().getCollapseActionable().getAnalytics().getFlightsAnalytics())), details.getFlightsToggle().getExpandActionable().getAction().toString(), false, new FlightsJourneyDetailsInformation.ExpandAnalytics("", c52403e.m164826e(details.getFlightsToggle().getExpandActionable().getAnalytics().getFlightsAnalytics())), details.getFlightsToggle().getCollapseActionable().getAction().toString(), "");
            FlightsJourneyDetails flightsJourneyDetails = flightsJourneyDetailsFragment.getFlightsJourneyInformation().getFlightJourneyDetails().getFlightsJourneyDetails();
            if (flightsJourneyDetails == null || (listM123527n = c52403e.m164831j(flightsJourneyDetails)) == null) {
                listM123527n = C41063f.m123527n();
            }
            flightDetailsSection = new FlightDetailsSection(expando, listM123527n);
        }
        return new FlightsJourneyDetailsData(flightDetailsSection, fareJourneySummaryFragment != null ? fareJourneySummaryFragment.getTitle() : null, (fareJourneySummaryFragment == null || (additionalDetails = fareJourneySummaryFragment.getAdditionalDetails()) == null) ? null : additionalDetails.getFlightsCategorizedList(), (fareJourneySummaryFragment == null || (detailsAndFares = fareJourneySummaryFragment.getDetailsAndFares()) == null) ? null : detailsAndFares.getFlightsDetailsAndFaresPresentation(), defaultBaggageInformation != null ? defaultBaggageInformation.getBaggageInformation() : null, changeAndCancellationFees != null ? changeAndCancellationFees.getFlightsChangeAndCancellationFeesFragment() : null);
    }

    /* renamed from: n */
    public final FlightsJourneySummaryInfoData m164835n(FlightsJourneySummaryInfoFragment flightsJourneySummaryInfoFragment) {
        List<FlightsStandardFareSelectedJourneyDetailsFragment.JourneyHighlight> listM202906e;
        FlightsStandardFareSelectedJourneyDetailsFragment.JourneyHighlight journeyHighlight;
        FlightsJourneyHighlightsFragment flightsJourneyHighlightsFragment;
        FlightsJourneyHighlightsFragment.FlightsJourneyHeaders flightsJourneyHeaders;
        FlightsJourneyHeadersFragment flightsJourneyHeadersFragment;
        FlightsJourneySummaryInfoFragment.OnFlightsStandardFareSelectedJourneyDetails onFlightsStandardFareSelectedJourneyDetails = flightsJourneySummaryInfoFragment.getOnFlightsStandardFareSelectedJourneyDetails();
        FlightsStandardFareSelectedJourneyDetailsFragment flightsStandardFareSelectedJourneyDetailsFragment = onFlightsStandardFareSelectedJourneyDetails != null ? onFlightsStandardFareSelectedJourneyDetails.getFlightsStandardFareSelectedJourneyDetailsFragment() : null;
        return new FlightsJourneySummaryInfoData((flightsStandardFareSelectedJourneyDetailsFragment == null || (listM202906e = flightsStandardFareSelectedJourneyDetailsFragment.m202906e()) == null || (journeyHighlight = (FlightsStandardFareSelectedJourneyDetailsFragment.JourneyHighlight) CollectionsKt.firstOrNull(listM202906e)) == null || (flightsJourneyHighlightsFragment = journeyHighlight.getFlightsJourneyHighlightsFragment()) == null || (flightsJourneyHeaders = flightsJourneyHighlightsFragment.getFlightsJourneyHeaders()) == null || (flightsJourneyHeadersFragment = flightsJourneyHeaders.getFlightsJourneyHeadersFragment()) == null) ? null : m164833l(flightsJourneyHeadersFragment), flightsStandardFareSelectedJourneyDetailsFragment != null ? m164830i(flightsStandardFareSelectedJourneyDetailsFragment) : null);
    }
}
