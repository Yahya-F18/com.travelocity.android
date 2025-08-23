package q22;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardLink;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md0.d01;
import md0.hn0;
import md0.j31;
import md0.uh1;
import md0.vm0;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.EGDSExpandoPeekFragment;
import p415lq.EGDSTextFragment;
import p415lq.FlightsActionButtonFragment;
import p415lq.FlightsActionLinkFragment;
import p415lq.FlightsAncillaryCardFragment;
import p415lq.FlightsAncillaryErrorMessageFragment;
import p415lq.FlightsAncillarySummaryCardFragment;
import p415lq.FlightsCategorizedListFragment;
import p415lq.FlightsCategorizedListItemFragment;
import p415lq.FlightsCategorizedListSectionFragment;
import p415lq.FlightsDialogTriggerFragment;
import p415lq.FlightsEgdsStylizedText;
import p714wr.EGDSHeadingFragment;
import p714wr.EGDSSpannableTextFragment;
import p714wr.EGDSStandardLinkFragment;
import p714wr.EGDSStylizedTextFragment;
import p714wr.FlightsCategorizedListItem;
import p714wr.FlightsCategorizedListSection;
import q22.AbstractC61876n;
import qr1.C62959d;
import re.IconFragment;
import ro.AndroidFlightsAncillarySummaryLoadedQuery;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import uz2.AbstractC76863d;

/* compiled from: AncillaryCardData.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0001*\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\tH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0015\u001a\u00020\u0005*\u00020\tH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\tH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\"\u001a\u00020!*\u00020\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010+\u001a\u00020**\u00020)H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0015\u0010/\u001a\u0004\u0018\u00010.*\u00020-H\u0000¢\u0006\u0004\b/\u00100\u001a\u001b\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101*\u00020\tH\u0000¢\u0006\u0004\b3\u00104\u001a\u001b\u00106\u001a\n\u0012\u0004\u0012\u000205\u0018\u000101*\u00020\tH\u0000¢\u0006\u0004\b6\u00104\u001a\u001b\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u000101*\u00020\tH\u0000¢\u0006\u0004\b8\u00104\u001a!\u0010;\u001a\u0004\u0018\u00010.*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0:09H\u0000¢\u0006\u0004\b;\u0010<\u001a\u0013\u0010?\u001a\u00020>*\u00020=H\u0000¢\u0006\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lwr/a5;", "", "removeHeading", "o", "(Lwr/a5;Z)Lwr/a5;", "Lq22/j;", "Lq22/m;", "i", "(Lq22/j;)Lq22/m;", "Lro/a$c;", "n", "(Lro/a$c;)Z", "Lmd0/d01;", PhoneLaunchActivity.TAG, "(Lro/a$c;)Lmd0/d01;", "Lq22/g;", "g", "(Lro/a$c;)Lq22/g;", "Lq22/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lro/a$c;)Lq22/k;", "d", "(Lro/a$c;)Lq22/j;", "Lq22/a;", "b", "(Lro/a$c;)Lq22/a;", "Llq/o0$a;", "Lke/l;", "p", "(Llq/o0$a;)Lke/l;", "Lq22/n$a;", "Lmd0/uh1;", "sizeOverride", "Lqr1/d;", "q", "(Lq22/n$a;Lmd0/uh1;)Lqr1/d;", "Lwr/k0$a;", "content", "Lq22/n;", "j", "(Lwr/k0$a;)Lq22/n;", "Llq/c4$a;", "Lq22/o;", "k", "(Llq/c4$a;)Lq22/o;", "Lro/b$e;", "", "m", "(Lro/b$e;)Ljava/lang/String;", "", "Llq/j$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lro/a$c;)Ljava/util/List;", "Llq/m3$e;", "h", "Llq/m3$c;", "e", "Ln0/d3;", "Luz2/d;", "l", "(Ln0/d3;)Ljava/lang/String;", "Lwr/t0;", "Lge/x7;", "r", "(Lwr/t0;)Lge/x7;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: q22.h */
/* loaded from: classes19.dex */
public final class C61870h {
    /* renamed from: a */
    public static final List<ClientActionFragment.AnalyticsList> m193014a(@NotNull AndroidFlightsAncillarySummaryLoadedQuery.Data data) {
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment;
        FlightsAncillarySummaryCardFragment.AncillaryCard ancillaryCard;
        FlightsAncillaryCardFragment flightsAncillaryCardFragment;
        FlightsAncillaryCardFragment.Action action;
        FlightsDialogTriggerFragment flightsDialogTriggerFragment;
        FlightsDialogTriggerFragment.Trigger trigger;
        FlightsActionButtonFragment flightsActionButtonFragment;
        FlightsActionButtonFragment.ClientAction clientAction;
        ClientActionFragment clientActionFragment;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        if (ancillarySummaryCard == null || (flightsAncillarySummaryCardFragment = ancillarySummaryCard.getFlightsAncillarySummaryCardFragment()) == null || (ancillaryCard = flightsAncillarySummaryCardFragment.getAncillaryCard()) == null || (flightsAncillaryCardFragment = ancillaryCard.getFlightsAncillaryCardFragment()) == null || (action = flightsAncillaryCardFragment.getAction()) == null || (flightsDialogTriggerFragment = action.getFlightsDialogTriggerFragment()) == null || (trigger = flightsDialogTriggerFragment.getTrigger()) == null || (flightsActionButtonFragment = trigger.getFlightsActionButtonFragment()) == null || (clientAction = flightsActionButtonFragment.getClientAction()) == null || (clientActionFragment = clientAction.getClientActionFragment()) == null) {
            return null;
        }
        return clientActionFragment.m140951b();
    }

    /* renamed from: b */
    public static final AncillaryAction m193015b(@NotNull AndroidFlightsAncillarySummaryLoadedQuery.Data data) {
        FlightsActionLinkFragment flightsActionLinkFragment;
        FlightsActionButtonFragment flightsActionButtonFragment;
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment;
        FlightsAncillarySummaryCardFragment.AncillaryCard ancillaryCard;
        FlightsAncillaryCardFragment flightsAncillaryCardFragment;
        FlightsAncillaryCardFragment.Action action;
        FlightsDialogTriggerFragment flightsDialogTriggerFragment;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        FlightsDialogTriggerFragment.Trigger trigger = (ancillarySummaryCard == null || (flightsAncillarySummaryCardFragment = ancillarySummaryCard.getFlightsAncillarySummaryCardFragment()) == null || (ancillaryCard = flightsAncillarySummaryCardFragment.getAncillaryCard()) == null || (flightsAncillaryCardFragment = ancillaryCard.getFlightsAncillaryCardFragment()) == null || (action = flightsAncillaryCardFragment.getAction()) == null || (flightsDialogTriggerFragment = action.getFlightsDialogTriggerFragment()) == null) ? null : flightsDialogTriggerFragment.getTrigger();
        if (trigger != null && (flightsActionButtonFragment = trigger.getFlightsActionButtonFragment()) != null) {
            return new AncillaryAction(flightsActionButtonFragment.getPrimary(), flightsActionButtonFragment.getAccessibility(), EnumC61864b.f246009d);
        }
        if (trigger == null || (flightsActionLinkFragment = trigger.getFlightsActionLinkFragment()) == null) {
            return null;
        }
        return new AncillaryAction(flightsActionLinkFragment.getPrimary(), flightsActionLinkFragment.getAccessibility(), EnumC61864b.f246010e);
    }

    @NotNull
    /* renamed from: c */
    public static final AncillaryText m193016c(@NotNull AndroidFlightsAncillarySummaryLoadedQuery.Data data) {
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment;
        List<FlightsAncillarySummaryCardFragment.ErrorMessage> listM141180d;
        FlightsAncillarySummaryCardFragment.ErrorMessage errorMessage;
        FlightsAncillaryErrorMessageFragment flightsAncillaryErrorMessageFragment;
        FlightsAncillaryErrorMessageFragment.Message message;
        EGDSTextFragment eGDSTextFragment;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        EGDSStylizedTextFragment eGDSStylizedTextFragment = (ancillarySummaryCard == null || (flightsAncillarySummaryCardFragment = ancillarySummaryCard.getFlightsAncillarySummaryCardFragment()) == null || (listM141180d = flightsAncillarySummaryCardFragment.m141180d()) == null || (errorMessage = (FlightsAncillarySummaryCardFragment.ErrorMessage) CollectionsKt.firstOrNull(listM141180d)) == null || (flightsAncillaryErrorMessageFragment = errorMessage.getFlightsAncillaryErrorMessageFragment()) == null || (message = flightsAncillaryErrorMessageFragment.getMessage()) == null || (eGDSTextFragment = message.getEGDSTextFragment()) == null) ? null : eGDSTextFragment.getEGDSStylizedTextFragment();
        return new AncillaryText(eGDSStylizedTextFragment != null ? eGDSStylizedTextFragment.getText() : null, eGDSStylizedTextFragment != null ? eGDSStylizedTextFragment.getAccessibility() : null);
    }

    @NotNull
    /* renamed from: d */
    public static final AncillaryCardSectionSectionData m193017d(@NotNull AndroidFlightsAncillarySummaryLoadedQuery.Data data) {
        EGDSExpandoPeekFragment.ExpandAnalytics expandAnalytics;
        FlightsAncillaryCardFragment.ExpandToggle expandToggle;
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment;
        FlightsAncillarySummaryCardFragment.AncillaryCard ancillaryCard;
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment2;
        FlightsAncillarySummaryCardFragment.AncillaryCard ancillaryCard2;
        FlightsAncillaryCardFragment flightsAncillaryCardFragment;
        FlightsAncillaryCardFragment.Content content;
        FlightsCategorizedListFragment flightsCategorizedListFragment;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ArrayList arrayList = new ArrayList();
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        ClientSideAnalytics clientSideAnalyticsM193029p = null;
        List<FlightsCategorizedListFragment.Section> listM141811a = (ancillarySummaryCard == null || (flightsAncillarySummaryCardFragment2 = ancillarySummaryCard.getFlightsAncillarySummaryCardFragment()) == null || (ancillaryCard2 = flightsAncillarySummaryCardFragment2.getAncillaryCard()) == null || (flightsAncillaryCardFragment = ancillaryCard2.getFlightsAncillaryCardFragment()) == null || (content = flightsAncillaryCardFragment.getContent()) == null || (flightsCategorizedListFragment = content.getFlightsCategorizedListFragment()) == null) ? null : flightsCategorizedListFragment.m141811a();
        if (listM141811a != null) {
            Iterator<T> it = listM141811a.iterator();
            while (it.hasNext()) {
                FlightsCategorizedListSectionFragment flightsCategorizedListSectionFragment = ((FlightsCategorizedListFragment.Section) it.next()).getFlightsCategorizedListSectionFragment();
                String heading = flightsCategorizedListSectionFragment.getHeading();
                List<String> listM140381b = flightsCategorizedListSectionFragment.m140381b();
                String str = listM140381b != null ? (String) CollectionsKt.firstOrNull(listM140381b) : null;
                ArrayList arrayList2 = new ArrayList();
                String flightsCategorizedListSectionA11yMessage = flightsCategorizedListSectionFragment.getFlightsCategorizedListSectionA11yMessage();
                Iterator<T> it4 = flightsCategorizedListSectionFragment.m140385f().iterator();
                while (it4.hasNext()) {
                    arrayList2.add(m193024k((FlightsCategorizedListSectionFragment.Item) it4.next()));
                }
                arrayList.add(new AncillaryCardSection(heading, flightsCategorizedListSectionA11yMessage, arrayList2, str));
            }
        }
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard2 = data.getFlightsAncillary().getAncillarySummaryCard();
        FlightsAncillaryCardFragment flightsAncillaryCardFragment2 = (ancillarySummaryCard2 == null || (flightsAncillarySummaryCardFragment = ancillarySummaryCard2.getFlightsAncillarySummaryCardFragment()) == null || (ancillaryCard = flightsAncillarySummaryCardFragment.getAncillaryCard()) == null) ? null : ancillaryCard.getFlightsAncillaryCardFragment();
        EGDSExpandoPeekFragment eGDSExpandoPeekFragment = (flightsAncillaryCardFragment2 == null || (expandToggle = flightsAncillaryCardFragment2.getExpandToggle()) == null) ? null : expandToggle.getEGDSExpandoPeekFragment();
        AncillaryAction ancillaryActionM193015b = m193015b(data);
        String expandedLabel = eGDSExpandoPeekFragment != null ? eGDSExpandoPeekFragment.getExpandedLabel() : null;
        String expandedAccessibilityText = eGDSExpandoPeekFragment != null ? eGDSExpandoPeekFragment.getExpandedAccessibilityText() : null;
        String collapsedLabel = eGDSExpandoPeekFragment != null ? eGDSExpandoPeekFragment.getCollapsedLabel() : null;
        String collapsedAccessibilityText = eGDSExpandoPeekFragment != null ? eGDSExpandoPeekFragment.getCollapsedAccessibilityText() : null;
        if (eGDSExpandoPeekFragment != null && (expandAnalytics = eGDSExpandoPeekFragment.getExpandAnalytics()) != null) {
            clientSideAnalyticsM193029p = m193029p(expandAnalytics);
        }
        return new AncillaryCardSectionSectionData(arrayList, new ExpandToggle(expandedLabel, expandedAccessibilityText, collapsedLabel, collapsedAccessibilityText, clientSideAnalyticsM193029p), ancillaryActionM193015b);
    }

    /* renamed from: e */
    public static final List<FlightsAncillarySummaryCardFragment.AnalyticsList> m193018e(@NotNull AndroidFlightsAncillarySummaryLoadedQuery.Data data) {
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment;
        FlightsAncillarySummaryCardFragment.Analytics analytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        if (ancillarySummaryCard == null || (flightsAncillarySummaryCardFragment = ancillarySummaryCard.getFlightsAncillarySummaryCardFragment()) == null || (analytics = flightsAncillarySummaryCardFragment.getAnalytics()) == null) {
            return null;
        }
        return analytics.m141186a();
    }

    /* renamed from: f */
    public static final d01 m193019f(@NotNull AndroidFlightsAncillarySummaryLoadedQuery.Data data) {
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        if (ancillarySummaryCard == null || (flightsAncillarySummaryCardFragment = ancillarySummaryCard.getFlightsAncillarySummaryCardFragment()) == null) {
            return null;
        }
        return flightsAncillarySummaryCardFragment.getOnDisplayAction();
    }

    /* renamed from: g */
    public static final EnumC61869g m193020g(@NotNull AndroidFlightsAncillarySummaryLoadedQuery.Data data) {
        FlightsAncillarySummaryCardFragment.AncillaryCard ancillaryCard;
        FlightsAncillaryCardFragment flightsAncillaryCardFragment;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment = ancillarySummaryCard != null ? ancillarySummaryCard.getFlightsAncillarySummaryCardFragment() : null;
        if (((flightsAncillarySummaryCardFragment == null || (ancillaryCard = flightsAncillarySummaryCardFragment.getAncillaryCard()) == null || (flightsAncillaryCardFragment = ancillaryCard.getFlightsAncillaryCardFragment()) == null) ? null : flightsAncillaryCardFragment.getContent()) == null) {
            return EnumC61869g.f246021f;
        }
        return null;
    }

    /* renamed from: h */
    public static final List<FlightsAncillarySummaryCardFragment.ErrorMessage> m193021h(@NotNull AndroidFlightsAncillarySummaryLoadedQuery.Data data) {
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        if (ancillarySummaryCard == null || (flightsAncillarySummaryCardFragment = ancillarySummaryCard.getFlightsAncillarySummaryCardFragment()) == null) {
            return null;
        }
        return flightsAncillarySummaryCardFragment.m141180d();
    }

    @NotNull
    /* renamed from: i */
    public static final EnumC61875m m193022i(@NotNull AncillaryCardSectionSectionData ancillaryCardSectionSectionData) {
        List<FlightsCategorizedListSection> listM193033b;
        Intrinsics.checkNotNullParameter(ancillaryCardSectionSectionData, "<this>");
        String expandedLabel = ancillaryCardSectionSectionData.getExpandToggle().getExpandedLabel();
        if (expandedLabel == null || expandedLabel.length() == 0 || ancillaryCardSectionSectionData.m193037c().size() < 2) {
            return EnumC61875m.f246038d;
        }
        if (ancillaryCardSectionSectionData.m193037c().size() != 2) {
            return EnumC61875m.f246039e;
        }
        AncillaryCardSection ancillaryCardSection = (AncillaryCardSection) CollectionsKt.m123365x0(ancillaryCardSectionSectionData.m193037c(), 1);
        return ((ancillaryCardSection == null || (listM193033b = ancillaryCardSection.m193033b()) == null) ? 0 : listM193033b.size()) > 5 ? EnumC61875m.f246040f : EnumC61875m.f246038d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final q22.AbstractC61876n m193023j(p714wr.EGDSSpannableTextFragment.Content r9) {
        /*
            java.lang.String r0 = r9.get__typename()
            int r1 = r0.hashCode()
            r2 = 0
            switch(r1) {
                case -1369120856: goto L72;
                case 421889126: goto L53;
                case 609118590: goto L4a;
                case 736077079: goto Le;
                default: goto Lc;
            }
        Lc:
            goto L8b
        Le:
            java.lang.String r1 = "EGDSIconText"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L18
            goto L8b
        L18:
            wr.i0 r9 = r9.getEGDSSpannableTextContentFragment()
            wr.b0 r9 = r9.getEGDSIconTextFragment()
            if (r9 == 0) goto L2d
            wr.b0$a r0 = r9.getIcon()
            if (r0 == 0) goto L2d
            re.kx r0 = r0.getIconFragment()
            goto L2e
        L2d:
            r0 = r2
        L2e:
            if (r0 == 0) goto L8b
            q22.n$a r3 = new q22.n$a
            java.lang.String r4 = r0.getId()
            java.lang.String r5 = r0.getDescription()
            md0.uh1 r6 = r0.getSize()
            md0.wh1 r7 = r0.getTheme()
            java.lang.String r8 = r9.getText()
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        L4a:
            java.lang.String r1 = "EGDSText"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5c
            goto L8b
        L53:
            java.lang.String r1 = "EGDSPlainText"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5c
            goto L8b
        L5c:
            wr.i0 r9 = r9.getEGDSSpannableTextContentFragment()
            wr.g0 r9 = r9.getEGDSPlainTextFragment()
            if (r9 == 0) goto L8b
            java.lang.String r9 = r9.getText()
            if (r9 == 0) goto L8b
            q22.n$c r0 = new q22.n$c
            r0.<init>(r9)
            return r0
        L72:
            java.lang.String r1 = "EGDSStandardLink"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L7b
            goto L8b
        L7b:
            wr.i0 r9 = r9.getEGDSSpannableTextContentFragment()
            wr.t0 r9 = r9.getEGDSStandardLinkFragment()
            if (r9 == 0) goto L8b
            q22.n$b r0 = new q22.n$b
            r0.<init>(r9)
            return r0
        L8b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q22.C61870h.m193023j(wr.k0$a):q22.n");
    }

    @NotNull
    /* renamed from: k */
    public static final FlightsCategorizedListSection m193024k(@NotNull FlightsCategorizedListSectionFragment.Item item) {
        List<EGDSSpannableTextFragment.Content> listM254452a;
        Intrinsics.checkNotNullParameter(item, "<this>");
        EGDSSpannableTextFragment eGDSSpannableTextFragment = item.getFlightsCategorizedListItemFragment().getPrimary().getEGDSSpannableTextFragment();
        FlightsCategorizedListItemFragment.SecondaryContent secondaryContent = item.getFlightsCategorizedListItemFragment().getSecondaryContent();
        EGDSSpannableTextFragment eGDSSpannableTextFragment2 = secondaryContent != null ? secondaryContent.getEGDSSpannableTextFragment() : null;
        FlightsCategorizedListItemFragment.TertiaryContent tertiaryContent = item.getFlightsCategorizedListItemFragment().getTertiaryContent();
        FlightsEgdsStylizedText flightsEgdsStylizedText = tertiaryContent != null ? tertiaryContent.getFlightsEgdsStylizedText() : null;
        String tertiary = item.getFlightsCategorizedListItemFragment().getTertiary();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = eGDSSpannableTextFragment.m254452a().iterator();
        while (it.hasNext()) {
            arrayList.add(m193023j((EGDSSpannableTextFragment.Content) it.next()));
        }
        if (eGDSSpannableTextFragment2 != null && (listM254452a = eGDSSpannableTextFragment2.m254452a()) != null) {
            Iterator<T> it4 = listM254452a.iterator();
            while (it4.hasNext()) {
                arrayList2.add(m193023j((EGDSSpannableTextFragment.Content) it4.next()));
            }
        }
        return new FlightsCategorizedListSection(arrayList, arrayList2, tertiary, flightsEgdsStylizedText);
    }

    /* renamed from: l */
    public static final String m193025l(@NotNull InterfaceC53426d3<? extends AbstractC76863d<AndroidFlightsAncillarySummaryLoadedQuery.Data>> interfaceC53426d3) {
        AndroidFlightsAncillarySummaryLoadedQuery.FlightsAncillary flightsAncillary;
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard;
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment;
        FlightsAncillarySummaryCardFragment.AncillaryCard ancillaryCard;
        FlightsAncillaryCardFragment flightsAncillaryCardFragment;
        FlightsAncillaryCardFragment.HighlightMessage highlightMessage;
        EGDSTextFragment eGDSTextFragment;
        EGDSHeadingFragment eGDSHeadingFragment;
        Intrinsics.checkNotNullParameter(interfaceC53426d3, "<this>");
        AndroidFlightsAncillarySummaryLoadedQuery.Data dataMo240752a = interfaceC53426d3.getValue().mo240752a();
        if (dataMo240752a == null || (flightsAncillary = dataMo240752a.getFlightsAncillary()) == null || (ancillarySummaryCard = flightsAncillary.getAncillarySummaryCard()) == null || (flightsAncillarySummaryCardFragment = ancillarySummaryCard.getFlightsAncillarySummaryCardFragment()) == null || (ancillaryCard = flightsAncillarySummaryCardFragment.getAncillaryCard()) == null || (flightsAncillaryCardFragment = ancillaryCard.getFlightsAncillaryCardFragment()) == null || (highlightMessage = flightsAncillaryCardFragment.getHighlightMessage()) == null || (eGDSTextFragment = highlightMessage.getEGDSTextFragment()) == null || (eGDSHeadingFragment = eGDSTextFragment.getEGDSHeadingFragment()) == null) {
            return null;
        }
        return eGDSHeadingFragment.getText();
    }

    /* renamed from: m */
    public static final String m193026m(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.Data data) {
        AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsAncillarySummaryCardLoading onFlightsAncillarySummaryCardLoading;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidFlightsAncillarySummaryLoadingQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        if (ancillarySummaryCard == null || (onFlightsAncillarySummaryCardLoading = ancillarySummaryCard.getOnFlightsAncillarySummaryCardLoading()) == null) {
            return null;
        }
        return onFlightsAncillarySummaryCardLoading.getHeading();
    }

    /* renamed from: n */
    public static final boolean m193027n(@NotNull AndroidFlightsAncillarySummaryLoadedQuery.Data data) {
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment;
        FlightsAncillarySummaryCardFragment.AncillaryCard ancillaryCard;
        FlightsAncillaryCardFragment flightsAncillaryCardFragment;
        FlightsAncillaryCardFragment.Action action;
        FlightsDialogTriggerFragment flightsDialogTriggerFragment;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        return ((ancillarySummaryCard == null || (flightsAncillarySummaryCardFragment = ancillarySummaryCard.getFlightsAncillarySummaryCardFragment()) == null || (ancillaryCard = flightsAncillarySummaryCardFragment.getAncillaryCard()) == null || (flightsAncillaryCardFragment = ancillaryCard.getFlightsAncillaryCardFragment()) == null || (action = flightsAncillaryCardFragment.getAction()) == null || (flightsDialogTriggerFragment = action.getFlightsDialogTriggerFragment()) == null) ? null : flightsDialogTriggerFragment.getDialogId()) == j31.f193381t;
    }

    @NotNull
    /* renamed from: o */
    public static final FlightsCategorizedListSection m193028o(@NotNull FlightsCategorizedListSection flightsCategorizedListSection, boolean z14) {
        Intrinsics.checkNotNullParameter(flightsCategorizedListSection, "<this>");
        List<FlightsCategorizedListSection.Item> listM253647h = flightsCategorizedListSection.m253647h();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM253647h, 10));
        Iterator<T> it = listM253647h.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            FlightsCategorizedListSection.Item item = (FlightsCategorizedListSection.Item) it.next();
            arrayList.add(FlightsCategorizedListSection.Item.m253649b(item, null, FlightsCategorizedListItem.m255132b(item.getFlightsCategorizedListItem(), null, null, null, null, null, null, null, null, MFADialogViewModel.CHALLENGE, null), 1, null));
        }
        return FlightsCategorizedListSection.m253640b(flightsCategorizedListSection, null, null, null, z14 ? null : flightsCategorizedListSection.getHeading(), null, arrayList, null, 87, null);
    }

    /* renamed from: p */
    public static final ClientSideAnalytics m193029p(EGDSExpandoPeekFragment.ExpandAnalytics expandAnalytics) {
        return new ClientSideAnalytics(expandAnalytics.getLinkName(), expandAnalytics.getReferrerId(), null);
    }

    @NotNull
    /* renamed from: q */
    public static final C62959d m193030q(@NotNull AbstractC61876n.FlightsAncillaryIcon flightsAncillaryIcon, uh1 uh1Var) {
        Intrinsics.checkNotNullParameter(flightsAncillaryIcon, "<this>");
        String id4 = flightsAncillaryIcon.getId();
        if (!C41405k.m130413P(id4, "icon__", false, 2, null)) {
            id4 = null;
        }
        if (id4 == null) {
            id4 = "icon__" + flightsAncillaryIcon.getId();
        }
        String str = id4;
        String description = flightsAncillaryIcon.getDescription();
        if (uh1Var == null) {
            uh1Var = uh1.MEDIUM;
        }
        return new C62959d(str, description, uh1Var, null, null, null, 56, null);
    }

    @NotNull
    /* renamed from: r */
    public static final EgdsStandardLink m193031r(@NotNull EGDSStandardLinkFragment eGDSStandardLinkFragment) {
        IconFragment iconFragment;
        Intrinsics.checkNotNullParameter(eGDSStandardLinkFragment, "<this>");
        String text = eGDSStandardLinkFragment.getText();
        hn0 size = eGDSStandardLinkFragment.getSize();
        vm0 iconPosition = eGDSStandardLinkFragment.getIconPosition();
        EgdsStandardLink.LinkIcon linkIcon = null;
        EgdsStandardLink.LinkAction linkAction = new EgdsStandardLink.LinkAction("", new UiLinkAction(eGDSStandardLinkFragment.getAction().getActionFragment().getAccessibility(), new UiLinkAction.Resource("", new Uri("", eGDSStandardLinkFragment.getAction().getActionFragment().getResource().getValue(), null, null, null, null)), eGDSStandardLinkFragment.getAction().getActionFragment().getTarget(), new UiLinkAction.Analytics("", new ClientSideAnalytics(eGDSStandardLinkFragment.getAction().getActionFragment().getAnalytics().getLinkName(), eGDSStandardLinkFragment.getAction().getActionFragment().getAnalytics().getReferrerId(), null))));
        EGDSStandardLinkFragment.StandardLinkIcon standardLinkIcon = eGDSStandardLinkFragment.getStandardLinkIcon();
        if (standardLinkIcon != null && (iconFragment = standardLinkIcon.getIconFragment()) != null) {
            linkIcon = new EgdsStandardLink.LinkIcon("", new Icon(iconFragment.getId(), iconFragment.getDescription(), iconFragment.getSize(), iconFragment.getToken(), iconFragment.getTheme(), iconFragment.getTitle(), iconFragment.getSpotLight()));
        }
        return new EgdsStandardLink(text, false, size, iconPosition, linkIcon, linkAction);
    }
}
