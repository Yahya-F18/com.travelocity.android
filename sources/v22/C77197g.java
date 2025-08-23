package v22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cr.BaggageAncillaryDetailsLoadedQuery;
import dm0.Event;
import er.FlightSelectableBaggageAncillaryFragment;
import er.FlightsBaggageAncillariesPerTravelerFragment;
import er.FlightsBaggageAvailableFlightLegSelectionFragment;
import er.FlightsJourneyBaggageSelectionFailureFragment;
import ge.EgdsDialogToolbar;
import ge.EgdsFullScreenDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC46789an;
import o22.C56851b;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsCategorizedListFragment;
import p415lq.FlightsCategorizedListSectionFragment;
import p415lq.FlightsDialogFragment;
import p714wr.EGDSPlainTextFragment;
import p714wr.EGDSSpannableTextFragment;
import p714wr.EGDSStylizedTextFragment;
import p724x1.C81400d;
import p724x1.SpanStyle;
import q22.C61870h;

/* compiled from: BaggageAncillaryDetailsLoadedData.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010#\u001a\u00020\"*\u00020!H\u0000¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010'\u001a\u00020&*\u00020%H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010+\u001a\u00020**\u00020)H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010/\u001a\u00020.*\u00020-H\u0000¢\u0006\u0004\b/\u00100\u001a\u0013\u00103\u001a\u000202*\u000201H\u0002¢\u0006\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lcr/b$a;", "Lv22/h;", "e", "(Lcr/b$a;)Lv22/h;", "Lcr/b$l;", "Lv22/j;", "d", "(Lcr/b$l;)Lv22/j;", "Lcr/b$b;", "Lv22/k;", PhoneLaunchActivity.TAG, "(Lcr/b$b;)Lv22/k;", "Lcr/b$d;", "Lv22/i;", "n", "(Lcr/b$d;)Lv22/i;", "Lcr/b$g;", "Llq/a5;", "h", "(Lcr/b$g;)Llq/a5;", "g", "l", "Ler/a0$c;", "Ldm0/a;", "i", "(Ler/a0$c;)Ldm0/a;", "Ler/a0;", "Lv22/m;", "m", "(Ler/a0;)Lv22/m;", "Ler/h0;", "o", "(Ler/h0;)Lv22/m;", "Ler/a0$e;", "Lx1/d;", "b", "(Ler/a0$e;)Lx1/d;", "Ler/r;", "Lv22/c;", "j", "(Ler/r;)Lv22/c;", "Llq/c4;", "Lv22/l;", "k", "(Llq/c4;)Lv22/l;", "Ler/a0$b;", "Lv22/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ler/a0$b;)Lv22/e;", "Ler/a;", "Lv22/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ler/a;)Lv22/b;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v22.g */
/* loaded from: classes19.dex */
public final class C77197g {
    /* renamed from: a */
    public static final AncillaryOptions m242371a(FlightSelectableBaggageAncillaryFragment flightSelectableBaggageAncillaryFragment) {
        ArrayList arrayList = new ArrayList();
        for (FlightSelectableBaggageAncillaryFragment.Option option : flightSelectableBaggageAncillaryFragment.m75578e()) {
            String selectableAncillaryToken = option.getFlightSelectableBaggageAncillaryOptionFragment().getSelectableAncillaryToken();
            String description = option.getFlightSelectableBaggageAncillaryOptionFragment().getDescription();
            String label = option.getFlightSelectableBaggageAncillaryOptionFragment().getLabel();
            String labelSuffix = option.getFlightSelectableBaggageAncillaryOptionFragment().getLabelSuffix();
            String value = option.getFlightSelectableBaggageAncillaryOptionFragment().getValue();
            arrayList.add(new Options(description, option.getFlightSelectableBaggageAncillaryOptionFragment().getDisabled(), label, labelSuffix, option.getFlightSelectableBaggageAncillaryOptionFragment().getOptionType(), selectableAncillaryToken, option.getFlightSelectableBaggageAncillaryOptionFragment().getSelected(), value, option.getFlightSelectableBaggageAncillaryOptionFragment().getWeight()));
        }
        EnumC46789an baggageType = flightSelectableBaggageAncillaryFragment.getBaggageType();
        String groupName = flightSelectableBaggageAncillaryFragment.getGroupName();
        String selected = flightSelectableBaggageAncillaryFragment.getSelected();
        return new AncillaryOptions(baggageType, groupName, flightSelectableBaggageAncillaryFragment.getErrorMessage(), flightSelectableBaggageAncillaryFragment.getOptionType(), selected, flightSelectableBaggageAncillaryFragment.getSubHeading(), arrayList);
    }

    @NotNull
    /* renamed from: b */
    public static final C81400d m242372b(@NotNull FlightsBaggageAvailableFlightLegSelectionFragment.WeightConceptMessage weightConceptMessage) {
        String text;
        Intrinsics.checkNotNullParameter(weightConceptMessage, "<this>");
        EGDSStylizedTextFragment eGDSStylizedTextFragment = null;
        EGDSPlainTextFragment eGDSPlainTextFragment = null;
        for (EGDSSpannableTextFragment.Content content : weightConceptMessage.getEGDSSpannableTextFragment().m254452a()) {
            EGDSStylizedTextFragment eGDSStylizedTextFragment2 = content.getEGDSSpannableTextContentFragment().getEGDSStylizedTextFragment();
            if (eGDSStylizedTextFragment2 != null) {
                eGDSStylizedTextFragment = eGDSStylizedTextFragment2;
            }
            EGDSPlainTextFragment eGDSPlainTextFragment2 = content.getEGDSSpannableTextContentFragment().getEGDSPlainTextFragment();
            if (eGDSPlainTextFragment2 != null) {
                eGDSPlainTextFragment = eGDSPlainTextFragment2;
            }
        }
        C81400d.a aVar = new C81400d.a(0, 1, null);
        int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, FontWeight.INSTANCE.m31075a(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
        if (eGDSStylizedTextFragment != null) {
            try {
                text = eGDSStylizedTextFragment.getText();
            } finally {
                aVar.m257453l(iM257456o);
            }
        } else {
            text = null;
        }
        if (text == null) {
            text = "";
        }
        aVar.m257448g(text);
        Unit unit = Unit.f159932a;
        String text2 = eGDSPlainTextFragment != null ? eGDSPlainTextFragment.getText() : null;
        aVar.m257448g(text2 != null ? text2 : "");
        return aVar.m257458q();
    }

    @NotNull
    /* renamed from: c */
    public static final ApplySameAncillaryCheckBox m242373c(@NotNull FlightsBaggageAvailableFlightLegSelectionFragment.ApplySameAncillaryCheckBox applySameAncillaryCheckBox) {
        Intrinsics.checkNotNullParameter(applySameAncillaryCheckBox, "<this>");
        EGDSPlainTextFragment eGDSPlainTextFragment = applySameAncillaryCheckBox.getFlightsActionCheckboxFragment().getLabel().getEGDSTextFragment().getEGDSPlainTextFragment();
        return new ApplySameAncillaryCheckBox(eGDSPlainTextFragment != null ? eGDSPlainTextFragment.getText() : null, applySameAncillaryCheckBox.getFlightsActionCheckboxFragment().getState(), applySameAncillaryCheckBox.getFlightsActionCheckboxFragment().getClientAction().getClientActionFragment());
    }

    @NotNull
    /* renamed from: d */
    public static final FlightsBaggageAncillaryDetailsLoadedData m242374d(@NotNull BaggageAncillaryDetailsLoadedQuery.OnFlightsBaggageAncillaryDetailsLoaded onFlightsBaggageAncillaryDetailsLoaded) {
        Intrinsics.checkNotNullParameter(onFlightsBaggageAncillaryDetailsLoaded, "<this>");
        return new FlightsBaggageAncillaryDetailsLoadedData(m242376f(onFlightsBaggageAncillaryDetailsLoaded.getBaggageDetailsWrapper()), m242384n(onFlightsBaggageAncillaryDetailsLoaded.getContent()), C56851b.m177285b(onFlightsBaggageAncillaryDetailsLoaded.getFooter().getFlightsBaggageAncillaryFooterFragment()), onFlightsBaggageAncillaryDetailsLoaded.getOfferIdentifier());
    }

    @NotNull
    /* renamed from: e */
    public static final BaggageDetailsData m242375e(@NotNull BaggageAncillaryDetailsLoadedQuery.BaggageDetails baggageDetails) {
        Intrinsics.checkNotNullParameter(baggageDetails, "<this>");
        BaggageAncillaryDetailsLoadedQuery.OnFlightsBaggageAncillaryDetailsLoaded onFlightsBaggageAncillaryDetailsLoaded = baggageDetails.getOnFlightsBaggageAncillaryDetailsLoaded();
        return new BaggageDetailsData(onFlightsBaggageAncillaryDetailsLoaded != null ? m242374d(onFlightsBaggageAncillaryDetailsLoaded) : null);
    }

    @NotNull
    /* renamed from: f */
    public static final FlightsBaggageAncillaryWrapperData m242376f(@NotNull BaggageAncillaryDetailsLoadedQuery.BaggageDetailsWrapper baggageDetailsWrapper) {
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        EgdsFullScreenDialog.Toolbar toolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        Intrinsics.checkNotNullParameter(baggageDetailsWrapper, "<this>");
        EgdsFullScreenDialog egdsFullScreenDialog = baggageDetailsWrapper.getFlightsDialogSheetFragment().getDialog().getFlightsDialogFragment().getDialog().getEGDSDialogFragment().getEgdsFullScreenDialog();
        ClientSideAnalytics clientSideAnalytics = null;
        String title = (egdsFullScreenDialog == null || (toolbar = egdsFullScreenDialog.getToolbar()) == null || (egdsDialogToolbar = toolbar.getEgdsDialogToolbar()) == null) ? null : egdsDialogToolbar.getTitle();
        EgdsFullScreenDialog egdsFullScreenDialog2 = baggageDetailsWrapper.getFlightsDialogSheetFragment().getDialog().getFlightsDialogFragment().getDialog().getEGDSDialogFragment().getEgdsFullScreenDialog();
        if (egdsFullScreenDialog2 != null && (closeAnalytics = egdsFullScreenDialog2.getCloseAnalytics()) != null) {
            clientSideAnalytics = closeAnalytics.getClientSideAnalytics();
        }
        return new FlightsBaggageAncillaryWrapperData(title, clientSideAnalytics);
    }

    @NotNull
    /* renamed from: g */
    public static final FlightsDialogFragment m242377g(@NotNull BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDialog, "<this>");
        return flightsAncillaryDialog.getFlightsAncillaryDetailsDialogFragment().getFlightsDialogCompleteSelectionClose().getFlightsDialogFragment();
    }

    @NotNull
    /* renamed from: h */
    public static final FlightsDialogFragment m242378h(@NotNull BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDialog, "<this>");
        return flightsAncillaryDialog.getFlightsAncillaryDetailsDialogFragment().getFlightsContinueBookingDialog().getFlightsDialogFragment();
    }

    @NotNull
    /* renamed from: i */
    public static final Event m242379i(@NotNull FlightsBaggageAvailableFlightLegSelectionFragment.EgcsDisplayAnalytic egcsDisplayAnalytic) {
        Intrinsics.checkNotNullParameter(egcsDisplayAnalytic, "<this>");
        return new Event(egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 8, null);
    }

    @NotNull
    /* renamed from: j */
    public static final AncillaryPerTravellerListData m242380j(@NotNull FlightsBaggageAncillariesPerTravelerFragment flightsBaggageAncillariesPerTravelerFragment) {
        Intrinsics.checkNotNullParameter(flightsBaggageAncillariesPerTravelerFragment, "<this>");
        ArrayList arrayList = new ArrayList();
        List<FlightsBaggageAncillariesPerTravelerFragment.AncillaryOption> listM75679a = flightsBaggageAncillariesPerTravelerFragment.m75679a();
        if (listM75679a != null) {
            Iterator<T> it = listM75679a.iterator();
            while (it.hasNext()) {
                arrayList.add(m242371a(((FlightsBaggageAncillariesPerTravelerFragment.AncillaryOption) it.next()).getFlightSelectableBaggageAncillaryFragment()));
            }
        }
        return new AncillaryPerTravellerListData(flightsBaggageAncillariesPerTravelerFragment.getTravellerIdentifier(), flightsBaggageAncillariesPerTravelerFragment.getTravelerIndex(), arrayList, flightsBaggageAncillariesPerTravelerFragment.getErrorMessage());
    }

    @NotNull
    /* renamed from: k */
    public static final FlightsCategorizedListData m242381k(@NotNull FlightsCategorizedListSectionFragment flightsCategorizedListSectionFragment) {
        Intrinsics.checkNotNullParameter(flightsCategorizedListSectionFragment, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = flightsCategorizedListSectionFragment.m140385f().iterator();
        while (it.hasNext()) {
            arrayList.add(C61870h.m193024k((FlightsCategorizedListSectionFragment.Item) it.next()));
        }
        return new FlightsCategorizedListData(flightsCategorizedListSectionFragment.getFlightsCategorizedListSectionA11yMessage(), arrayList);
    }

    @NotNull
    /* renamed from: l */
    public static final FlightsDialogFragment m242382l(@NotNull BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDialog, "<this>");
        return flightsAncillaryDialog.getFlightsAncillaryDetailsDialogFragment().getFlightsDialogIncompleteSelectionClose().getFlightsDialogFragment();
    }

    @NotNull
    /* renamed from: m */
    public static final JourneyAncillaryContentData m242383m(@NotNull FlightsBaggageAvailableFlightLegSelectionFragment flightsBaggageAvailableFlightLegSelectionFragment) {
        FlightsCategorizedListFragment flightsCategorizedListFragment;
        Intrinsics.checkNotNullParameter(flightsBaggageAvailableFlightLegSelectionFragment, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        FlightsBaggageAvailableFlightLegSelectionFragment.ApplySameAncillaryCheckBox applySameAncillaryCheckBox = flightsBaggageAvailableFlightLegSelectionFragment.getApplySameAncillaryCheckBox();
        ApplySameAncillaryCheckBox applySameAncillaryCheckBoxM242373c = applySameAncillaryCheckBox != null ? m242373c(applySameAncillaryCheckBox) : null;
        FlightsBaggageAvailableFlightLegSelectionFragment.StaticAncillaries staticAncillaries = flightsBaggageAvailableFlightLegSelectionFragment.getStaticAncillaries();
        if (staticAncillaries != null && (flightsCategorizedListFragment = staticAncillaries.getFlightsCategorizedListFragment()) != null) {
            Iterator<T> it = flightsCategorizedListFragment.m141811a().iterator();
            while (it.hasNext()) {
                arrayList.add(m242381k(((FlightsCategorizedListFragment.Section) it.next()).getFlightsCategorizedListSectionFragment()));
            }
        }
        List<FlightsBaggageAvailableFlightLegSelectionFragment.AncillariesPerTravelerList> listM75584b = flightsBaggageAvailableFlightLegSelectionFragment.m75584b();
        if (listM75584b != null) {
            Iterator<T> it4 = listM75584b.iterator();
            while (it4.hasNext()) {
                arrayList2.add(m242380j(((FlightsBaggageAvailableFlightLegSelectionFragment.AncillariesPerTravelerList) it4.next()).getFlightsBaggageAncillariesPerTravelerFragment()));
            }
        }
        C81400d c81400dM242372b = null;
        String additionalInfo = flightsBaggageAvailableFlightLegSelectionFragment.getAdditionalInfo();
        FlightsBaggageAvailableFlightLegSelectionFragment.WeightConceptMessage weightConceptMessage = flightsBaggageAvailableFlightLegSelectionFragment.getWeightConceptMessage();
        if (weightConceptMessage != null) {
            c81400dM242372b = m242372b(weightConceptMessage);
        }
        return new JourneyAncillaryContentData(arrayList, arrayList2, applySameAncillaryCheckBoxM242373c, additionalInfo, null, c81400dM242372b, flightsBaggageAvailableFlightLegSelectionFragment.m75586d());
    }

    @NotNull
    /* renamed from: n */
    public static final FlightsBaggageAncillaryDetailsContentData m242384n(@NotNull BaggageAncillaryDetailsLoadedQuery.Content content) {
        FlightsJourneyBaggageSelectionFailureFragment flightsJourneyBaggageSelectionFailureFragment;
        Intrinsics.checkNotNullParameter(content, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = content.m59894b().iterator();
        while (true) {
            journeyAncillaryContentDataM242385o = null;
            JourneyAncillaryContentData journeyAncillaryContentDataM242385o = null;
            if (!it.hasNext()) {
                break;
            }
            BaggageAncillaryDetailsLoadedQuery.JourneyAncillaryDetail journeyAncillaryDetail = (BaggageAncillaryDetailsLoadedQuery.JourneyAncillaryDetail) it.next();
            if (journeyAncillaryDetail.getOnFlightsJourneyBaggageSelectionSuccess() != null) {
                arrayList.add(m242383m(journeyAncillaryDetail.getOnFlightsJourneyBaggageSelectionSuccess().getJourneyContent().getFlightsBaggageAvailableFlightLegSelectionFragment()));
            } else {
                BaggageAncillaryDetailsLoadedQuery.OnFlightsJourneyBaggageSelectionFailure onFlightsJourneyBaggageSelectionFailure = journeyAncillaryDetail.getOnFlightsJourneyBaggageSelectionFailure();
                if (onFlightsJourneyBaggageSelectionFailure != null && (flightsJourneyBaggageSelectionFailureFragment = onFlightsJourneyBaggageSelectionFailure.getFlightsJourneyBaggageSelectionFailureFragment()) != null) {
                    journeyAncillaryContentDataM242385o = m242385o(flightsJourneyBaggageSelectionFailureFragment);
                }
                arrayList.add(journeyAncillaryContentDataM242385o);
            }
        }
        BaggageAncillaryDetailsLoadedQuery.JourneySelect journeySelect = content.getJourneySelect();
        return new FlightsBaggageAncillaryDetailsContentData(journeySelect != null ? journeySelect.getFlightsAncillarySelectFragment() : null, arrayList, content.getFlightsAncillaryDialog());
    }

    @NotNull
    /* renamed from: o */
    public static final JourneyAncillaryContentData m242385o(@NotNull FlightsJourneyBaggageSelectionFailureFragment flightsJourneyBaggageSelectionFailureFragment) {
        FlightsCategorizedListFragment flightsCategorizedListFragment;
        Intrinsics.checkNotNullParameter(flightsJourneyBaggageSelectionFailureFragment, "<this>");
        ArrayList arrayList = new ArrayList();
        FlightsJourneyBaggageSelectionFailureFragment.StaticAncillaries staticAncillaries = flightsJourneyBaggageSelectionFailureFragment.getStaticAncillaries();
        if (staticAncillaries != null && (flightsCategorizedListFragment = staticAncillaries.getFlightsCategorizedListFragment()) != null) {
            Iterator<T> it = flightsCategorizedListFragment.m141811a().iterator();
            while (it.hasNext()) {
                arrayList.add(m242381k(((FlightsCategorizedListFragment.Section) it.next()).getFlightsCategorizedListSectionFragment()));
            }
        }
        return new JourneyAncillaryContentData(arrayList, null, null, null, flightsJourneyBaggageSelectionFailureFragment.getErrorMessage().getMessage().getEGDSTextFragment(), null, C41063f.m123527n());
    }
}
