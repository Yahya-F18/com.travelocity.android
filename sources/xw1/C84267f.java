package xw1;

import ax1.DealGroupButtonData;
import ax1.DealGroupHeaderData;
import ax1.DealGroupNavigationButtonData;
import ax1.DealsFlightOfferCardData;
import ax1.DealsUnavailableCardData;
import ck.DealsShoppingNavigateToURI;
import ck.DealsShoppingProductJoinListContainer;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cx1.C20917d;
import cx1.EnumC20916c;
import cx1.FlightDurationSection;
import cx1.FlightPriceSection;
import ge.EgdsBadge;
import ge.EgdsBasicSectionHeading;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import ge.EgdsTextSection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p319ih.DealDiscoveryShoppingNavigateToURI;
import p319ih.DealsFilterButton;
import p319ih.DealsFlightOfferCardFragment;
import p319ih.DealsGroupFragment;
import p319ih.DealsNavigationButton;
import p319ih.DealsTimeLine;
import p319ih.DealsUnavailableCardFragment;
import p415lq.FlightShoppingDurationTimelineSideSection;

/* compiled from: DealFlightGroupResponseMapper.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0012\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0000¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lih/e0;", "Lax1/p;", "e", "(Lih/e0;)Lax1/p;", "Lcx1/b;", "d", "(Lih/e0;)Lcx1/b;", "Lcx1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lih/e0;)Lcx1/d;", "", "actionId", "Lck/p$a;", "b", "(Lih/e0;Ljava/lang/String;)Lck/p$a;", "action", "Lkotlin/Pair;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lck/p$a;)Lkotlin/Pair;", "Lih/r0;", "Lax1/c;", "g", "(Lih/r0;)Lax1/c;", "Lax1/b;", PhoneLaunchActivity.TAG, "(Lih/r0;)Lax1/b;", "Lax1/e;", "h", "(Lih/r0;)Lax1/e;", "Lih/u1;", "Lax1/v;", "i", "(Lih/u1;)Lax1/v;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xw1.f */
/* loaded from: classes18.dex */
public final class C84267f {
    /* renamed from: a */
    public static final Pair<String, ClientSideAnalytics> m265172a(@NotNull DealsShoppingProductJoinListContainer.Action action) {
        DealsShoppingNavigateToURI dealsShoppingNavigateToURI;
        Intrinsics.checkNotNullParameter(action, "action");
        DealsShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI = action.getOnShoppingNavigateToURI();
        if (onShoppingNavigateToURI == null || (dealsShoppingNavigateToURI = onShoppingNavigateToURI.getDealsShoppingNavigateToURI()) == null) {
            return null;
        }
        DealsShoppingNavigateToURI.OnHttpURI onHttpURI = dealsShoppingNavigateToURI.getResource().getOnHttpURI();
        return new Pair<>(onHttpURI != null ? onHttpURI.getValue() : null, dealsShoppingNavigateToURI.getAnalytics().getClientSideAnalytics());
    }

    /* renamed from: b */
    public static final DealsShoppingProductJoinListContainer.Action m265173b(@NotNull DealsFlightOfferCardFragment dealsFlightOfferCardFragment, @NotNull String actionId) {
        DealsShoppingNavigateToURI dealsShoppingNavigateToURI;
        Intrinsics.checkNotNullParameter(dealsFlightOfferCardFragment, "<this>");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        List<DealsShoppingProductJoinListContainer.Action> listM34105a = dealsFlightOfferCardFragment.getShoppingJoinListContainer().getDealsShoppingProductJoinListContainer().m34105a();
        Object obj = null;
        if (listM34105a == null) {
            return null;
        }
        Iterator<T> it = listM34105a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DealsShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI = ((DealsShoppingProductJoinListContainer.Action) next).getOnShoppingNavigateToURI();
            if (Intrinsics.m123810e((onShoppingNavigateToURI == null || (dealsShoppingNavigateToURI = onShoppingNavigateToURI.getDealsShoppingNavigateToURI()) == null) ? null : dealsShoppingNavigateToURI.getActionId(), actionId)) {
                obj = next;
                break;
            }
        }
        return (DealsShoppingProductJoinListContainer.Action) obj;
    }

    /* renamed from: c */
    public static final C20917d m265174c(@NotNull DealsFlightOfferCardFragment dealsFlightOfferCardFragment) {
        EgdsTextSection egdsTextSection;
        List<EgdsTextSection.Content> listM87872a;
        Intrinsics.checkNotNullParameter(dealsFlightOfferCardFragment, "<this>");
        DealsTimeLine dealsTimeLine = dealsFlightOfferCardFragment.getTimeline().getDealsTimeLine();
        ArrayList arrayList = null;
        if (dealsTimeLine == null) {
            return null;
        }
        String primary = dealsTimeLine.getStart().getFlightShoppingDurationTimelineSideSection().getPrimary();
        FlightShoppingDurationTimelineSideSection.Secondary secondary = dealsTimeLine.getStart().getFlightShoppingDurationTimelineSideSection().getSecondary();
        String shortMessage = secondary != null ? secondary.getShortMessage() : null;
        if (shortMessage == null) {
            shortMessage = "";
        }
        FlightDurationSection flightDurationSection = new FlightDurationSection(primary, shortMessage);
        String primary2 = dealsTimeLine.getEnd().getFlightShoppingDurationTimelineSideSection().getPrimary();
        FlightShoppingDurationTimelineSideSection.Secondary secondary2 = dealsTimeLine.getEnd().getFlightShoppingDurationTimelineSideSection().getSecondary();
        String shortMessage2 = secondary2 != null ? secondary2.getShortMessage() : null;
        FlightDurationSection flightDurationSection2 = new FlightDurationSection(primary2, shortMessage2 != null ? shortMessage2 : "");
        DealsTimeLine.PrimaryMessage primaryMessage = dealsTimeLine.getPrimaryMessage();
        EgdsStylizedText egdsStylizedText = primaryMessage != null ? primaryMessage.getEgdsStylizedText() : null;
        DealsTimeLine.SecondaryMessage secondaryMessage = dealsTimeLine.getSecondaryMessage();
        if (secondaryMessage != null && (egdsTextSection = secondaryMessage.getEgdsTextSection()) != null && (listM87872a = egdsTextSection.m87872a()) != null) {
            arrayList = new ArrayList();
            Iterator<T> it = listM87872a.iterator();
            while (it.hasNext()) {
                EgdsStylizedText egdsStylizedText2 = ((EgdsTextSection.Content) it.next()).getEgdsTextWrapper().getEgdsStylizedText();
                if (egdsStylizedText2 != null) {
                    arrayList.add(egdsStylizedText2);
                }
            }
        }
        return new C20917d(flightDurationSection, flightDurationSection2, egdsStylizedText, arrayList, dealsTimeLine.getStops(), EnumC20916c.valueOf(dealsTimeLine.getTheme().name()));
    }

    @NotNull
    /* renamed from: d */
    public static final FlightPriceSection m265175d(@NotNull DealsFlightOfferCardFragment dealsFlightOfferCardFragment) {
        EgdsStylizedText egdsStylizedText;
        Intrinsics.checkNotNullParameter(dealsFlightOfferCardFragment, "<this>");
        String text = dealsFlightOfferCardFragment.getPriceSection().getMainPrice().getEgdsStylizedText().getText();
        DealsFlightOfferCardFragment.SecondaryText secondaryText = dealsFlightOfferCardFragment.getPriceSection().getSecondaryText();
        return new FlightPriceSection(text, (secondaryText == null || (egdsStylizedText = secondaryText.getEgdsStylizedText()) == null) ? null : EgdsStylizedText.m87431b(egdsStylizedText, null, null, null, "100", 7, null));
    }

    @NotNull
    /* renamed from: e */
    public static final DealsFlightOfferCardData m265176e(@NotNull DealsFlightOfferCardFragment dealsFlightOfferCardFragment) {
        EgdsBadge egdsBadge;
        Intrinsics.checkNotNullParameter(dealsFlightOfferCardFragment, "<this>");
        DealsFlightOfferCardFragment.Badge badge = dealsFlightOfferCardFragment.getBadge();
        EgdsStandardBadge egdsStandardBadge = (badge == null || (egdsBadge = badge.getEgdsBadge()) == null) ? null : egdsBadge.getEgdsStandardBadge();
        EgdsBasicSectionHeading egdsBasicSectionHeading = dealsFlightOfferCardFragment.getCarrier().getEgdsBasicSectionHeading();
        String text = dealsFlightOfferCardFragment.getDates().getEgdsStylizedText().getText();
        EgdsStylizedText egdsStylizedText = dealsFlightOfferCardFragment.getFooter().getEgdsStylizedText();
        FlightPriceSection flightPriceSectionM265175d = m265175d(dealsFlightOfferCardFragment);
        C20917d c20917dM265174c = m265174c(dealsFlightOfferCardFragment);
        List<DealsFlightOfferCardFragment.OnClickAnalytic> listM102866g = dealsFlightOfferCardFragment.m102866g();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM102866g, 10));
        Iterator<T> it = listM102866g.iterator();
        while (it.hasNext()) {
            arrayList.add(((DealsFlightOfferCardFragment.OnClickAnalytic) it.next()).getClientSideAnalytics());
        }
        DealsShoppingProductJoinListContainer.Action actionM265173b = m265173b(dealsFlightOfferCardFragment, dealsFlightOfferCardFragment.getClickActionId());
        Pair<String, ClientSideAnalytics> pairM265172a = actionM265173b != null ? m265172a(actionM265173b) : null;
        return new DealsFlightOfferCardData(egdsStandardBadge, egdsBasicSectionHeading, text, pairM265172a != null ? pairM265172a.m122970e() : null, egdsStylizedText, flightPriceSectionM265175d, c20917dM265174c, dealsFlightOfferCardFragment.getAccessibilityLabel(), arrayList);
    }

    /* renamed from: f */
    public static final DealGroupButtonData m265177f(@NotNull DealsGroupFragment dealsGroupFragment) {
        DealsFilterButton dealsFilterButton;
        String text;
        Intrinsics.checkNotNullParameter(dealsGroupFragment, "<this>");
        DealsGroupFragment.Button button = dealsGroupFragment.getButton();
        if (button == null || (dealsFilterButton = button.getDealsFilterButton()) == null || (text = dealsFilterButton.getText()) == null || text.length() == 0) {
            return null;
        }
        String text2 = dealsFilterButton.getText();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM265200b = C84270i.m265200b(dealsFilterButton.getSearchCriteria().getDealsShoppingSearchCriteria());
        List<DealsFilterButton.OnClickAnalytic> listM103085c = dealsFilterButton.m103085c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM103085c, 10));
        Iterator<T> it = listM103085c.iterator();
        while (it.hasNext()) {
            arrayList.add(((DealsFilterButton.OnClickAnalytic) it.next()).getClientSideAnalytics());
        }
        return new DealGroupButtonData(text2, shoppingSearchCriteriaInputM265200b, arrayList);
    }

    /* renamed from: g */
    public static final DealGroupHeaderData m265178g(@NotNull DealsGroupFragment dealsGroupFragment) {
        DealsGroupFragment.Title title;
        Intrinsics.checkNotNullParameter(dealsGroupFragment, "<this>");
        DealsGroupFragment.HeadingSection headingSection = dealsGroupFragment.getHeadingSection();
        if (headingSection == null || (title = headingSection.getTitle()) == null) {
            return null;
        }
        return new DealGroupHeaderData(title.getText());
    }

    /* renamed from: h */
    public static final DealGroupNavigationButtonData m265179h(@NotNull DealsGroupFragment dealsGroupFragment) {
        DealsNavigationButton dealsNavigationButton;
        DealDiscoveryShoppingNavigateToURI.Resource resource;
        DealDiscoveryShoppingNavigateToURI.OnHttpURI onHttpURI;
        Intrinsics.checkNotNullParameter(dealsGroupFragment, "<this>");
        DealsGroupFragment.Button button = dealsGroupFragment.getButton();
        String value = null;
        if (button != null && (dealsNavigationButton = button.getDealsNavigationButton()) != null) {
            String text = dealsNavigationButton.getText();
            if (text == null || text.length() == 0 || dealsNavigationButton.getAction().getDealDiscoveryShoppingNavigateToURI() == null) {
                dealsNavigationButton = null;
            }
            if (dealsNavigationButton != null && dealsNavigationButton.getText() != null) {
                String text2 = dealsNavigationButton.getText();
                DealDiscoveryShoppingNavigateToURI dealDiscoveryShoppingNavigateToURI = dealsNavigationButton.getAction().getDealDiscoveryShoppingNavigateToURI();
                if (dealDiscoveryShoppingNavigateToURI != null && (resource = dealDiscoveryShoppingNavigateToURI.getResource()) != null && (onHttpURI = resource.getOnHttpURI()) != null) {
                    value = onHttpURI.getValue();
                }
                if (value == null) {
                    value = "";
                }
                List<DealsNavigationButton.OnClickAnalytic> listM102911c = dealsNavigationButton.m102911c();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM102911c, 10));
                Iterator<T> it = listM102911c.iterator();
                while (it.hasNext()) {
                    arrayList.add(((DealsNavigationButton.OnClickAnalytic) it.next()).getClientSideAnalytics());
                }
                return new DealGroupNavigationButtonData(text2, value, arrayList, dealsNavigationButton.getAccessibility());
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: i */
    public static final DealsUnavailableCardData m265180i(@NotNull DealsUnavailableCardFragment dealsUnavailableCardFragment) {
        Intrinsics.checkNotNullParameter(dealsUnavailableCardFragment, "<this>");
        return new DealsUnavailableCardData(dealsUnavailableCardFragment.getText().getEgdsStylizedText());
    }
}
