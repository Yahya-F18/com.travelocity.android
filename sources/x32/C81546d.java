package x32;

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
import com.p063eg.shareduicomponents.flights.common.DataNotPresentException;
import er.FlightSelectableBaggageAncillaryOptionFragment;
import ge.EgdsSpannableText;
import ge.EgdsTextWrapper;
import h42.C31354d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp.FlightsBagAncillaryDetailsLoadedQuery;
import mp.BagsClientActionFragment;
import mp.FlightSelectableBaggageCardFragment;
import mp.FlightsBagEGDSStandardMessagingCardFragment;
import mp.FlightsBagExperienceActionButtonFragment;
import mp.FlightsBagExperienceActionLinkFragment;
import mp.FlightsBagSheetFragment;
import mp.FlightsBagSizeAndWeightLimitSheetFragment;
import mp.FlightsBaggageAvailableJourneySelectionFragment;
import mp.FlightsBaggageDetailsContentFragment;
import mp.FlightsBaggageDetailsInformationErrorFragment;
import mp.FlightsBaggageDetailsInformationSuccessFragment;
import mp.FlightsBaggageDetailsLoadedFragment;
import mp.FlightsBaggagePerTravelerFragment;
import mp.FlightsBaggageRadioButtonGroupFragment;
import mp.FlightsEGDSBasicPill;
import mp.FlightsJourneyBaggageSelectionContentFragment;
import mp.FlightsMessageCardContentFragment;
import mp.FlightsMessageCardContentItem;
import mp.FlightsMessageContentFailureFragment;
import mp.FlightsMessageContentSuccessFragment;
import mp.FlightsPillFragment;
import mp.FlightsSheetMessageContentFragment;
import mp.FlightsStandardSwitchFragment;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSHeadingFragment;
import p818zp.FlightInfoSiteErrorFragment;
import qr1.C62959d;
import qr1.C62963h;
import re.IconFragment;
import w32.AbstractC78809a;
import w32.AbstractC78820l;
import w32.BaggageCardInfo;
import w32.JourneyAncillaryDetails;
import w32.JourneyPill;
import w32.TravelerData;
import w32.WeightSelectionData;
import z32.C86746q;

/* compiled from: BagDetailsResultMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f0\u000ej\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f`\u0011*\b\u0012\u0004\u0012\u00020\r0\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\f*\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\f*\u00020\u0018H\u0002¢\u0006\u0004\b \u0010\u001e\u001a\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010%\u001a\u0013\u0010*\u001a\u00020)*\u00020(H\u0002¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lkp/a$c;", "Lw32/a;", PhoneLaunchActivity.TAG, "(Lkp/a$c;)Lw32/a;", "Lmp/b3;", "Lw32/a$b;", "g", "(Lmp/b3;)Lw32/a$b;", "Lmp/k0;", "Lw32/l;", "j", "(Lmp/k0;)Lw32/l;", "", "Lw32/m;", "Ljava/util/HashMap;", "", "Lw32/p;", "Lkotlin/collections/HashMap;", "h", "(Ljava/util/List;)Ljava/util/HashMap;", "Lmp/y3$a;", "", "e", "(Lmp/y3$a;)Ljava/lang/Boolean;", "Lmp/w1;", "La42/a;", "k", "(Lmp/w1;)La42/a;", "Lw32/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmp/w1;)Ljava/util/List;", "La42/g;", "d", "Lmp/q5;", "success", "La42/d;", "b", "(Lmp/q5;)Ljava/util/List;", "La42/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmp/c2$e;", "La42/b;", "i", "(Lmp/c2$e;)La42/b;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x32.d */
/* loaded from: classes19.dex */
public final class C81546d {
    /* renamed from: a */
    public static final List<FlightsMessageContentAdditionalInformation> m258222a(FlightsMessageContentSuccessFragment flightsMessageContentSuccessFragment) {
        EGDSHeadingFragment eGDSHeadingFragment;
        List<FlightsMessageContentSuccessFragment.AdditionalInformation> listM166077a = flightsMessageContentSuccessFragment.m166077a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM166077a, 10));
        for (FlightsMessageContentSuccessFragment.AdditionalInformation additionalInformation : listM166077a) {
            FlightsMessageContentSuccessFragment.Heading heading = additionalInformation.getHeading();
            String text = (heading == null || (eGDSHeadingFragment = heading.getEGDSHeadingFragment()) == null) ? null : eGDSHeadingFragment.getText();
            if (text == null) {
                text = "";
            }
            List<FlightsMessageContentSuccessFragment.Message> listM166083b = additionalInformation.m166083b();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM166083b, 10));
            Iterator<T> it = listM166083b.iterator();
            while (it.hasNext()) {
                arrayList2.add(((FlightsMessageContentSuccessFragment.Message) it.next()).getEGDSParagraphFragment().getText());
            }
            arrayList.add(new FlightsMessageContentAdditionalInformation(text, arrayList2));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final List<FlightsMessageContentCardContentData> m258223b(FlightsMessageContentSuccessFragment flightsMessageContentSuccessFragment) {
        FlightsMessageContentRowData flightsMessageContentRowData;
        FlightsMessageCardContentItem flightsMessageCardContentItem;
        Icon icon;
        Icon icon2;
        List<FlightsMessageContentSuccessFragment.MessageCardContent> listM166081e = flightsMessageContentSuccessFragment.m166081e();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM166081e, 10));
        for (FlightsMessageContentSuccessFragment.MessageCardContent messageCardContent : listM166081e) {
            List<FlightsMessageCardContentFragment.EgcsAnalytic> listM165630b = messageCardContent.getFlightsMessageCardContentFragment().m165630b();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM165630b, 10));
            Iterator<T> it = listM165630b.iterator();
            while (it.hasNext()) {
                arrayList2.add(((FlightsMessageCardContentFragment.EgcsAnalytic) it.next()).getFlightsClickStreamAnalyticsFragment());
            }
            List<FlightsMessageCardContentFragment.Content> listM165629a = messageCardContent.getFlightsMessageCardContentFragment().m165629a();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM165629a, 10));
            Iterator<T> it4 = listM165629a.iterator();
            while (true) {
                flightsMessageContentRowData = null;
                flightsMessageContentRowData = null;
                if (!it4.hasNext()) {
                    break;
                }
                FlightsMessageCardContentFragment.Content content = (FlightsMessageCardContentFragment.Content) it4.next();
                String text = content.getFlightsMessageCardContentItem().getPrimary().getText();
                String accessibility = content.getFlightsMessageCardContentItem().getPrimary().getAccessibility();
                String str = accessibility == null ? "" : accessibility;
                FlightsMessageCardContentItem.Graphic graphic = content.getFlightsMessageCardContentItem().getGraphic();
                C62959d c62959dM195969j = (graphic == null || (icon2 = graphic.getIcon()) == null) ? null : C62963h.m195969j(icon2, null, null, 3, null);
                FlightsMessageCardContentItem.SecondaryContent secondaryContent = content.getFlightsMessageCardContentItem().getSecondaryContent();
                String text2 = secondaryContent != null ? secondaryContent.getText() : null;
                String str2 = text2 == null ? "" : text2;
                FlightsMessageCardContentItem.SecondaryContent secondaryContent2 = content.getFlightsMessageCardContentItem().getSecondaryContent();
                String accessibility2 = secondaryContent2 != null ? secondaryContent2.getAccessibility() : null;
                arrayList3.add(new FlightsMessageContentRowData(c62959dM195969j, text, str2, str, accessibility2 == null ? "" : accessibility2));
            }
            FlightsMessageCardContentFragment.Header header = messageCardContent.getFlightsMessageCardContentFragment().getHeader();
            if (header != null && (flightsMessageCardContentItem = header.getFlightsMessageCardContentItem()) != null) {
                String text3 = flightsMessageCardContentItem.getPrimary().getText();
                String accessibility3 = flightsMessageCardContentItem.getPrimary().getAccessibility();
                String str3 = accessibility3 == null ? "" : accessibility3;
                FlightsMessageCardContentItem.Graphic graphic2 = flightsMessageCardContentItem.getGraphic();
                C62959d c62959dM195969j2 = (graphic2 == null || (icon = graphic2.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
                FlightsMessageCardContentItem.SecondaryContent secondaryContent3 = flightsMessageCardContentItem.getSecondaryContent();
                String text4 = secondaryContent3 != null ? secondaryContent3.getText() : null;
                String str4 = text4 == null ? "" : text4;
                FlightsMessageCardContentItem.SecondaryContent secondaryContent4 = flightsMessageCardContentItem.getSecondaryContent();
                String accessibility4 = secondaryContent4 != null ? secondaryContent4.getAccessibility() : null;
                flightsMessageContentRowData = new FlightsMessageContentRowData(c62959dM195969j2, text3, str4, str3, accessibility4 == null ? "" : accessibility4);
            }
            arrayList.add(new FlightsMessageContentCardContentData(flightsMessageContentRowData, arrayList3, arrayList2));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final List<JourneyPill> m258224c(FlightsBagSizeAndWeightLimitSheetFragment flightsBagSizeAndWeightLimitSheetFragment) {
        List<FlightsSheetMessageContentFragment.FlightPill> listM165731b;
        JourneyPill journeyPill;
        FlightsSheetMessageContentFragment flightsSheetMessageContentFragment = flightsBagSizeAndWeightLimitSheetFragment.getContent().getFlightsSheetMessageContentFragment();
        ArrayList arrayList = null;
        if (flightsSheetMessageContentFragment != null && (listM165731b = flightsSheetMessageContentFragment.m165731b()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (FlightsSheetMessageContentFragment.FlightPill flightPill : listM165731b) {
                FlightsEGDSBasicPill flightsEGDSBasicPill = flightPill.getFlightsPillFragment().getPill().getFlightsEGDSBasicPill();
                if (flightsEGDSBasicPill != null) {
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

    /* renamed from: d */
    public static final List<AbstractC0237g> m258225d(FlightsBagSizeAndWeightLimitSheetFragment flightsBagSizeAndWeightLimitSheetFragment) {
        List<FlightsSheetMessageContentFragment.Content> listM165730a;
        AbstractC0237g flightsMessageContentSuccessFragment;
        FlightsSheetMessageContentFragment flightsSheetMessageContentFragment = flightsBagSizeAndWeightLimitSheetFragment.getContent().getFlightsSheetMessageContentFragment();
        ArrayList arrayList = null;
        if (flightsSheetMessageContentFragment != null && (listM165730a = flightsSheetMessageContentFragment.m165730a()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (FlightsSheetMessageContentFragment.Content content : listM165730a) {
                FlightsMessageContentFailureFragment flightsMessageContentFailureFragment = content.getFlightsMessageContentFailureFragment();
                if (flightsMessageContentFailureFragment != null) {
                    String contentId = flightsMessageContentFailureFragment.getContentId();
                    List<FlightsMessageContentFailureFragment.Error> listM165972c = flightsMessageContentFailureFragment.m165972c();
                    ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM165972c, 10));
                    Iterator<T> it = listM165972c.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(C31354d.m93419b(((FlightsMessageContentFailureFragment.Error) it.next()).getFlightInfoSiteErrorFragment()));
                    }
                    List<FlightsMessageContentFailureFragment.EgcsAnalytic> listM165971b = flightsMessageContentFailureFragment.m165971b();
                    ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM165971b, 10));
                    Iterator<T> it4 = listM165971b.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(((FlightsMessageContentFailureFragment.EgcsAnalytic) it4.next()).getFlightsClickStreamAnalyticsFragment());
                    }
                    flightsMessageContentSuccessFragment = new AbstractC0237g.FlightsMessageContentFailureFragment(contentId, arrayList3, arrayList4);
                } else {
                    FlightsMessageContentSuccessFragment flightsMessageContentSuccessFragment2 = content.getFlightsMessageContentSuccessFragment();
                    if (flightsMessageContentSuccessFragment2 != null) {
                        String contentId2 = flightsMessageContentSuccessFragment2.getContentId();
                        List<FlightsMessageContentCardContentData> listM258223b = m258223b(flightsMessageContentSuccessFragment2);
                        List<FlightsMessageContentAdditionalInformation> listM258222a = m258222a(flightsMessageContentSuccessFragment2);
                        List<FlightsMessageContentSuccessFragment.InfoCard> listM166080d = flightsMessageContentSuccessFragment2.m166080d();
                        ArrayList arrayList5 = new ArrayList(C41064g.m123540y(listM166080d, 10));
                        Iterator<T> it5 = listM166080d.iterator();
                        while (it5.hasNext()) {
                            arrayList5.add(((FlightsMessageContentSuccessFragment.InfoCard) it5.next()).getEGDSStandardMessagingCardFragment());
                        }
                        List<FlightsMessageContentSuccessFragment.EgcsAnalytic> listM166079c = flightsMessageContentSuccessFragment2.m166079c();
                        ArrayList arrayList6 = new ArrayList(C41064g.m123540y(listM166079c, 10));
                        Iterator<T> it6 = listM166079c.iterator();
                        while (it6.hasNext()) {
                            arrayList6.add(((FlightsMessageContentSuccessFragment.EgcsAnalytic) it6.next()).getFlightsClickStreamAnalyticsFragment());
                        }
                        flightsMessageContentSuccessFragment = new AbstractC0237g.FlightsMessageContentSuccessFragment(contentId2, listM258223b, listM258222a, arrayList5, arrayList6);
                    } else {
                        flightsMessageContentSuccessFragment = null;
                    }
                }
                if (flightsMessageContentSuccessFragment != null) {
                    arrayList2.add(flightsMessageContentSuccessFragment);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: e */
    public static final Boolean m258226e(FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton baggageRadioButton) {
        FlightSelectableBaggageAncillaryOptionFragment flightSelectableBaggageAncillaryOptionFragment = baggageRadioButton.getFlightsBaggageRadioButtonFragment().getRadioButton().getFlightSelectableBaggageAncillaryOptionFragment();
        if (flightSelectableBaggageAncillaryOptionFragment != null) {
            return Boolean.valueOf(flightSelectableBaggageAncillaryOptionFragment.getSelected());
        }
        return null;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC78809a m258227f(@NotNull FlightsBagAncillaryDetailsLoadedQuery.Data data) throws DataNotPresentException {
        FlightsBaggageDetailsInformationErrorFragment flightsBaggageDetailsInformationErrorFragment;
        FlightsBaggageDetailsInformationErrorFragment.ErrorMessage errorMessage;
        FlightsBaggageDetailsInformationSuccessFragment flightsBaggageDetailsInformationSuccessFragment;
        FlightsBaggageDetailsLoadedFragment flightsBaggageDetailsLoadedFragment;
        FlightsBaggageDetailsLoadedFragment flightsBaggageDetailsLoadedFragment2;
        Intrinsics.checkNotNullParameter(data, "<this>");
        FlightsBagAncillaryDetailsLoadedQuery.BaggageSelection baggageSelection = data.getFlightsAncillary().getBaggageSelection();
        FlightInfoSiteErrorFragment flightInfoSiteErrorFragment = null;
        listM165762b = null;
        List<FlightsBaggageDetailsLoadedFragment.EgcsDisplayAnalytic> listM165762b = null;
        flightInfoSiteErrorFragment = null;
        flightInfoSiteErrorFragment = null;
        FlightsBaggageDetailsLoadedFragment.BaggageInformation baggageInformation = (baggageSelection == null || (flightsBaggageDetailsLoadedFragment2 = baggageSelection.getFlightsBaggageDetailsLoadedFragment()) == null) ? null : flightsBaggageDetailsLoadedFragment2.getBaggageInformation();
        if (baggageInformation != null && (flightsBaggageDetailsInformationSuccessFragment = baggageInformation.getFlightsBaggageDetailsInformationSuccessFragment()) != null) {
            AbstractC78809a.BagDetailsModel bagDetailsModelM258228g = m258228g(flightsBaggageDetailsInformationSuccessFragment);
            FlightsBagAncillaryDetailsLoadedQuery.BaggageSelection baggageSelection2 = data.getFlightsAncillary().getBaggageSelection();
            if (baggageSelection2 != null && (flightsBaggageDetailsLoadedFragment = baggageSelection2.getFlightsBaggageDetailsLoadedFragment()) != null) {
                listM165762b = flightsBaggageDetailsLoadedFragment.m165762b();
            }
            return AbstractC78809a.BagDetailsModel.m247467b(bagDetailsModelM258228g, null, null, null, null, listM165762b, 15, null);
        }
        if (baggageInformation != null && (flightsBaggageDetailsInformationErrorFragment = baggageInformation.getFlightsBaggageDetailsInformationErrorFragment()) != null && (errorMessage = flightsBaggageDetailsInformationErrorFragment.getErrorMessage()) != null) {
            flightInfoSiteErrorFragment = errorMessage.getFlightInfoSiteErrorFragment();
        }
        if (flightInfoSiteErrorFragment != null) {
            return new AbstractC78809a.BagDetailFailure(C31354d.m93419b(flightInfoSiteErrorFragment));
        }
        throw DataNotPresentException.f45365d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [w32.n] */
    /* renamed from: g */
    public static final AbstractC78809a.BagDetailsModel m258228g(FlightsBaggageDetailsInformationSuccessFragment flightsBaggageDetailsInformationSuccessFragment) {
        JourneyAncillaryDetails journeyAncillaryDetails;
        FlightsJourneyBaggageSelectionContentFragment.JourneyContent journeyContent;
        FlightsBaggageAvailableJourneySelectionFragment flightsBaggageAvailableJourneySelectionFragment;
        FlightsBagSizeAndWeightLimitSheetFragment flightsBagSizeAndWeightLimitSheetFragment;
        String offerIdentifier = flightsBaggageDetailsInformationSuccessFragment.getOfferIdentifier();
        List<FlightsBaggageDetailsContentFragment.FlightsJourneyPill> listM166141b = flightsBaggageDetailsInformationSuccessFragment.getContent().getFlightsBaggageDetailsContentFragment().m166141b();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM166141b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            FlightsBaggageDetailsContentFragment.FlightsJourneyPill flightsJourneyPill = (FlightsBaggageDetailsContentFragment.FlightsJourneyPill) it.next();
            if (flightsJourneyPill.getFlightsPillFragment().getPill().getFlightsEGDSBasicPill() != null) {
                FlightsEGDSBasicPill flightsEGDSBasicPill = flightsJourneyPill.getFlightsPillFragment().getPill().getFlightsEGDSBasicPill();
                FlightsPillFragment.ActionAnalytic actionAnalytic = (FlightsPillFragment.ActionAnalytic) CollectionsKt.firstOrNull(flightsJourneyPill.getFlightsPillFragment().m166274a());
                journeyPill = new JourneyPill(flightsEGDSBasicPill, actionAnalytic != null ? actionAnalytic.getFlightsClickStreamAnalyticsFragment() : null);
            }
            if (journeyPill != null) {
                arrayList.add(journeyPill);
            }
        }
        List<FlightsBaggageDetailsContentFragment.JourneyAncillaryDetail> listM166142c = flightsBaggageDetailsInformationSuccessFragment.getContent().getFlightsBaggageDetailsContentFragment().m166142c();
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = listM166142c.iterator();
        while (it4.hasNext()) {
            FlightsJourneyBaggageSelectionContentFragment flightsJourneyBaggageSelectionContentFragment = ((FlightsBaggageDetailsContentFragment.JourneyAncillaryDetail) it4.next()).getFlightsJourneyBaggageSelectionContentFragment();
            if (flightsJourneyBaggageSelectionContentFragment == null || (journeyContent = flightsJourneyBaggageSelectionContentFragment.getJourneyContent()) == null || (flightsBaggageAvailableJourneySelectionFragment = journeyContent.getFlightsBaggageAvailableJourneySelectionFragment()) == null) {
                journeyAncillaryDetails = null;
            } else {
                List<FlightsBaggageAvailableJourneySelectionFragment.AncillariesPerTravelerList> listM165668a = flightsBaggageAvailableJourneySelectionFragment.m165668a();
                FlightsBaggageAvailableJourneySelectionFragment.ApplySameAncillarySwitch applySameAncillarySwitch = flightsBaggageAvailableJourneySelectionFragment.getApplySameAncillarySwitch();
                FlightsStandardSwitchFragment flightsStandardSwitchFragment = applySameAncillarySwitch != null ? applySameAncillarySwitch.getFlightsStandardSwitchFragment() : null;
                FlightsBaggageAvailableJourneySelectionFragment.NextFlightButton nextFlightButton = flightsBaggageAvailableJourneySelectionFragment.getNextFlightButton();
                FlightsBagExperienceActionButtonFragment flightsBagExperienceActionButtonFragment = nextFlightButton != null ? nextFlightButton.getFlightsBagExperienceActionButtonFragment() : null;
                FlightsBaggageAvailableJourneySelectionFragment.SheetContent sheetContent = flightsBaggageAvailableJourneySelectionFragment.getSheetContent();
                FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetDataM258232k = (sheetContent == null || (flightsBagSizeAndWeightLimitSheetFragment = sheetContent.getFlightsBagSizeAndWeightLimitSheetFragment()) == null) ? null : m258232k(flightsBagSizeAndWeightLimitSheetFragment);
                FlightsBaggageAvailableJourneySelectionFragment.BagAvailabilityMessageCard bagAvailabilityMessageCard = flightsBaggageAvailableJourneySelectionFragment.getBagAvailabilityMessageCard();
                FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment = bagAvailabilityMessageCard != null ? bagAvailabilityMessageCard.getFlightsBagEGDSStandardMessagingCardFragment() : null;
                boolean shouldApplyBagDisableLogic = flightsBaggageAvailableJourneySelectionFragment.getShouldApplyBagDisableLogic();
                List<FlightsBaggageAvailableJourneySelectionFragment.EgcsDisplayAnalytic> listM165671d = flightsBaggageAvailableJourneySelectionFragment.m165671d();
                FlightsBaggageAvailableJourneySelectionFragment.InfoLink infoLink = flightsBaggageAvailableJourneySelectionFragment.getInfoLink();
                journeyAncillaryDetails = new JourneyAncillaryDetails(listM165668a, flightsStandardSwitchFragment, flightsBagExperienceActionButtonFragment, infoLink != null ? m258230i(infoLink) : null, flightsBagSizeAndWeightLimitSheetDataM258232k, flightsBagEGDSStandardMessagingCardFragment, shouldApplyBagDisableLogic, listM165671d);
            }
            if (journeyAncillaryDetails != null) {
                arrayList2.add(journeyAncillaryDetails);
            }
        }
        return new AbstractC78809a.BagDetailsModel(offerIdentifier, arrayList, arrayList2, flightsBaggageDetailsInformationSuccessFragment.getBagSelectionToastMessages().getFlightsBagSelectionToastMessagesFragment(), null);
    }

    @NotNull
    /* renamed from: h */
    public static final HashMap<Integer, List<TravelerData>> m258229h(@NotNull List<JourneyAncillaryDetails> list) {
        int i14;
        List<TravelerData> listM123527n;
        int i15;
        Unit unit;
        FlightsBaggageRadioButtonGroupFragment flightsBaggageRadioButtonGroupFragment;
        List<JourneyAncillaryDetails> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "<this>");
        HashMap<Integer, List<TravelerData>> map = new HashMap<>();
        int size = list2.size();
        ArrayList arrayList = new ArrayList(size);
        int i16 = 0;
        while (i16 < size) {
            List<FlightsBaggageAvailableJourneySelectionFragment.AncillariesPerTravelerList> listM247527a = list2.get(i16).m247527a();
            if (listM247527a != null) {
                List<FlightsBaggageAvailableJourneySelectionFragment.AncillariesPerTravelerList> list3 = listM247527a;
                int i17 = 10;
                listM123527n = new ArrayList<>(C41064g.m123540y(list3, 10));
                for (FlightsBaggageAvailableJourneySelectionFragment.AncillariesPerTravelerList ancillariesPerTravelerList : list3) {
                    HashMap map2 = new HashMap();
                    HashMap map3 = new HashMap();
                    List<FlightsBaggagePerTravelerFragment.AncillaryOption> listM165858b = ancillariesPerTravelerList.getFlightsBaggagePerTravelerFragment().m165858b();
                    if (listM165858b != null) {
                        List<FlightsBaggagePerTravelerFragment.AncillaryOption> list4 = listM165858b;
                        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list4, i17));
                        int i18 = 0;
                        for (Object obj : list4) {
                            int i19 = i18 + 1;
                            if (i18 < 0) {
                                C41063f.m123537x();
                            }
                            FlightsBaggagePerTravelerFragment.AncillaryOption ancillaryOption = (FlightsBaggagePerTravelerFragment.AncillaryOption) obj;
                            AbstractC78820l abstractC78820lM258231j = m258231j(ancillaryOption.getFlightSelectableBaggageCardFragment());
                            if (abstractC78820lM258231j instanceof AbstractC78820l.SelectableAncillaryContent) {
                                map2.put(Integer.valueOf(i18), C86746q.m272265K(((AbstractC78820l.SelectableAncillaryContent) abstractC78820lM258231j).getSelectableAncillary().getFlightsBaggageCheckboxFragment().getCheckbox().getBagsEGDSCheckBoxFragment().getEnabled()));
                                unit = Unit.f159932a;
                                i15 = size;
                            } else {
                                if (abstractC78820lM258231j instanceof AbstractC78820l.AncillaryApplicabilityContent) {
                                    FlightSelectableBaggageCardFragment.WeightSelectionRadioGroup weightSelectionRadioGroup = ancillaryOption.getFlightSelectableBaggageCardFragment().getWeightSelectionRadioGroup();
                                    if (weightSelectionRadioGroup == null || (flightsBaggageRadioButtonGroupFragment = weightSelectionRadioGroup.getFlightsBaggageRadioButtonGroupFragment()) == null) {
                                        i15 = size;
                                        unit = null;
                                    } else {
                                        Integer numValueOf = Integer.valueOf(i18);
                                        Iterator<FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton> it = flightsBaggageRadioButtonGroupFragment.m166261a().iterator();
                                        int i24 = 0;
                                        while (true) {
                                            if (!it.hasNext()) {
                                                i15 = size;
                                                i24 = -1;
                                                break;
                                            }
                                            i15 = size;
                                            if (Intrinsics.m123810e(m258226e(it.next()), Boolean.TRUE)) {
                                                break;
                                            }
                                            i24++;
                                            size = i15;
                                        }
                                        map3.put(numValueOf, new WeightSelectionData(i24, C86746q.m272266L(ancillaryOption.getFlightSelectableBaggageCardFragment().getEnabled())));
                                    }
                                } else {
                                    i15 = size;
                                }
                                unit = Unit.f159932a;
                            }
                            arrayList2.add(unit);
                            i18 = i19;
                            size = i15;
                        }
                    }
                    listM123527n.add(new TravelerData(ancillariesPerTravelerList.getFlightsBaggagePerTravelerFragment().getTravelerIndex(), map2, map3));
                    i17 = 10;
                    size = size;
                }
                i14 = size;
            } else {
                i14 = size;
                listM123527n = C41063f.m123527n();
            }
            map.put(Integer.valueOf(i16), listM123527n);
            arrayList.add(Unit.f159932a);
            i16++;
            list2 = list;
            size = i14;
        }
        return map;
    }

    /* renamed from: i */
    public static final FlightsBagsSizeAndWeightInfoLink m258230i(FlightsBaggageAvailableJourneySelectionFragment.InfoLink infoLink) {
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

    @NotNull
    /* renamed from: j */
    public static final AbstractC78820l m258231j(@NotNull FlightSelectableBaggageCardFragment flightSelectableBaggageCardFragment) {
        String str;
        EgdsTextWrapper egdsTextWrapper;
        EgdsSpannableText egdsSpannableText;
        EgdsTextWrapper egdsTextWrapper2;
        EgdsSpannableText egdsSpannableText2;
        EgdsTextWrapper egdsTextWrapper3;
        EgdsSpannableText egdsSpannableText3;
        EgdsTextWrapper egdsTextWrapper4;
        EgdsSpannableText egdsSpannableText4;
        Intrinsics.checkNotNullParameter(flightSelectableBaggageCardFragment, "<this>");
        FlightSelectableBaggageCardFragment.SelectableBaggageAncillary selectableBaggageAncillary = flightSelectableBaggageCardFragment.getSelectableBaggageAncillary();
        String text = null;
        if (selectableBaggageAncillary != null) {
            FlightSelectableBaggageCardFragment.Icon icon = flightSelectableBaggageCardFragment.getIcon();
            FlightSelectableBaggageCardFragment.Label label = flightSelectableBaggageCardFragment.getLabel();
            String text2 = (label == null || (egdsTextWrapper4 = label.getEgdsTextWrapper()) == null || (egdsSpannableText4 = egdsTextWrapper4.getEgdsSpannableText()) == null) ? null : egdsSpannableText4.getText();
            str = text2 != null ? text2 : "";
            FlightSelectableBaggageCardFragment.SubLabel subLabel = flightSelectableBaggageCardFragment.getSubLabel();
            if (subLabel != null && (egdsTextWrapper3 = subLabel.getEgdsTextWrapper()) != null && (egdsSpannableText3 = egdsTextWrapper3.getEgdsSpannableText()) != null) {
                text = egdsSpannableText3.getText();
            }
            return new AbstractC78820l.SelectableAncillaryContent(selectableBaggageAncillary, new BaggageCardInfo(icon, str, text));
        }
        FlightSelectableBaggageCardFragment.AncillaryApplicability ancillaryApplicability = flightSelectableBaggageCardFragment.getAncillaryApplicability();
        if (ancillaryApplicability == null) {
            return AbstractC78820l.b.f323462a;
        }
        FlightSelectableBaggageCardFragment.Icon icon2 = flightSelectableBaggageCardFragment.getIcon();
        FlightSelectableBaggageCardFragment.Label label2 = flightSelectableBaggageCardFragment.getLabel();
        String text3 = (label2 == null || (egdsTextWrapper2 = label2.getEgdsTextWrapper()) == null || (egdsSpannableText2 = egdsTextWrapper2.getEgdsSpannableText()) == null) ? null : egdsSpannableText2.getText();
        str = text3 != null ? text3 : "";
        FlightSelectableBaggageCardFragment.SubLabel subLabel2 = flightSelectableBaggageCardFragment.getSubLabel();
        if (subLabel2 != null && (egdsTextWrapper = subLabel2.getEgdsTextWrapper()) != null && (egdsSpannableText = egdsTextWrapper.getEgdsSpannableText()) != null) {
            text = egdsSpannableText.getText();
        }
        return new AbstractC78820l.AncillaryApplicabilityContent(ancillaryApplicability, flightSelectableBaggageCardFragment.getBagSelectionExpando(), flightSelectableBaggageCardFragment.getWeightSelectionRadioGroup(), new BaggageCardInfo(icon2, str, text));
    }

    /* renamed from: k */
    public static final FlightsBagSizeAndWeightLimitSheetData m258232k(FlightsBagSizeAndWeightLimitSheetFragment flightsBagSizeAndWeightLimitSheetFragment) {
        List listM123527n;
        List<FlightsBagSizeAndWeightLimitSheetFragment.EgcsDisplayAnalytic> listM166197b = flightsBagSizeAndWeightLimitSheetFragment.m166197b();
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
        FlightsSheetMessageContent flightsSheetMessageContent = new FlightsSheetMessageContent(m258224c(flightsBagSizeAndWeightLimitSheetFragment), m258225d(flightsBagSizeAndWeightLimitSheetFragment));
        FlightsBagSheetFragment.Icon icon = flightsBagSizeAndWeightLimitSheetFragment.getSheet().getFlightsBagSheetFragment().getIcon();
        String token = icon != null ? icon.getToken() : null;
        if (token == null) {
            token = "";
        }
        FlightsBagSizeAndWeightLimitSheetFragment.Title title = flightsBagSizeAndWeightLimitSheetFragment.getTitle();
        return new FlightsBagSizeAndWeightLimitSheetData(listM123527n, flightsSheetMessageContent, title != null ? title.getEGDSHeadingFragment() : null, token);
    }
}
