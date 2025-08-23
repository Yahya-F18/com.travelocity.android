package c52;

import as.EGDSTextStandardListItemFragment;
import c32.FlightEGDSImageRemoteData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBulletedList;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsTextList;
import ge.EgdsTextStandardListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l62.FlightsSplitTicketMessageData;
import l62.SheetContent;
import md0.qq0;
import md0.uh1;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p452nq.FlightsJourneySummaryLoadingQuery;
import p517pq.FlightsBargainFareLoadingFragment;
import p517pq.FlightsStandardFareLoadingFragment;
import p517pq.JourneySummaryHeaders;
import p603sq.FlightsOneClickFareUpgradeLoadedQuery;
import p603sq.FlightsOneClickFareUpgradeLoadingQuery;
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import p650uq.OCUSplitTicketBannerFragment;
import p650uq.SplitTicketSheetActionContent;
import p650uq.SplitTicketSheetFragment;

/* compiled from: FlightsJourneySummaryHeadingData.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010 \u001a\u00020\u001c*\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!\u001a\u0013\u0010$\u001a\u00020#*\u00020\"H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lnq/b$b;", "", "Lc52/d;", "i", "(Lnq/b$b;)Ljava/util/List;", "Lpq/w0;", "h", "(Lpq/w0;)Lc52/d;", "Lpq/w0$b;", "Lc32/b;", "g", "(Lpq/w0$b;)Lc32/b;", "Lsq/b$c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsq/b$c;)Z", "Lge/n7;", "Lke/l;", "b", "(Lge/n7;)Lke/l;", "Lsq/a$d;", "Ll62/i;", "j", "(Lsq/a$d;)Ll62/i;", "Luq/d1$c;", "Lge/n7$b;", "e", "(Luq/d1$c;)Lge/n7$b;", "Lge/ha;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/ha;", "Luq/l1$c;", PhoneLaunchActivity.TAG, "(Luq/l1$c;)Lge/ha;", "Luq/l1$b;", "Lge/j1$a;", "d", "(Luq/l1$b;)Lge/j1$a;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c52.e */
/* loaded from: classes19.dex */
public final class C7525e {
    /* renamed from: a */
    public static final EgdsTextList m31473a() {
        return new EgdsTextList("", null, null, null);
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m31474b(@NotNull EgdsSpannableText egdsSpannableText) {
        Object next;
        EgdsInlineLink egdsInlineLink;
        EgdsInlineLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        Intrinsics.checkNotNullParameter(egdsSpannableText, "<this>");
        Iterator<T> it = egdsSpannableText.m87961d().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EgdsSpannableText.InlineContent) next).getEgdsInlineLink() != null) {
                break;
            }
        }
        EgdsSpannableText.InlineContent inlineContent = (EgdsSpannableText.InlineContent) next;
        if (inlineContent == null || (egdsInlineLink = inlineContent.getEgdsInlineLink()) == null || (linkAction = egdsInlineLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: c */
    public static final boolean m31475c(@NotNull FlightsOneClickFareUpgradeLoadingQuery.FlightsDetail flightsDetail) {
        FlightsOneClickFareUpgradeLoadingQuery.OnFlightsOneClickFareUpgradeCardLoading onFlightsOneClickFareUpgradeCardLoading;
        Boolean isSplitTicketBannerAvailable;
        Intrinsics.checkNotNullParameter(flightsDetail, "<this>");
        FlightsOneClickFareUpgradeLoadingQuery.FlightsOneClickFareUpgrade flightsOneClickFareUpgrade = flightsDetail.getFlightsOneClickFareUpgrade();
        if (flightsOneClickFareUpgrade == null || (onFlightsOneClickFareUpgradeCardLoading = flightsOneClickFareUpgrade.getOnFlightsOneClickFareUpgradeCardLoading()) == null || (isSplitTicketBannerAvailable = onFlightsOneClickFareUpgradeCardLoading.getIsSplitTicketBannerAvailable()) == null) {
            return false;
        }
        return isSplitTicketBannerAvailable.booleanValue();
    }

    /* renamed from: d */
    public static final EgdsBulletedList.ListItem m31476d(SplitTicketSheetActionContent.ListItem listItem) {
        String str = listItem.get__typename();
        EGDSTextStandardListItemFragment eGDSTextStandardListItemFragment = listItem.getEGDSTextListItemFragment().getEGDSTextStandardListItemFragment();
        String text = eGDSTextStandardListItemFragment != null ? eGDSTextStandardListItemFragment.getText() : null;
        if (text == null) {
            text = "";
        }
        return new EgdsBulletedList.ListItem(str, new EgdsTextStandardListItem(text, null, null, null));
    }

    /* renamed from: e */
    public static final EgdsSpannableText.InlineContent m31477e(OCUSplitTicketBannerFragment.InlineContent inlineContent) {
        return new EgdsSpannableText.InlineContent(inlineContent.get__typename(), null, inlineContent.getEgdsPlainText(), null, null, inlineContent.getEgdsInlineLink(), null);
    }

    /* renamed from: f */
    public static final EgdsTextList m31478f(SplitTicketSheetActionContent.Messages messages) {
        qq0 size;
        String str = messages.get__typename();
        SplitTicketSheetActionContent.OnEGDSBulletedList onEGDSBulletedList = messages.getOnEGDSBulletedList();
        List<SplitTicketSheetActionContent.ListItem> listM238607a = onEGDSBulletedList != null ? onEGDSBulletedList.m238607a() : null;
        if (listM238607a == null) {
            listM238607a = C41063f.m123527n();
        }
        List<SplitTicketSheetActionContent.ListItem> list = listM238607a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m31476d((SplitTicketSheetActionContent.ListItem) it.next()));
        }
        SplitTicketSheetActionContent.OnEGDSBulletedList onEGDSBulletedList2 = messages.getOnEGDSBulletedList();
        if (onEGDSBulletedList2 == null || (size = onEGDSBulletedList2.getSize()) == null) {
            size = qq0.f198549h;
        }
        return new EgdsTextList(str, null, new EgdsBulletedList(null, size, arrayList, "EGDSBulletedList"), null);
    }

    /* renamed from: g */
    public static final FlightEGDSImageRemoteData m31479g(@NotNull JourneySummaryHeaders.FlightsJourneySubheadingMark flightsJourneySubheadingMark) {
        Intrinsics.checkNotNullParameter(flightsJourneySubheadingMark, "<this>");
        JourneySummaryHeaders.Url url = flightsJourneySubheadingMark.getUrl();
        if (url == null) {
            return null;
        }
        String value = url.getValue();
        String size = flightsJourneySubheadingMark.getSize();
        if (size == null) {
            size = uh1.EXTRA_SMALL.getRawValue();
        }
        return new FlightEGDSImageRemoteData(value, size, null, 4, null);
    }

    /* renamed from: h */
    public static final FlightsJourneySummaryHeadingData m31480h(JourneySummaryHeaders journeySummaryHeaders) {
        EgdsPlainText egdsPlainText;
        if (journeySummaryHeaders == null) {
            return null;
        }
        String heading = journeySummaryHeaders.getHeading();
        JourneySummaryHeaders.FlightsJourneyDate flightsJourneyDate = journeySummaryHeaders.getFlightsJourneyDate();
        String text = (flightsJourneyDate == null || (egdsPlainText = flightsJourneyDate.getEgdsPlainText()) == null) ? null : egdsPlainText.getText();
        String flightsJourneySubheading = journeySummaryHeaders.getFlightsJourneySubheading();
        JourneySummaryHeaders.FlightsJourneySubheadingMark flightsJourneySubheadingMark = journeySummaryHeaders.getFlightsJourneySubheadingMark();
        FlightEGDSImageRemoteData flightEGDSImageRemoteDataM31479g = flightsJourneySubheadingMark != null ? m31479g(flightsJourneySubheadingMark) : null;
        JourneySummaryHeaders.JourneyDurationAndStopsSubheading journeyDurationAndStopsSubheading = journeySummaryHeaders.getJourneyDurationAndStopsSubheading();
        String text2 = journeyDurationAndStopsSubheading != null ? journeyDurationAndStopsSubheading.getText() : null;
        JourneySummaryHeaders.JourneyDurationAndStopsSubheading journeyDurationAndStopsSubheading2 = journeySummaryHeaders.getJourneyDurationAndStopsSubheading();
        return new FlightsJourneySummaryHeadingData(heading, text, flightsJourneySubheading, flightEGDSImageRemoteDataM31479g, text2, journeyDurationAndStopsSubheading2 != null ? journeyDurationAndStopsSubheading2.getAccessibilityMessage() : null, null, journeySummaryHeaders.getHeadingAccessibilityMessage(), 64, null);
    }

    /* renamed from: i */
    public static final List<FlightsJourneySummaryHeadingData> m31481i(@NotNull FlightsJourneySummaryLoadingQuery.Data data) {
        List<FlightsJourneySummaryLoadingQuery.FlightsSelectedJourneyDetail> listM174286a;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ArrayList arrayList = new ArrayList();
        FlightsJourneySummaryLoadingQuery.FlightsSelectedJourneyInformation flightsSelectedJourneyInformation = data.getFlightsDetail().getFlightsSelectedJourneyInformation();
        if (flightsSelectedJourneyInformation != null && (listM174286a = flightsSelectedJourneyInformation.m174286a()) != null) {
            for (FlightsJourneySummaryLoadingQuery.FlightsSelectedJourneyDetail flightsSelectedJourneyDetail : listM174286a) {
                FlightsStandardFareLoadingFragment flightsStandardFareLoadingFragment = flightsSelectedJourneyDetail.getFlightsStandardFareLoadingFragment();
                if (flightsStandardFareLoadingFragment != null) {
                    List<FlightsStandardFareLoadingFragment.JourneyHighlight> listM190111a = flightsStandardFareLoadingFragment.m190111a();
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM190111a, 10));
                    Iterator<T> it = listM190111a.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(m31480h(((FlightsStandardFareLoadingFragment.JourneyHighlight) it.next()).getStandardOfferJourneyHighlights().getFlightsJourneyHeaders().getJourneySummaryHeaders()));
                    }
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        arrayList.add((FlightsJourneySummaryHeadingData) it4.next());
                    }
                } else {
                    FlightsBargainFareLoadingFragment flightsBargainFareLoadingFragment = flightsSelectedJourneyDetail.getFlightsBargainFareLoadingFragment();
                    if (flightsBargainFareLoadingFragment != null) {
                        List<FlightsBargainFareLoadingFragment.JourneyHighlight> listM190100a = flightsBargainFareLoadingFragment.m190100a();
                        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM190100a, 10));
                        Iterator<T> it5 = listM190100a.iterator();
                        while (it5.hasNext()) {
                            arrayList3.add(m31480h(((FlightsBargainFareLoadingFragment.JourneyHighlight) it5.next()).getBargainOfferJourneyHighlights().getFlightsJourneyHeaders().getJourneySummaryHeaders()));
                        }
                        Iterator it6 = arrayList3.iterator();
                        while (it6.hasNext()) {
                            arrayList.add((FlightsJourneySummaryHeadingData) it6.next());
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

    /* renamed from: j */
    public static final FlightsSplitTicketMessageData m31482j(@NotNull FlightsOneClickFareUpgradeLoadedQuery.FlightsOneClickFareUpgrade flightsOneClickFareUpgrade) {
        FlightsOneClickFareUpgradeLoadedFragment.HeaderSectionForSplit headerSectionForSplit;
        OCUSplitTicketBannerFragment oCUSplitTicketBannerFragment;
        EgdsTextList egdsTextListM31473a;
        SplitTicketSheetActionContent.Messages messages;
        SplitTicketSheetActionContent.Heading heading;
        Intrinsics.checkNotNullParameter(flightsOneClickFareUpgrade, "<this>");
        FlightsOneClickFareUpgradeLoadedFragment flightsOneClickFareUpgradeLoadedFragment = flightsOneClickFareUpgrade.getFlightsOneClickFareUpgradeLoadedFragment();
        ArrayList arrayList = null;
        if (flightsOneClickFareUpgradeLoadedFragment == null || (headerSectionForSplit = flightsOneClickFareUpgradeLoadedFragment.getHeaderSectionForSplit()) == null || (oCUSplitTicketBannerFragment = headerSectionForSplit.getOCUSplitTicketBannerFragment()) == null) {
            return null;
        }
        EgdsHeading egdsHeading = new EgdsHeading(oCUSplitTicketBannerFragment.getTitle().getEGDSHeadingFragment().getText(), um0.f202304k);
        String text = oCUSplitTicketBannerFragment.getDetails().getContents().getOnEGDSSpannableText().getText();
        List<OCUSplitTicketBannerFragment.InlineContent> listM238486a = oCUSplitTicketBannerFragment.getDetails().getContents().getOnEGDSSpannableText().m238486a();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM238486a, 10));
        Iterator<T> it = listM238486a.iterator();
        while (it.hasNext()) {
            arrayList2.add(m31477e((OCUSplitTicketBannerFragment.InlineContent) it.next()));
        }
        EgdsSpannableText egdsSpannableText = new EgdsSpannableText(C41063f.m123527n(), arrayList2, text);
        SplitTicketSheetActionContent splitTicketSheetActionContent = oCUSplitTicketBannerFragment.getDetails().getSheet().getSplitTicketSheetFragment().getContent().getSplitTicketSheetActionContent();
        String text2 = (splitTicketSheetActionContent == null || (heading = splitTicketSheetActionContent.getHeading()) == null) ? null : heading.getText();
        if (text2 == null) {
            text2 = "";
        }
        EgdsHeading egdsHeading2 = new EgdsHeading(text2, um0.f202304k);
        SplitTicketSheetActionContent splitTicketSheetActionContent2 = oCUSplitTicketBannerFragment.getDetails().getSheet().getSplitTicketSheetFragment().getContent().getSplitTicketSheetActionContent();
        if (splitTicketSheetActionContent2 == null || (messages = splitTicketSheetActionContent2.getMessages()) == null || (egdsTextListM31473a = m31478f(messages)) == null) {
            egdsTextListM31473a = m31473a();
        }
        EgdsTextList egdsTextList = egdsTextListM31473a;
        String closeAccessibility = oCUSplitTicketBannerFragment.getDetails().getSheet().getSplitTicketSheetFragment().getSheet().getCloseAccessibility();
        List<SplitTicketSheetFragment.DisplayAnalytic> listM238663b = oCUSplitTicketBannerFragment.getDetails().getSheet().getSplitTicketSheetFragment().m238663b();
        if (listM238663b != null) {
            List<SplitTicketSheetFragment.DisplayAnalytic> list = listM238663b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList.add(((SplitTicketSheetFragment.DisplayAnalytic) it4.next()).getFlightsClientSideAnalyticsFragment());
            }
        }
        return new FlightsSplitTicketMessageData(egdsHeading, egdsSpannableText, new SheetContent(egdsHeading2, egdsTextList, closeAccessibility, arrayList, oCUSplitTicketBannerFragment.getDetails().getSheet().getSplitTicketSheetFragment().getSheet().getCloseAnalytics().getFlightsClientSideAnalyticsFragment()));
    }
}
