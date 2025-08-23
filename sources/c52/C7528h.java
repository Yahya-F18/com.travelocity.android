package c52;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import ge.EgdsDialogToolbar;
import ge.EgdsFullScreenDialog;
import ge.EgdsStandardBadge;
import ge.EgdsStandardLink;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.hn0;
import md0.uq4;
import md0.vm0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p452nq.FlightsJourneySummaryLoadedQuery;
import p517pq.FlightsBargainFareFragment;
import p517pq.FlightsStandardFareFragment;
import p517pq.JourneySummaryLoadedFragment;
import p714wr.ActionFragment;
import p714wr.FlightDetailsDialogFragment;
import p714wr.FlightDetailsTriggerDialogOrSheetActionFragment;
import p714wr.FlightJourneyDetailsFragment;
import p714wr.FlightsExperienceActionLinkFragment;
import p714wr.FlightsExperienceDialogTriggerFragment;
import p714wr.FlightsJourneySectionsFragment;
import p714wr.FlightsStandardBadgeFragment;
import p714wr.FlightsStandardLinkFragment;
import p714wr.FlightsToggle;
import p714wr.JourneyConnectionFragment;
import p714wr.JourneyDetailsExpandableFragment;
import re.IconFragment;

/* compiled from: FlightsJourneySummaryLoadedData.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0018\u001a\u00020\u0017*\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u000f*\u0004\u0018\u00010\u0000¢\u0006\u0004\b$\u0010\u0012\u001a\u0011\u0010'\u001a\u00020&*\u00020%¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010*\u001a\u0004\u0018\u00010)*\u00020%¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010-\u001a\u0004\u0018\u00010,*\u0004\u0018\u00010\u0000¢\u0006\u0004\b-\u0010.\u001a\u0015\u00101\u001a\u0004\u0018\u000100*\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102\u001a\u0019\u00104\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\u000f*\u000203¢\u0006\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Lpq/e0;", "Lc52/a;", "e", "(Lpq/e0;)Lc52/a;", "", "d", "(Lpq/e0;)Ljava/lang/String;", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "g", "(Lpq/e0;)Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "", "legIndex", "Lc52/b;", PhoneLaunchActivity.TAG, "(Lpq/e0;I)Lc52/b;", "", "Lwr/w2$e;", "i", "(Lpq/e0;)Ljava/util/List;", "Lc52/i;", "l", "(Lpq/e0;)Lc52/i;", "Lwr/ye;", "Lge/x7;", "n", "(Lwr/ye;)Lge/x7;", "Lwr/ye$a;", "action", "Lge/x7$a;", "k", "(Lwr/ye$a;)Lge/x7$a;", "Lwr/zd;", "Lge/r7;", "m", "(Lwr/zd;)Lge/r7;", "Lwr/th$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/p9;", "Lwr/gh$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwr/p9;)Lwr/gh$d;", "Lwr/p9$a;", "j", "(Lwr/p9;)Lwr/p9$a;", "Lwr/pg;", "h", "(Lpq/e0;)Lwr/pg;", "Lc52/g;", "Lc52/c;", "b", "(Lc52/g;)Lc52/c;", "Lnq/a$b;", "o", "(Lnq/a$b;)Ljava/util/List;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c52.h */
/* loaded from: classes19.dex */
public final class C7528h {
    /* renamed from: a */
    public static final List<JourneyDetailsExpandableFragment.Badge> m31492a(FlightsStandardFareFragment flightsStandardFareFragment) {
        FlightsStandardFareFragment.FlightsJourneyInformation flightsJourneyInformation;
        JourneyDetailsExpandableFragment journeyDetailsExpandableFragment;
        if (flightsStandardFareFragment == null || (flightsJourneyInformation = flightsStandardFareFragment.getFlightsJourneyInformation()) == null || (journeyDetailsExpandableFragment = flightsJourneyInformation.getJourneyDetailsExpandableFragment()) == null) {
            return null;
        }
        return journeyDetailsExpandableFragment.m255208a();
    }

    /* renamed from: b */
    public static final FlightsChangeFlightData m31493b(FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData) {
        FlightsBargainFareFragment flightsBargainFareFragment;
        FlightsStandardFareFragment flightsStandardFareFragment;
        if (flightsJourneySummaryLoadedData != null && (flightsStandardFareFragment = flightsJourneySummaryLoadedData.getFlightsStandardFareFragment()) != null) {
            FlightsAction flightsAction = flightsStandardFareFragment.getChangeFlight().getFlightsAction();
            FlightsStandardFareFragment.ChangeFlightDialog changeFlightDialog = flightsStandardFareFragment.getChangeFlightDialog();
            return new FlightsChangeFlightData(flightsAction, changeFlightDialog != null ? changeFlightDialog.getChangeFlightDialogFragment() : null);
        }
        if (flightsJourneySummaryLoadedData == null || (flightsBargainFareFragment = flightsJourneySummaryLoadedData.getFlightsBargainFareFragment()) == null) {
            return null;
        }
        return new FlightsChangeFlightData(flightsBargainFareFragment.getChangeFlight().getFlightsAction(), null);
    }

    @NotNull
    /* renamed from: c */
    public static final JourneyConnectionFragment.FlightsConnection m31494c(@NotNull FlightsJourneySectionsFragment flightsJourneySectionsFragment) {
        Intrinsics.checkNotNullParameter(flightsJourneySectionsFragment, "<this>");
        return flightsJourneySectionsFragment.getFlightsConnectionInformation().getJourneyConnectionFragment().getFlightsConnection();
    }

    /* renamed from: d */
    public static final String m31495d(FlightsStandardFareFragment flightsStandardFareFragment) {
        JourneyDetailsExpandableFragment journeyDetailsExpandableFragment;
        JourneyDetailsExpandableFragment.FlightJourneyDetails flightJourneyDetails;
        FlightJourneyDetailsFragment flightJourneyDetailsFragment;
        FlightJourneyDetailsFragment.Trigger trigger;
        FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment;
        FlightsStandardFareFragment.FlightsJourneyInformation flightsJourneyInformation = flightsStandardFareFragment.getFlightsJourneyInformation();
        if (flightsJourneyInformation == null || (journeyDetailsExpandableFragment = flightsJourneyInformation.getJourneyDetailsExpandableFragment()) == null || (flightJourneyDetails = journeyDetailsExpandableFragment.getFlightJourneyDetails()) == null || (flightJourneyDetailsFragment = flightJourneyDetails.getFlightJourneyDetailsFragment()) == null || (trigger = flightJourneyDetailsFragment.getTrigger()) == null || (flightsExperienceDialogTriggerFragment = trigger.getFlightsExperienceDialogTriggerFragment()) == null) {
            return null;
        }
        return flightsExperienceDialogTriggerFragment.getDynamicDialogId();
    }

    /* renamed from: e */
    public static final FlightDetailsLinkData m31496e(FlightsStandardFareFragment flightsStandardFareFragment) {
        String primary;
        List<FlightDetailsTriggerDialogOrSheetActionFragment.AnalyticsList> listM254786a;
        FlightDetailsTriggerDialogOrSheetActionFragment.AnalyticsList analyticsList;
        FlightsStandardFareFragment.FlightsJourneyInformation flightsJourneyInformation;
        JourneyDetailsExpandableFragment journeyDetailsExpandableFragment;
        JourneyDetailsExpandableFragment.FlightJourneyDetails flightJourneyDetails;
        FlightJourneyDetailsFragment flightJourneyDetailsFragment;
        FlightJourneyDetailsFragment.Trigger trigger;
        FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment;
        FlightsExperienceDialogTriggerFragment.Trigger trigger2;
        ClientSideAnalytics clientSideAnalytics = null;
        FlightsExperienceActionLinkFragment flightsExperienceActionLinkFragment = (flightsStandardFareFragment == null || (flightsJourneyInformation = flightsStandardFareFragment.getFlightsJourneyInformation()) == null || (journeyDetailsExpandableFragment = flightsJourneyInformation.getJourneyDetailsExpandableFragment()) == null || (flightJourneyDetails = journeyDetailsExpandableFragment.getFlightJourneyDetails()) == null || (flightJourneyDetailsFragment = flightJourneyDetails.getFlightJourneyDetailsFragment()) == null || (trigger = flightJourneyDetailsFragment.getTrigger()) == null || (flightsExperienceDialogTriggerFragment = trigger.getFlightsExperienceDialogTriggerFragment()) == null || (trigger2 = flightsExperienceDialogTriggerFragment.getTrigger()) == null) ? null : trigger2.getFlightsExperienceActionLinkFragment();
        if (flightsExperienceActionLinkFragment == null || (primary = flightsExperienceActionLinkFragment.getPrimary()) == null) {
            return null;
        }
        FlightDetailsTriggerDialogOrSheetActionFragment flightDetailsTriggerDialogOrSheetActionFragment = flightsExperienceActionLinkFragment.getClientAction().getFlightDetailsTriggerDialogOrSheetActionFragment();
        if (flightDetailsTriggerDialogOrSheetActionFragment != null && (listM254786a = flightDetailsTriggerDialogOrSheetActionFragment.m254786a()) != null && (analyticsList = (FlightDetailsTriggerDialogOrSheetActionFragment.AnalyticsList) CollectionsKt.firstOrNull(listM254786a)) != null) {
            clientSideAnalytics = analyticsList.getClientSideAnalytics();
        }
        return new FlightDetailsLinkData(primary, clientSideAnalytics);
    }

    @NotNull
    /* renamed from: f */
    public static final FlightDetailsSheetData m31497f(@NotNull FlightsStandardFareFragment flightsStandardFareFragment, int i14) {
        Intrinsics.checkNotNullParameter(flightsStandardFareFragment, "<this>");
        return new FlightDetailsSheetData(i14, m31498g(flightsStandardFareFragment), m31495d(flightsStandardFareFragment));
    }

    /* renamed from: g */
    public static final Toolbar m31498g(FlightsStandardFareFragment flightsStandardFareFragment) {
        EgdsFullScreenDialog.Toolbar toolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        JourneyDetailsExpandableFragment journeyDetailsExpandableFragment;
        JourneyDetailsExpandableFragment.FlightJourneyDetails flightJourneyDetails;
        FlightJourneyDetailsFragment flightJourneyDetailsFragment;
        FlightJourneyDetailsFragment.Dialog dialog;
        FlightDetailsDialogFragment flightDetailsDialogFragment;
        FlightDetailsDialogFragment.Dialog dialog2;
        FlightsStandardFareFragment.FlightsJourneyInformation flightsJourneyInformation = flightsStandardFareFragment.getFlightsJourneyInformation();
        EgdsFullScreenDialog egdsFullScreenDialog = (flightsJourneyInformation == null || (journeyDetailsExpandableFragment = flightsJourneyInformation.getJourneyDetailsExpandableFragment()) == null || (flightJourneyDetails = journeyDetailsExpandableFragment.getFlightJourneyDetails()) == null || (flightJourneyDetailsFragment = flightJourneyDetails.getFlightJourneyDetailsFragment()) == null || (dialog = flightJourneyDetailsFragment.getDialog()) == null || (flightDetailsDialogFragment = dialog.getFlightDetailsDialogFragment()) == null || (dialog2 = flightDetailsDialogFragment.getDialog()) == null) ? null : dialog2.getEgdsFullScreenDialog();
        if (egdsFullScreenDialog == null || (toolbar = egdsFullScreenDialog.getToolbar()) == null || (egdsDialogToolbar = toolbar.getEgdsDialogToolbar()) == null) {
            return new Toolbar("", null, null);
        }
        String title = egdsDialogToolbar.getTitle();
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics = egdsFullScreenDialog.getCloseAnalytics();
        return new Toolbar(title, egdsDialogToolbar.getCloseText(), closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null);
    }

    /* renamed from: h */
    public static final FlightsToggle m31499h(FlightsStandardFareFragment flightsStandardFareFragment) {
        FlightsStandardFareFragment.FlightsJourneyInformation flightsJourneyInformation;
        JourneyDetailsExpandableFragment journeyDetailsExpandableFragment;
        JourneyDetailsExpandableFragment.Details details;
        if (flightsStandardFareFragment == null || (flightsJourneyInformation = flightsStandardFareFragment.getFlightsJourneyInformation()) == null || (journeyDetailsExpandableFragment = flightsJourneyInformation.getJourneyDetailsExpandableFragment()) == null || (details = journeyDetailsExpandableFragment.getDetails()) == null) {
            return null;
        }
        return details.getFlightsToggle();
    }

    /* renamed from: i */
    public static final List<FlightJourneyDetailsFragment.JourneyPart> m31500i(FlightsStandardFareFragment flightsStandardFareFragment) {
        FlightsStandardFareFragment.FlightsJourneyInformation flightsJourneyInformation;
        JourneyDetailsExpandableFragment journeyDetailsExpandableFragment;
        JourneyDetailsExpandableFragment.FlightJourneyDetails flightJourneyDetails;
        FlightJourneyDetailsFragment flightJourneyDetailsFragment;
        if (flightsStandardFareFragment == null || (flightsJourneyInformation = flightsStandardFareFragment.getFlightsJourneyInformation()) == null || (journeyDetailsExpandableFragment = flightsJourneyInformation.getJourneyDetailsExpandableFragment()) == null || (flightJourneyDetails = journeyDetailsExpandableFragment.getFlightJourneyDetails()) == null || (flightJourneyDetailsFragment = flightJourneyDetails.getFlightJourneyDetailsFragment()) == null) {
            return null;
        }
        return flightJourneyDetailsFragment.m255376d();
    }

    /* renamed from: j */
    public static final FlightsJourneySectionsFragment.ConnectionAdditionalInformation m31501j(@NotNull FlightsJourneySectionsFragment flightsJourneySectionsFragment) {
        Intrinsics.checkNotNullParameter(flightsJourneySectionsFragment, "<this>");
        return flightsJourneySectionsFragment.getConnectionAdditionalInformation();
    }

    /* renamed from: k */
    public static final EgdsStandardLink.LinkAction m31502k(FlightsStandardLinkFragment.Action action) {
        ActionFragment actionFragment = action.getActionFragment();
        String accessibility = actionFragment.getAccessibility();
        ActionFragment.Analytics analytics = actionFragment.getAnalytics();
        UiLinkAction.Analytics analytics2 = new UiLinkAction.Analytics(analytics.get__typename(), new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), vr0.f205000g));
        uq4 target = actionFragment.getTarget();
        ActionFragment.Resource resource = actionFragment.getResource();
        return new EgdsStandardLink.LinkAction("", new UiLinkAction(accessibility, new UiLinkAction.Resource(resource.get__typename(), new Uri("", resource.getValue(), null, null, null, null)), target, analytics2));
    }

    /* renamed from: l */
    public static final FlightsSustainabilityBadge m31503l(FlightsStandardFareFragment flightsStandardFareFragment) {
        FlightsStandardFareFragment.FlightsJourneyInformation flightsJourneyInformation;
        JourneyDetailsExpandableFragment journeyDetailsExpandableFragment;
        JourneyDetailsExpandableFragment.FlightJourneyDetails flightJourneyDetails;
        FlightJourneyDetailsFragment flightJourneyDetailsFragment;
        FlightsStandardFareFragment.FlightsJourneyInformation flightsJourneyInformation2;
        JourneyDetailsExpandableFragment journeyDetailsExpandableFragment2;
        FlightJourneyDetailsFragment.Badge badge = null;
        List<JourneyDetailsExpandableFragment.DisplayAnalytic> listM255210c = (flightsStandardFareFragment == null || (flightsJourneyInformation2 = flightsStandardFareFragment.getFlightsJourneyInformation()) == null || (journeyDetailsExpandableFragment2 = flightsJourneyInformation2.getJourneyDetailsExpandableFragment()) == null) ? null : journeyDetailsExpandableFragment2.m255210c();
        if (flightsStandardFareFragment != null && (flightsJourneyInformation = flightsStandardFareFragment.getFlightsJourneyInformation()) != null && (journeyDetailsExpandableFragment = flightsJourneyInformation.getJourneyDetailsExpandableFragment()) != null && (flightJourneyDetails = journeyDetailsExpandableFragment.getFlightJourneyDetails()) != null && (flightJourneyDetailsFragment = flightJourneyDetails.getFlightJourneyDetailsFragment()) != null) {
            badge = flightJourneyDetailsFragment.getBadge();
        }
        return new FlightsSustainabilityBadge(listM255210c, badge);
    }

    @NotNull
    /* renamed from: m */
    public static final EgdsStandardBadge m31504m(FlightsStandardBadgeFragment flightsStandardBadgeFragment) {
        EgdsStandardBadge.Graphic graphic;
        FlightsStandardBadgeFragment.Graphic graphic2;
        String accessibility = flightsStandardBadgeFragment != null ? flightsStandardBadgeFragment.getAccessibility() : null;
        String text = flightsStandardBadgeFragment != null ? flightsStandardBadgeFragment.getText() : null;
        String theme = flightsStandardBadgeFragment != null ? flightsStandardBadgeFragment.getTheme() : null;
        String size = flightsStandardBadgeFragment != null ? flightsStandardBadgeFragment.getSize() : null;
        if (flightsStandardBadgeFragment == null || (graphic2 = flightsStandardBadgeFragment.getGraphic()) == null) {
            graphic = null;
        } else {
            String str = graphic2.get__typename();
            FlightsStandardBadgeFragment.OnIcon onIcon = graphic2.getOnIcon();
            EgdsStandardBadge.OnIcon onIcon2 = onIcon != null ? new EgdsStandardBadge.OnIcon(onIcon.get__typename(), onIcon.getIcon()) : null;
            FlightsStandardBadgeFragment.OnMark onMark = graphic2.getOnMark();
            graphic = new EgdsStandardBadge.Graphic(str, onIcon2, onMark != null ? new EgdsStandardBadge.OnMark(onMark.get__typename(), onMark.getMark()) : null);
        }
        return new EgdsStandardBadge(accessibility, null, text, theme, size, graphic, null);
    }

    @NotNull
    /* renamed from: n */
    public static final EgdsStandardLink m31505n(@NotNull FlightsStandardLinkFragment flightsStandardLinkFragment) {
        EgdsStandardLink.LinkIcon linkIcon;
        Intrinsics.checkNotNullParameter(flightsStandardLinkFragment, "<this>");
        String text = flightsStandardLinkFragment.getText();
        hn0 size = flightsStandardLinkFragment.getSize();
        vm0 iconPosition = flightsStandardLinkFragment.getIconPosition();
        FlightsStandardLinkFragment.StandardLinkIcon standardLinkIcon = flightsStandardLinkFragment.getStandardLinkIcon();
        if (standardLinkIcon != null) {
            String str = standardLinkIcon.get__typename();
            IconFragment iconFragment = standardLinkIcon.getIconFragment();
            linkIcon = new EgdsStandardLink.LinkIcon(str, new Icon(iconFragment.getId(), iconFragment.getDescription(), iconFragment.getSize(), iconFragment.getToken(), iconFragment.getTheme(), iconFragment.getTitle(), iconFragment.getSpotLight()));
        } else {
            linkIcon = null;
        }
        return new EgdsStandardLink(text, false, size, iconPosition, linkIcon, m31502k(flightsStandardLinkFragment.getAction()));
    }

    /* renamed from: o */
    public static final List<FlightsJourneySummaryLoadedData> m31506o(@NotNull FlightsJourneySummaryLoadedQuery.Data data) {
        List<JourneySummaryLoadedFragment.FlightsSelectedJourneyDetail> listM190011a;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ArrayList arrayList = new ArrayList();
        JourneySummaryLoadedFragment.FlightsSelectedJourneyInformation flightsSelectedJourneyInformation = data.getFlightsDetail().getJourneySummaryLoadedFragment().getFlightsSelectedJourneyInformation();
        if (flightsSelectedJourneyInformation != null && (listM190011a = flightsSelectedJourneyInformation.m190011a()) != null) {
            for (JourneySummaryLoadedFragment.FlightsSelectedJourneyDetail flightsSelectedJourneyDetail : listM190011a) {
                FlightsStandardFareFragment flightsStandardFareFragment = flightsSelectedJourneyDetail.getFlightsStandardFareFragment();
                if (flightsStandardFareFragment != null) {
                    List<FlightsStandardFareFragment.JourneyHighlight> listM190035g = flightsStandardFareFragment.m190035g();
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM190035g, 10));
                    Iterator<T> it = listM190035g.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(C7525e.m31480h(((FlightsStandardFareFragment.JourneyHighlight) it.next()).getStandardOfferJourneyHighlights().getFlightsJourneyHeaders().getJourneySummaryHeaders()));
                    }
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(new FlightsJourneySummaryLoadedData((FlightsJourneySummaryHeadingData) it4.next(), flightsSelectedJourneyDetail.m190006a(), flightsSelectedJourneyDetail.m190009d(), flightsSelectedJourneyDetail.getFlightsStandardFareFragment(), null, 16, null));
                    }
                } else {
                    FlightsBargainFareFragment flightsBargainFareFragment = flightsSelectedJourneyDetail.getFlightsBargainFareFragment();
                    if (flightsBargainFareFragment != null) {
                        List<FlightsBargainFareFragment.JourneyHighlight> listM190074b = flightsBargainFareFragment.m190074b();
                        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM190074b, 10));
                        Iterator<T> it5 = listM190074b.iterator();
                        while (it5.hasNext()) {
                            arrayList3.add(C7525e.m31480h(((FlightsBargainFareFragment.JourneyHighlight) it5.next()).getBargainOfferJourneyHighlights().getFlightsJourneyHeaders().getJourneySummaryHeaders()));
                        }
                        int i14 = 0;
                        for (Object obj : arrayList3) {
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                C41063f.m123537x();
                            }
                            arrayList.add(new FlightsJourneySummaryLoadedData((FlightsJourneySummaryHeadingData) obj, flightsSelectedJourneyDetail.m190006a(), flightsSelectedJourneyDetail.m190009d(), null, i14 == C41063f.m123528o(flightsBargainFareFragment.m190074b()).getLast() ? flightsBargainFareFragment : null, 8, null));
                            i14 = i15;
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }
}
