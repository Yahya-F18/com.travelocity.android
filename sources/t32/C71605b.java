package t32;

import a42.AbstractC0237g;
import a42.FlightsBagSizeAndWeightLimitSheetData;
import a42.FlightsBagsSizeAndWeightInfoLink;
import a42.FlightsMessageContentAdditionalInformation;
import a42.FlightsMessageContentCardContentData;
import a42.FlightsMessageContentRowData;
import a42.FlightsSheetMessageContent;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g42.InterfaceC28873a;
import h42.C31354d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import mp.BagsClientActionFragment;
import mp.FlightsBagExperienceActionLinkFragment;
import mp.FlightsBagSheetFragment;
import mp.FlightsBagSizeAndWeightLimitSheetFragment;
import mp.FlightsEGDSBasicPill;
import mp.FlightsMessageCardContentFragment;
import mp.FlightsMessageCardContentItem;
import mp.FlightsMessageContentFailureFragment;
import mp.FlightsMessageContentSuccessFragment;
import mp.FlightsPillFragment;
import mp.FlightsSheetMessageContentFragment;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAncillaryCardFragment;
import p415lq.FlightsAncillarySummaryCardFragment;
import p415lq.FlightsCategorizedListFragment;
import p415lq.FlightsCategorizedListSectionFragment;
import p714wr.EGDSHeadingFragment;
import qr1.C62959d;
import qr1.C62963h;
import re.IconFragment;
import ro.AndroidFlightsAncillarySummaryLoadedQuery;
import u32.SeatAndBagsCardUnavailabilityDescriptionData;
import u32.SeatAndBagsUnavailabilityCardData;
import uz2.AbstractC76863d;
import w32.JourneyPill;

/* compiled from: SeatAndBagsUnavailabilityCardResponseMapper.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lt32/b;", "Lg42/a;", "Lro/a$c;", "Lu32/b;", "<init>", "()V", "remote", "g", "(Lro/a$c;)Lu32/b;", "e", "Llq/s2$e;", "La42/b;", "b", "(Llq/s2$e;)La42/b;", "Llq/s2$f;", "La42/a;", PhoneLaunchActivity.TAG, "(Llq/s2$f;)La42/a;", "Lmp/g5;", "La42/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmp/g5;)La42/e;", "", "Lw32/n;", "d", "(Llq/s2$f;)Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t32.b */
/* loaded from: classes19.dex */
public final class C71605b implements InterfaceC28873a<AndroidFlightsAncillarySummaryLoadedQuery.Data, SeatAndBagsUnavailabilityCardData> {
    /* renamed from: b */
    public final FlightsBagsSizeAndWeightInfoLink m223490b(FlightsAncillaryCardFragment.InfoLink infoLink) {
        IconFragment iconFragment;
        String primary = infoLink.getFlightsBagExperienceActionLinkFragment().getPrimary();
        String str = primary == null ? "" : primary;
        FlightsBagExperienceActionLinkFragment.Icon icon = infoLink.getFlightsBagExperienceActionLinkFragment().getIcon();
        String token = (icon == null || (iconFragment = icon.getIconFragment()) == null) ? null : iconFragment.getToken();
        String str2 = token == null ? "" : token;
        List<FlightsBagExperienceActionLinkFragment.EgcsAnalytic> listM165655d = infoLink.getFlightsBagExperienceActionLinkFragment().m165655d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM165655d, 10));
        Iterator<T> it = listM165655d.iterator();
        while (it.hasNext()) {
            arrayList.add(((FlightsBagExperienceActionLinkFragment.EgcsAnalytic) it.next()).getFlightsClickStreamAnalyticsFragment());
        }
        List<BagsClientActionFragment.EgcsAnalytic> listM165534c = infoLink.getFlightsBagExperienceActionLinkFragment().getClientAction().getBagsClientActionFragment().m165534c();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM165534c, 10));
        Iterator<T> it4 = listM165534c.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((BagsClientActionFragment.EgcsAnalytic) it4.next()).getFlightsClickStreamAnalyticsFragment());
        }
        return new FlightsBagsSizeAndWeightInfoLink(str, str2, infoLink.getFlightsBagExperienceActionLinkFragment().getAccessibility(), arrayList, arrayList2);
    }

    /* renamed from: c */
    public final FlightsMessageContentRowData m223491c(FlightsMessageCardContentItem flightsMessageCardContentItem) {
        Icon icon;
        String text = flightsMessageCardContentItem.getPrimary().getText();
        String accessibility = flightsMessageCardContentItem.getPrimary().getAccessibility();
        String str = accessibility == null ? "" : accessibility;
        FlightsMessageCardContentItem.Graphic graphic = flightsMessageCardContentItem.getGraphic();
        C62959d c62959dM195969j = (graphic == null || (icon = graphic.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
        FlightsMessageCardContentItem.SecondaryContent secondaryContent = flightsMessageCardContentItem.getSecondaryContent();
        String text2 = secondaryContent != null ? secondaryContent.getText() : null;
        if (text2 == null) {
            text2 = "";
        }
        FlightsMessageCardContentItem.SecondaryContent secondaryContent2 = flightsMessageCardContentItem.getSecondaryContent();
        String accessibility2 = secondaryContent2 != null ? secondaryContent2.getAccessibility() : null;
        return new FlightsMessageContentRowData(c62959dM195969j, text, text2, str, accessibility2 == null ? "" : accessibility2);
    }

    /* renamed from: d */
    public final List<JourneyPill> m223492d(FlightsAncillaryCardFragment.SheetContent sheetContent) {
        List<FlightsSheetMessageContentFragment.FlightPill> listM165731b;
        JourneyPill journeyPill;
        FlightsSheetMessageContentFragment flightsSheetMessageContentFragment = sheetContent.getFlightsBagSizeAndWeightLimitSheetFragment().getContent().getFlightsSheetMessageContentFragment();
        ArrayList arrayList = null;
        if (flightsSheetMessageContentFragment != null && (listM165731b = flightsSheetMessageContentFragment.m165731b()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (FlightsSheetMessageContentFragment.FlightPill flightPill : listM165731b) {
                if (flightPill.getFlightsPillFragment().getPill().getFlightsEGDSBasicPill() != null) {
                    FlightsEGDSBasicPill flightsEGDSBasicPill = flightPill.getFlightsPillFragment().getPill().getFlightsEGDSBasicPill();
                    FlightsPillFragment.ActionAnalytic actionAnalytic = (FlightsPillFragment.ActionAnalytic) CollectionsKt.firstOrNull(flightPill.getFlightsPillFragment().m166274a());
                    journeyPill = new JourneyPill(flightsEGDSBasicPill, actionAnalytic != null ? actionAnalytic.getFlightsClickStreamAnalyticsFragment() : null);
                } else {
                    journeyPill = null;
                }
                if (journeyPill != null) {
                    arrayList2.add(journeyPill);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: e */
    public final SeatAndBagsUnavailabilityCardData m223493e(AndroidFlightsAncillarySummaryLoadedQuery.Data data) {
        FlightsAncillarySummaryCardFragment flightsAncillarySummaryCardFragment;
        FlightsAncillarySummaryCardFragment.AncillaryCard ancillaryCard;
        FlightsAncillaryCardFragment flightsAncillaryCardFragment;
        FlightsCategorizedListFragment flightsCategorizedListFragment;
        AndroidFlightsAncillarySummaryLoadedQuery.AncillarySummaryCard ancillarySummaryCard = data.getFlightsAncillary().getAncillarySummaryCard();
        List<FlightsCategorizedListFragment.Section> listM123527n = null;
        if (ancillarySummaryCard == null || (flightsAncillarySummaryCardFragment = ancillarySummaryCard.getFlightsAncillarySummaryCardFragment()) == null || (ancillaryCard = flightsAncillarySummaryCardFragment.getAncillaryCard()) == null || (flightsAncillaryCardFragment = ancillaryCard.getFlightsAncillaryCardFragment()) == null) {
            return null;
        }
        String heading = flightsAncillaryCardFragment.getHeading();
        String heading2 = flightsAncillaryCardFragment.getHeading();
        FlightsAncillaryCardFragment.InfoLink infoLink = flightsAncillaryCardFragment.getInfoLink();
        FlightsBagsSizeAndWeightInfoLink flightsBagsSizeAndWeightInfoLinkM223490b = infoLink != null ? m223490b(infoLink) : null;
        FlightsAncillaryCardFragment.SheetContent sheetContent = flightsAncillaryCardFragment.getSheetContent();
        FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetDataM223494f = sheetContent != null ? m223494f(sheetContent) : null;
        FlightsAncillaryCardFragment.Content content = flightsAncillaryCardFragment.getContent();
        if (content != null && (flightsCategorizedListFragment = content.getFlightsCategorizedListFragment()) != null) {
            listM123527n = flightsCategorizedListFragment.m141811a();
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List<FlightsCategorizedListFragment.Section> list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            FlightsCategorizedListSectionFragment flightsCategorizedListSectionFragment = ((FlightsCategorizedListFragment.Section) it.next()).getFlightsCategorizedListSectionFragment();
            String heading3 = flightsCategorizedListSectionFragment.getHeading();
            String heading4 = flightsCategorizedListSectionFragment.getHeading();
            List<String> listM140381b = flightsCategorizedListSectionFragment.m140381b();
            if (listM140381b == null) {
                listM140381b = C41063f.m123527n();
            }
            arrayList.add(new SeatAndBagsCardUnavailabilityDescriptionData(heading3, heading4, listM140381b));
        }
        return new SeatAndBagsUnavailabilityCardData(heading, heading2, arrayList, flightsBagsSizeAndWeightInfoLinkM223490b, flightsBagSizeAndWeightLimitSheetDataM223494f);
    }

    /* renamed from: f */
    public final FlightsBagSizeAndWeightLimitSheetData m223494f(FlightsAncillaryCardFragment.SheetContent sheetContent) {
        List listM123527n;
        List listM123527n2;
        List<FlightsSheetMessageContentFragment.Content> listM165730a;
        AbstractC0237g flightsMessageContentSuccessFragment;
        EGDSHeadingFragment eGDSHeadingFragment;
        FlightsMessageCardContentItem flightsMessageCardContentItem;
        List<FlightsBagSizeAndWeightLimitSheetFragment.EgcsDisplayAnalytic> listM166197b = sheetContent.getFlightsBagSizeAndWeightLimitSheetFragment().m166197b();
        if (listM166197b != null) {
            List<FlightsBagSizeAndWeightLimitSheetFragment.EgcsDisplayAnalytic> list = listM166197b;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(((FlightsBagSizeAndWeightLimitSheetFragment.EgcsDisplayAnalytic) it.next()).getFlightsClickStreamAnalyticsFragment());
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List<JourneyPill> listM223492d = m223492d(sheetContent);
        FlightsSheetMessageContentFragment flightsSheetMessageContentFragment = sheetContent.getFlightsBagSizeAndWeightLimitSheetFragment().getContent().getFlightsSheetMessageContentFragment();
        if (flightsSheetMessageContentFragment == null || (listM165730a = flightsSheetMessageContentFragment.m165730a()) == null) {
            listM123527n2 = null;
        } else {
            listM123527n2 = new ArrayList();
            for (FlightsSheetMessageContentFragment.Content content : listM165730a) {
                FlightsMessageContentFailureFragment flightsMessageContentFailureFragment = content.getFlightsMessageContentFailureFragment();
                if (flightsMessageContentFailureFragment != null) {
                    String contentId = flightsMessageContentFailureFragment.getContentId();
                    List<FlightsMessageContentFailureFragment.Error> listM165972c = flightsMessageContentFailureFragment.m165972c();
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(listM165972c, 10));
                    Iterator<T> it4 = listM165972c.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(C31354d.m93419b(((FlightsMessageContentFailureFragment.Error) it4.next()).getFlightInfoSiteErrorFragment()));
                    }
                    List<FlightsMessageContentFailureFragment.EgcsAnalytic> listM165971b = flightsMessageContentFailureFragment.m165971b();
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM165971b, 10));
                    Iterator<T> it5 = listM165971b.iterator();
                    while (it5.hasNext()) {
                        arrayList2.add(((FlightsMessageContentFailureFragment.EgcsAnalytic) it5.next()).getFlightsClickStreamAnalyticsFragment());
                    }
                    flightsMessageContentSuccessFragment = new AbstractC0237g.FlightsMessageContentFailureFragment(contentId, arrayList, arrayList2);
                } else {
                    FlightsMessageContentSuccessFragment flightsMessageContentSuccessFragment2 = content.getFlightsMessageContentSuccessFragment();
                    if (flightsMessageContentSuccessFragment2 != null) {
                        String contentId2 = flightsMessageContentSuccessFragment2.getContentId();
                        List<FlightsMessageContentSuccessFragment.MessageCardContent> listM166081e = flightsMessageContentSuccessFragment2.m166081e();
                        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM166081e, 10));
                        for (FlightsMessageContentSuccessFragment.MessageCardContent messageCardContent : listM166081e) {
                            List<FlightsMessageCardContentFragment.EgcsAnalytic> listM165630b = messageCardContent.getFlightsMessageCardContentFragment().m165630b();
                            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM165630b, 10));
                            Iterator<T> it6 = listM165630b.iterator();
                            while (it6.hasNext()) {
                                arrayList4.add(((FlightsMessageCardContentFragment.EgcsAnalytic) it6.next()).getFlightsClickStreamAnalyticsFragment());
                            }
                            List<FlightsMessageCardContentFragment.Content> listM165629a = messageCardContent.getFlightsMessageCardContentFragment().m165629a();
                            ArrayList arrayList5 = new ArrayList(C41064g.m123540y(listM165629a, 10));
                            Iterator<T> it7 = listM165629a.iterator();
                            while (it7.hasNext()) {
                                arrayList5.add(m223491c(((FlightsMessageCardContentFragment.Content) it7.next()).getFlightsMessageCardContentItem()));
                            }
                            FlightsMessageCardContentFragment.Header header = messageCardContent.getFlightsMessageCardContentFragment().getHeader();
                            arrayList3.add(new FlightsMessageContentCardContentData((header == null || (flightsMessageCardContentItem = header.getFlightsMessageCardContentItem()) == null) ? null : m223491c(flightsMessageCardContentItem), arrayList5, arrayList4));
                        }
                        List<FlightsMessageContentSuccessFragment.AdditionalInformation> listM166077a = flightsMessageContentSuccessFragment2.m166077a();
                        ArrayList arrayList6 = new ArrayList(C41064g.m123540y(listM166077a, 10));
                        for (FlightsMessageContentSuccessFragment.AdditionalInformation additionalInformation : listM166077a) {
                            FlightsMessageContentSuccessFragment.Heading heading = additionalInformation.getHeading();
                            String text = (heading == null || (eGDSHeadingFragment = heading.getEGDSHeadingFragment()) == null) ? null : eGDSHeadingFragment.getText();
                            if (text == null) {
                                text = "";
                            }
                            List<FlightsMessageContentSuccessFragment.Message> listM166083b = additionalInformation.m166083b();
                            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(listM166083b, 10));
                            Iterator<T> it8 = listM166083b.iterator();
                            while (it8.hasNext()) {
                                arrayList7.add(((FlightsMessageContentSuccessFragment.Message) it8.next()).getEGDSParagraphFragment().getText());
                            }
                            arrayList6.add(new FlightsMessageContentAdditionalInformation(text, arrayList7));
                        }
                        List<FlightsMessageContentSuccessFragment.InfoCard> listM166080d = flightsMessageContentSuccessFragment2.m166080d();
                        ArrayList arrayList8 = new ArrayList(C41064g.m123540y(listM166080d, 10));
                        Iterator<T> it9 = listM166080d.iterator();
                        while (it9.hasNext()) {
                            arrayList8.add(((FlightsMessageContentSuccessFragment.InfoCard) it9.next()).getEGDSStandardMessagingCardFragment());
                        }
                        List<FlightsMessageContentSuccessFragment.EgcsAnalytic> listM166079c = flightsMessageContentSuccessFragment2.m166079c();
                        ArrayList arrayList9 = new ArrayList(C41064g.m123540y(listM166079c, 10));
                        Iterator<T> it10 = listM166079c.iterator();
                        while (it10.hasNext()) {
                            arrayList9.add(((FlightsMessageContentSuccessFragment.EgcsAnalytic) it10.next()).getFlightsClickStreamAnalyticsFragment());
                        }
                        flightsMessageContentSuccessFragment = new AbstractC0237g.FlightsMessageContentSuccessFragment(contentId2, arrayList3, arrayList6, arrayList8, arrayList9);
                    } else {
                        flightsMessageContentSuccessFragment = null;
                    }
                }
                if (flightsMessageContentSuccessFragment != null) {
                    listM123527n2.add(flightsMessageContentSuccessFragment);
                }
            }
        }
        if (listM123527n2 == null) {
            listM123527n2 = C41063f.m123527n();
        }
        FlightsSheetMessageContent flightsSheetMessageContent = new FlightsSheetMessageContent(listM223492d, listM123527n2);
        FlightsBagSheetFragment.Icon icon = sheetContent.getFlightsBagSizeAndWeightLimitSheetFragment().getSheet().getFlightsBagSheetFragment().getIcon();
        String token = icon != null ? icon.getToken() : null;
        String str = token != null ? token : "";
        FlightsBagSizeAndWeightLimitSheetFragment.Title title = sheetContent.getFlightsBagSizeAndWeightLimitSheetFragment().getTitle();
        return new FlightsBagSizeAndWeightLimitSheetData(listM123527n, flightsSheetMessageContent, title != null ? title.getEGDSHeadingFragment() : null, str);
    }

    @Override // g42.InterfaceC28873a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public SeatAndBagsUnavailabilityCardData mo62401a(AndroidFlightsAncillarySummaryLoadedQuery.Data remote) {
        if (remote != null) {
            return m223493e(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public AbstractC76863d<SeatAndBagsUnavailabilityCardData> m223496h(@NotNull AbstractC76863d<AndroidFlightsAncillarySummaryLoadedQuery.Data> abstractC76863d) {
        return InterfaceC28873a.a.m85999a(this, abstractC76863d);
    }
}
