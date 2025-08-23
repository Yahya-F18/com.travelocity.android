package l62;

import as.FlightsExperienceActionButtonFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import e52.AbstractC24049c;
import e52.FlightsActionAnalytics;
import ge.EgdsSpannableText;
import ge.EgdsStylizedText;
import ge.EgdsTextWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Mark;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.EnumC50792ty;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.v11;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsEgdsStylizedText;
import p415lq.FlightsPlacard;
import p452nq.FlightsSplitTicketBannerLoadedQuery;
import p650uq.FlightsJourneyInfoSectionFragment;
import p650uq.FlightsMaximumAmenitiesCount;
import p650uq.FlightsOneClickFareUpgradeCardLoadedFragment;
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import p650uq.FlightsSelectedFareSectionAmenitiesFragment;
import p650uq.FlightsSelectedFareSectionTitleFragment;
import p714wr.DnfFlightsDialogTriggerType;
import p714wr.DnfTriggerFlightsActionLink;
import p714wr.FlightsDetailsAndFaresPresentation;

/* compiled from: OneClickFareUpgradeLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0000¢\u0006\u0004\b \u0010!\u001a\u0013\u0010$\u001a\u00020#*\u00020\"H\u0000¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010'\u001a\u00020#*\u00020&H\u0000¢\u0006\u0004\b'\u0010(\u001a\u000f\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b*\u0010+\u001a3\u00100\u001a\u0004\u0018\u00010/*\u0004\u0018\u00010\u00072\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\u00012\b\u0010.\u001a\u0004\u0018\u00010-H\u0000¢\u0006\u0004\b0\u00101\u001a\u0015\u00104\u001a\u0004\u0018\u000103*\u000202H\u0000¢\u0006\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Luq/i0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll62/y;", PhoneLaunchActivity.TAG, "(Luq/i0;I)Ll62/y;", "", "Lwr/k6;", "d", "(Luq/i0;)Ljava/util/List;", "", "toastId", "Ll62/g1;", "l", "(Luq/i0;Ljava/lang/String;)Ll62/g1;", "Ll62/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luq/i0;)Ll62/e;", "Luq/i$g;", "Ll62/r;", "e", "(Luq/i$g;)Ll62/r;", "Luq/i$j;", "Ll62/g;", "g", "(Luq/i$j;)Ll62/g;", "Luq/r0$e;", "Ll62/f;", "h", "(Luq/r0$e;)Ll62/f;", "Luq/i$n;", "Ll62/h;", "m", "(Luq/i$n;)Ll62/h;", "Luq/i$l;", "Ll62/f1;", "k", "(Luq/i$l;)Ll62/f1;", "Luq/i$k;", "j", "(Luq/i$k;)Ll62/f1;", "Ll62/d;", "b", "()Ll62/d;", "fareScrollIndex", "Lmd0/c81;", "selectedOfferToken", "Ll62/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwr/k6;IILmd0/c81;)Ll62/c;", "Lnq/c$b;", "Llq/pc;", "i", "(Lnq/c$b;)Llq/pc;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l62.z */
/* loaded from: classes19.dex */
public final class C43148z {
    @NotNull
    /* renamed from: a */
    public static final FlightsOneClickFareUpgradeMaxFareSection m136038a(@NotNull FlightsOneClickFareUpgradeLoadedFragment flightsOneClickFareUpgradeLoadedFragment) {
        FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount;
        FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount2;
        Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeLoadedFragment, "<this>");
        List<FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgradeCard> listM238565f = flightsOneClickFareUpgradeLoadedFragment.m238565f();
        Integer num = null;
        if (listM238565f != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM238565f) {
                FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgradeCard oneClickFareUpgradeCard = (FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgradeCard) obj;
                if (oneClickFareUpgradeCard.getFlightsOneClickFareUpgradeCardLoadedFragment().getUpgradeFareSection() != null && oneClickFareUpgradeCard.getFlightsOneClickFareUpgradeCardLoadedFragment().getCardStatus() != EnumC50792ty.f201845j && oneClickFareUpgradeCard.getFlightsOneClickFareUpgradeCardLoadedFragment().getCardStatus() != EnumC50792ty.f201844i) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() <= 1) {
                arrayList = null;
            }
            if (arrayList != null) {
                FlightsOneClickFareUpgradeLoadedFragment.FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount3 = flightsOneClickFareUpgradeLoadedFragment.getFlightsMaximumAmenitiesCount();
                Integer numValueOf = (flightsMaximumAmenitiesCount3 == null || (flightsMaximumAmenitiesCount2 = flightsMaximumAmenitiesCount3.getFlightsMaximumAmenitiesCount()) == null) ? null : Integer.valueOf(flightsMaximumAmenitiesCount2.getSelectedFareAmenitiesMaxCount());
                FlightsOneClickFareUpgradeLoadedFragment.FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount4 = flightsOneClickFareUpgradeLoadedFragment.getFlightsMaximumAmenitiesCount();
                Integer numValueOf2 = (flightsMaximumAmenitiesCount4 == null || (flightsMaximumAmenitiesCount = flightsMaximumAmenitiesCount4.getFlightsMaximumAmenitiesCount()) == null) ? null : Integer.valueOf(flightsMaximumAmenitiesCount.getUpgradeFareAmenitiesMaxCount());
                if (numValueOf == null || numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf2 != null && numValueOf2.intValue() > 0) {
                    num = numValueOf2;
                }
                return new FlightsOneClickFareUpgradeMaxFareSection(numValueOf, num);
            }
        }
        return new FlightsOneClickFareUpgradeMaxFareSection(null, null);
    }

    @NotNull
    /* renamed from: b */
    public static final FlightsOneClickFareUpgradeListItem m136039b() {
        return new FlightsOneClickFareUpgradeListItem(new EgdsTextWrapper("", null, null, null, null, null, null, null, new EgdsSpannableText(C41063f.m123527n(), C41062e.m123518e(new EgdsSpannableText.InlineContent("", null, null, null, null, null, new EgdsStylizedText(" ", null, null, null))), " "), null), null, null, null, null);
    }

    /* renamed from: c */
    public static final DetailsAndFaresTrigger m136040c(FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, int i14, int i15, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput) {
        FlightsDetailsAndFaresPresentation.Trigger trigger;
        FlightsDetailsAndFaresPresentation.OnFlightsDialogTrigger onFlightsDialogTrigger;
        FlightsDetailsAndFaresPresentation.Trigger1 trigger2;
        DnfFlightsDialogTriggerType dnfFlightsDialogTriggerType;
        DnfTriggerFlightsActionLink.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics = null;
        if (flightsDetailsAndFaresPresentation == null || (trigger = flightsDetailsAndFaresPresentation.getTrigger()) == null || (onFlightsDialogTrigger = trigger.getOnFlightsDialogTrigger()) == null || (trigger2 = onFlightsDialogTrigger.getTrigger()) == null || (dnfFlightsDialogTriggerType = trigger2.getDnfFlightsDialogTriggerType()) == null) {
            return null;
        }
        DnfTriggerFlightsActionLink dnfTriggerFlightsActionLink = dnfFlightsDialogTriggerType.getDnfTriggerFlightsActionLink();
        String primary = dnfTriggerFlightsActionLink != null ? dnfTriggerFlightsActionLink.getPrimary() : null;
        if (primary == null) {
            primary = "";
        }
        DnfTriggerFlightsActionLink dnfTriggerFlightsActionLink2 = dnfFlightsDialogTriggerType.getDnfTriggerFlightsActionLink();
        String accessibility = dnfTriggerFlightsActionLink2 != null ? dnfTriggerFlightsActionLink2.getAccessibility() : null;
        String str = accessibility != null ? accessibility : "";
        DnfTriggerFlightsActionLink dnfTriggerFlightsActionLink3 = dnfFlightsDialogTriggerType.getDnfTriggerFlightsActionLink();
        if (dnfTriggerFlightsActionLink3 != null && (analytics = dnfTriggerFlightsActionLink3.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        return new DetailsAndFaresTrigger(primary, str, new AbstractC24049c.FlightsNavigateToDetailsAndFares(new FlightsActionAnalytics(null, clientSideAnalytics, null, 5, null), flightsDetailsAndFaresPresentation, i14, i15, flightsOneClickFareLastSelectedTokensInput));
    }

    @NotNull
    /* renamed from: d */
    public static final List<FlightsDetailsAndFaresPresentation> m136041d(@NotNull FlightsOneClickFareUpgradeLoadedFragment flightsOneClickFareUpgradeLoadedFragment) {
        FlightsOneClickFareUpgradeCardLoadedFragment.DetailsAndFares detailsAndFares;
        Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeLoadedFragment, "<this>");
        List<FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgradeCard> listM238565f = flightsOneClickFareUpgradeLoadedFragment.m238565f();
        if (listM238565f == null) {
            return C41063f.m123527n();
        }
        List<FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgradeCard> list = listM238565f;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFareSection upgradeFareSection = ((FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgradeCard) it.next()).getFlightsOneClickFareUpgradeCardLoadedFragment().getUpgradeFareSection();
            arrayList.add((upgradeFareSection == null || (detailsAndFares = upgradeFareSection.getDetailsAndFares()) == null) ? null : detailsAndFares.getFlightsDetailsAndFaresPresentation());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: e */
    public static final JourneyInfoSectionData m136042e(@NotNull FlightsOneClickFareUpgradeCardLoadedFragment.JourneyInfoSection journeyInfoSection) {
        FlightsJourneyInfoSectionFragment.Mark mark;
        Intrinsics.checkNotNullParameter(journeyInfoSection, "<this>");
        FlightsJourneyInfoSectionFragment flightsJourneyInfoSectionFragment = journeyInfoSection.getFlightsJourneyInfoSectionFragment();
        FlightsJourneyInfoSectionFragment.AirlineLogo airlineLogo = flightsJourneyInfoSectionFragment.getAirlineLogo();
        Mark mark2 = (airlineLogo == null || (mark = airlineLogo.getMark()) == null) ? null : mark.getMark();
        FlightsJourneyInfoSectionFragment.AirlineName airlineName = flightsJourneyInfoSectionFragment.getAirlineName();
        EgdsTextWrapper egdsTextWrapper = airlineName != null ? airlineName.getEgdsTextWrapper() : null;
        FlightsJourneyInfoSectionFragment.JourneyTitle journeyTitle = flightsJourneyInfoSectionFragment.getJourneyTitle();
        return new JourneyInfoSectionData(egdsTextWrapper, journeyTitle != null ? journeyTitle.getEgdsTextWrapper() : null, mark2);
    }

    /* renamed from: f */
    public static final OneClickFareUpgradeLoadedCard m136043f(@NotNull FlightsOneClickFareUpgradeLoadedFragment flightsOneClickFareUpgradeLoadedFragment, int i14) {
        FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgradeCard oneClickFareUpgradeCard;
        Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeLoadedFragment, "<this>");
        List<FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgradeCard> listM238565f = flightsOneClickFareUpgradeLoadedFragment.m238565f();
        FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput = null;
        FlightsOneClickFareUpgradeCardLoadedFragment flightsOneClickFareUpgradeCardLoadedFragment = (listM238565f == null || (oneClickFareUpgradeCard = (FlightsOneClickFareUpgradeLoadedFragment.OneClickFareUpgradeCard) CollectionsKt.m123365x0(listM238565f, i14)) == null) ? null : oneClickFareUpgradeCard.getFlightsOneClickFareUpgradeCardLoadedFragment();
        if (flightsOneClickFareUpgradeCardLoadedFragment == null) {
            return null;
        }
        FlightsOneClickFareUpgradeCardLoadedFragment.JourneyInfoSection journeyInfoSection = flightsOneClickFareUpgradeCardLoadedFragment.getJourneyInfoSection();
        JourneyInfoSectionData journeyInfoSectionDataM136042e = journeyInfoSection != null ? m136042e(journeyInfoSection) : null;
        FlightsOneClickFareUpgradeCardLoadedFragment.SelectedFareSection selectedFareSection = flightsOneClickFareUpgradeCardLoadedFragment.getSelectedFareSection();
        FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSectionM136044g = selectedFareSection != null ? m136044g(selectedFareSection) : null;
        FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFareSection upgradeFareSection = flightsOneClickFareUpgradeCardLoadedFragment.getUpgradeFareSection();
        FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSectionM136050m = upgradeFareSection != null ? m136050m(upgradeFareSection) : null;
        String accessibility = flightsOneClickFareUpgradeCardLoadedFragment.getAccessibility();
        EnumC50792ty cardStatus = flightsOneClickFareUpgradeCardLoadedFragment.getCardStatus();
        Integer fareScrollIndex = flightsOneClickFareUpgradeCardLoadedFragment.getFareScrollIndex();
        int iIntValue = fareScrollIndex != null ? fareScrollIndex.intValue() : 0;
        FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation = flightsOneClickFareUpgradeLoadedFragment.getLastSelectedOfferTokensInformation();
        if (lastSelectedOfferTokensInformation != null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            flightsOneClickFareLastSelectedTokensInput = new FlightsOneClickFareLastSelectedTokensInput(companion.m146519c(lastSelectedOfferTokensInformation.getLastChangedOfferToken()), companion.m146519c(lastSelectedOfferTokensInformation.getLastSelectedOfferToken()));
        }
        return new OneClickFareUpgradeLoadedCard(accessibility, journeyInfoSectionDataM136042e, flightsOneClickFareUpgradeSelectedFareSectionM136044g, flightsOneClickFareUpgradedFareSectionM136050m, cardStatus, iIntValue, flightsOneClickFareLastSelectedTokensInput, m136038a(flightsOneClickFareUpgradeLoadedFragment));
    }

    @NotNull
    /* renamed from: g */
    public static final FlightsOneClickFareUpgradeSelectedFareSection m136044g(@NotNull FlightsOneClickFareUpgradeCardLoadedFragment.SelectedFareSection selectedFareSection) {
        List listM123527n;
        FlightsSelectedFareSectionAmenitiesFragment flightsSelectedFareSectionAmenitiesFragment;
        List<FlightsSelectedFareSectionAmenitiesFragment.Section> listM238642a;
        Intrinsics.checkNotNullParameter(selectedFareSection, "<this>");
        FlightsOneClickFareUpgradeCardLoadedFragment.Content content = selectedFareSection.getContent();
        if (content == null || (flightsSelectedFareSectionAmenitiesFragment = content.getFlightsSelectedFareSectionAmenitiesFragment()) == null || (listM238642a = flightsSelectedFareSectionAmenitiesFragment.m238642a()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            List<FlightsSelectedFareSectionAmenitiesFragment.Section> list = listM238642a;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(m136045h((FlightsSelectedFareSectionAmenitiesFragment.Section) it.next()));
            }
        }
        FlightsOneClickFareUpgradeCardLoadedFragment.Title title = selectedFareSection.getTitle();
        OneClickFareUpgradeTitle oneClickFareUpgradeTitleM136048k = title != null ? m136048k(title) : null;
        List<FlightsOneClickFareUpgradeCardLoadedFragment.AnalyticsList> listM238540a = selectedFareSection.m238540a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM238540a, 10));
        Iterator<T> it4 = listM238540a.iterator();
        while (it4.hasNext()) {
            arrayList.add(((FlightsOneClickFareUpgradeCardLoadedFragment.AnalyticsList) it4.next()).getFlightsClientSideAnalyticsFragment());
        }
        return new FlightsOneClickFareUpgradeSelectedFareSection(listM123527n, oneClickFareUpgradeTitleM136048k, arrayList);
    }

    @NotNull
    /* renamed from: h */
    public static final FlightsOneClickFareUpgradeSectionItem m136045h(@NotNull FlightsSelectedFareSectionAmenitiesFragment.Section section) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(section, "<this>");
        List<FlightsSelectedFareSectionAmenitiesFragment.Item> listM238659f = section.m238659f();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM238659f, 10));
        for (FlightsSelectedFareSectionAmenitiesFragment.Item item : listM238659f) {
            List<FlightsSelectedFareSectionAmenitiesFragment.DisplayAnalytic> listM238645a = item.m238645a();
            if (listM238645a != null) {
                List<FlightsSelectedFareSectionAmenitiesFragment.DisplayAnalytic> list = listM238645a;
                listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    listM123527n.add(((FlightsSelectedFareSectionAmenitiesFragment.DisplayAnalytic) it.next()).getFlightsClientSideAnalyticsFragment());
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            List list2 = listM123527n;
            EgdsTextWrapper egdsTextWrapper = item.getPrimary().getEgdsTextWrapper();
            FlightsSelectedFareSectionAmenitiesFragment.SecondaryContent secondaryContent = item.getSecondaryContent();
            FlightsEgdsStylizedText flightsEgdsStylizedText = null;
            EgdsTextWrapper egdsTextWrapper2 = secondaryContent != null ? secondaryContent.getEgdsTextWrapper() : null;
            String tertiary = item.getTertiary();
            FlightsSelectedFareSectionAmenitiesFragment.TertiaryContent tertiaryContent = item.getTertiaryContent();
            if (tertiaryContent != null) {
                flightsEgdsStylizedText = tertiaryContent.getFlightsEgdsStylizedText();
            }
            arrayList.add(new FlightsOneClickFareUpgradeListItem(egdsTextWrapper, egdsTextWrapper2, tertiary, flightsEgdsStylizedText, list2));
        }
        return new FlightsOneClickFareUpgradeSectionItem(arrayList, section.getHeading(), section.m238655b(), section.m238657d(), section.getCategory(), section.getAccessibilityMessage());
    }

    /* renamed from: i */
    public static final FlightsPlacard m136046i(@NotNull FlightsSplitTicketBannerLoadedQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        FlightsSplitTicketBannerLoadedQuery.SeparateTicketBanner separateTicketBanner = data.getFlightsDetail().getSeparateTicketBanner();
        if (separateTicketBanner != null) {
            return separateTicketBanner.getFlightsPlacard();
        }
        return null;
    }

    @NotNull
    /* renamed from: j */
    public static final OneClickFareUpgradeTitle m136047j(@NotNull FlightsOneClickFareUpgradeCardLoadedFragment.Title1 title1) {
        Intrinsics.checkNotNullParameter(title1, "<this>");
        FlightsSelectedFareSectionTitleFragment.Title title = title1.getFlightsSelectedFareSectionTitleFragment().getTitle();
        EgdsTextWrapper egdsTextWrapper = title != null ? title.getEgdsTextWrapper() : null;
        FlightsSelectedFareSectionTitleFragment.Icon icon = title1.getFlightsSelectedFareSectionTitleFragment().getIcon();
        return new OneClickFareUpgradeTitle(egdsTextWrapper, icon != null ? icon.getIcon() : null, title1.getFlightsSelectedFareSectionTitleFragment().getFareNameAvailable());
    }

    @NotNull
    /* renamed from: k */
    public static final OneClickFareUpgradeTitle m136048k(@NotNull FlightsOneClickFareUpgradeCardLoadedFragment.Title title) {
        Intrinsics.checkNotNullParameter(title, "<this>");
        FlightsSelectedFareSectionTitleFragment.Title title2 = title.getFlightsSelectedFareSectionTitleFragment().getTitle();
        EgdsTextWrapper egdsTextWrapper = title2 != null ? title2.getEgdsTextWrapper() : null;
        FlightsSelectedFareSectionTitleFragment.Icon icon = title.getFlightsSelectedFareSectionTitleFragment().getIcon();
        return new OneClickFareUpgradeTitle(egdsTextWrapper, icon != null ? icon.getIcon() : null, title.getFlightsSelectedFareSectionTitleFragment().getFareNameAvailable());
    }

    /* renamed from: l */
    public static final OneClickFareUpgradeToastData m136049l(@NotNull FlightsOneClickFareUpgradeLoadedFragment flightsOneClickFareUpgradeLoadedFragment, @NotNull String toastId) {
        String text;
        Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeLoadedFragment, "<this>");
        Intrinsics.checkNotNullParameter(toastId, "toastId");
        FlightsOneClickFareUpgradeLoadedFragment.ActionToast actionToast = flightsOneClickFareUpgradeLoadedFragment.getActionToast();
        if (actionToast == null || (text = actionToast.getText()) == null) {
            return null;
        }
        String egdsElementId = flightsOneClickFareUpgradeLoadedFragment.getActionToast().getEgdsElementId();
        FlightsOneClickFareUpgradeLoadedFragment.Button button = flightsOneClickFareUpgradeLoadedFragment.getActionToast().getButton();
        return new OneClickFareUpgradeToastData(text, egdsElementId, button != null ? button.getEGDSButtonFragment() : null, toastId);
    }

    @NotNull
    /* renamed from: m */
    public static final FlightsOneClickFareUpgradedFareSection m136050m(@NotNull FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFareSection upgradeFareSection) {
        List listM123527n;
        UpgradeFarePriceData upgradeFarePriceData;
        List listM123527n2;
        FlightsSelectedFareSectionAmenitiesFragment flightsSelectedFareSectionAmenitiesFragment;
        List<FlightsSelectedFareSectionAmenitiesFragment.Section> listM238642a;
        Intrinsics.checkNotNullParameter(upgradeFareSection, "<this>");
        FlightsOneClickFareUpgradeCardLoadedFragment.Content1 content = upgradeFareSection.getContent();
        if (content == null || (flightsSelectedFareSectionAmenitiesFragment = content.getFlightsSelectedFareSectionAmenitiesFragment()) == null || (listM238642a = flightsSelectedFareSectionAmenitiesFragment.m238642a()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            List<FlightsSelectedFareSectionAmenitiesFragment.Section> list = listM238642a;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(m136045h((FlightsSelectedFareSectionAmenitiesFragment.Section) it.next()));
            }
        }
        FlightsOneClickFareUpgradeCardLoadedFragment.UpgradedAction upgradedAction = upgradeFareSection.getUpgradedAction();
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment = upgradedAction != null ? upgradedAction.getFlightsExperienceActionButtonFragment() : null;
        FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFarePrice upgradeFarePrice = upgradeFareSection.getUpgradeFarePrice();
        if (upgradeFarePrice != null) {
            List<FlightsOneClickFareUpgradeCardLoadedFragment.SecondaryText> listM238550d = upgradeFarePrice.m238550d();
            if (listM238550d != null) {
                List<FlightsOneClickFareUpgradeCardLoadedFragment.SecondaryText> list2 = listM238550d;
                listM123527n2 = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    listM123527n2.add(((FlightsOneClickFareUpgradeCardLoadedFragment.SecondaryText) it4.next()).getEgdsTextWrapper());
                }
            } else {
                listM123527n2 = C41063f.m123527n();
            }
            List list3 = listM123527n2;
            FlightsOneClickFareUpgradeCardLoadedFragment.PrimaryText primaryText = upgradeFarePrice.getPrimaryText();
            upgradeFarePriceData = new UpgradeFarePriceData(primaryText != null ? primaryText.getEgdsTextWrapper() : null, list3, upgradeFarePrice.getAccessibilityInfo(), null, 8, null);
        } else {
            upgradeFarePriceData = new UpgradeFarePriceData(null, C41063f.m123527n(), null, null, 8, null);
        }
        FlightsOneClickFareUpgradeCardLoadedFragment.Title1 title = upgradeFareSection.getTitle();
        OneClickFareUpgradeTitle oneClickFareUpgradeTitleM136047j = title != null ? m136047j(title) : null;
        List<FlightsOneClickFareUpgradeCardLoadedFragment.AnalyticsList2> listM238551a = upgradeFareSection.m238551a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM238551a, 10));
        Iterator<T> it5 = listM238551a.iterator();
        while (it5.hasNext()) {
            arrayList.add(((FlightsOneClickFareUpgradeCardLoadedFragment.AnalyticsList2) it5.next()).getFlightsClientSideAnalyticsFragment());
        }
        FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection = new FlightsOneClickFareUpgradeSelectedFareSection(listM123527n, oneClickFareUpgradeTitleM136047j, arrayList);
        v11 cardTheme = upgradeFareSection.getCardTheme();
        FlightsOneClickFareUpgradeCardLoadedFragment.DetailsAndFares detailsAndFares = upgradeFareSection.getDetailsAndFares();
        return new FlightsOneClickFareUpgradedFareSection(flightsOneClickFareUpgradeSelectedFareSection, cardTheme, flightsExperienceActionButtonFragment, upgradeFarePriceData, detailsAndFares != null ? detailsAndFares.getFlightsDetailsAndFaresPresentation() : null);
    }
}
