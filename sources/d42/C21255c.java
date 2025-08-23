package d42;

import as.EGDSLocalizedTextFragment;
import as.FlightsUIFloatingActionButtonFragment;
import c42.AbstractC7502b;
import c42.AbstractC7505e;
import c42.EnumC7510j;
import c42.SeatAutoProgressionAccessibilityMessages;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g42.InterfaceC28873a;
import ge.EgdsSpannableText;
import ge.EgdsTextWrapper;
import ge.EgdsToast;
import h42.C31354d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p516pp.FlightsSeatAncillaryDetailsLoadedQuery;
import p582rp.CabinToastMessagesFragment;
import p582rp.FlightsJourneySeatCabinFailureFragment;
import p582rp.FlightsJourneySeatMapCabinSectionsSuccessFragment;
import p582rp.FlightsSeatAccessibilityMessagesFragment;
import p582rp.FlightsSeatFooterFragment;
import p582rp.FlightsSeatSelectionFooterFragment;
import p582rp.FlightsTravelerTabsFragment;
import p818zp.FlightInfoSiteErrorFragment;
import re.IconFragment;
import uz2.AbstractC76863d;
import y22.C84728h;
import y22.LegendFloatingButton;

/* compiled from: SeatDetailsMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Ld42/c;", "Lg42/a;", "Lpp/a$c;", "Lc42/e;", "<init>", "()V", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpp/a$c;)Lc42/e;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d42.c */
/* loaded from: classes19.dex */
public final class C21255c implements InterfaceC28873a<FlightsSeatAncillaryDetailsLoadedQuery.Data, AbstractC7505e> {
    /* renamed from: b */
    public final AbstractC7505e m62406b(FlightsSeatAncillaryDetailsLoadedQuery.Data data) {
        Collection collectionM123527n;
        List listM123527n;
        List listM123527n2;
        List listM123527n3;
        LegendFloatingButton legendFloatingButton;
        List listM123527n4;
        List<String> listM123527n5;
        List<FlightsSeatAncillaryDetailsLoadedQuery.JourneySeatMapCabinSection> listM189728b;
        Collection collectionM123527n2;
        FlightsJourneySeatMapCabinSectionsSuccessFragment.JourneySeatContent journeySeatContent;
        List<FlightsJourneySeatMapCabinSectionsSuccessFragment.SeatsConfirmedDetail> listM206621f;
        FlightsSeatAncillaryDetailsLoadedQuery.LegendButton legendButton;
        FlightsUIFloatingActionButtonFragment flightsUIFloatingActionButtonFragment;
        IconFragment iconFragment;
        FlightsSeatFooterFragment flightsSeatFooterFragment;
        List<FlightsSeatFooterFragment.LegendFooter> listM206724a;
        FlightsSeatFooterFragment flightsSeatFooterFragment2;
        FlightsSeatFooterFragment.SeatSelectionFooter seatSelectionFooter;
        List<FlightsSeatAncillaryDetailsLoadedQuery.JourneySeatMapCabinSection> listM189728b2;
        Object seatCellDataFailure;
        EgdsTextWrapper egdsTextWrapper;
        EgdsSpannableText egdsSpannableText;
        List<FlightsSeatAncillaryDetailsLoadedQuery.FlightsJourneyPill> listM189727a;
        FlightsSeatAncillaryDetailsLoadedQuery.TravelerTabs travelerTabs;
        FlightsSeatAncillaryDetailsLoadedQuery.SeatAccessibilityMessages seatAccessibilityMessages;
        FlightsSeatAccessibilityMessagesFragment flightsSeatAccessibilityMessagesFragment;
        FlightsSeatAncillaryDetailsLoadedQuery.Content content;
        List<FlightsSeatAncillaryDetailsLoadedQuery.JourneySeatMapCabinSection> listM189728b3;
        FlightsJourneySeatMapCabinSectionsSuccessFragment.JourneySeatContent journeySeatContent2;
        FlightsJourneySeatMapCabinSectionsSuccessFragment.CabinToastMessages cabinToastMessages;
        CabinToastMessagesFragment cabinToastMessagesFragment;
        CabinToastMessagesFragment.SeatMessage seatMessage;
        EgdsToast egdsToast;
        FlightsSeatAncillaryDetailsLoadedQuery.SeatSelectionToastMessages seatSelectionToastMessages;
        FlightsSeatAncillaryDetailsLoadedQuery.SeatUnselectionErrorMessage seatUnselectionErrorMessage;
        FlightsSeatAncillaryDetailsLoadedQuery.SeatSelectionToastMessages seatSelectionToastMessages2;
        FlightsSeatAncillaryDetailsLoadedQuery.SeatSelectionErrorMessage seatSelectionErrorMessage;
        FlightsSeatAncillaryDetailsLoadedQuery.ErrorMessage errorMessage;
        FlightInfoSiteErrorFragment flightInfoSiteErrorFragment;
        if (data.getFlightsAncillary().getSeatSelection() == null) {
            return null;
        }
        FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded onFlightsSeatDetailsLoaded = data.getFlightsAncillary().getSeatSelection().getOnFlightsSeatDetailsLoaded();
        if (onFlightsSeatDetailsLoaded != null && (errorMessage = onFlightsSeatDetailsLoaded.getErrorMessage()) != null && (flightInfoSiteErrorFragment = errorMessage.getFlightInfoSiteErrorFragment()) != null) {
            return new AbstractC7505e.SeatDetailFailure(C31354d.m93419b(flightInfoSiteErrorFragment));
        }
        FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded onFlightsSeatDetailsLoaded2 = data.getFlightsAncillary().getSeatSelection().getOnFlightsSeatDetailsLoaded();
        FlightsSeatAncillaryDetailsLoadedQuery.Content content2 = onFlightsSeatDetailsLoaded2 != null ? onFlightsSeatDetailsLoaded2.getContent() : null;
        FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded onFlightsSeatDetailsLoaded3 = data.getFlightsAncillary().getSeatSelection().getOnFlightsSeatDetailsLoaded();
        FlightsSeatAncillaryDetailsLoadedQuery.Footer footer = onFlightsSeatDetailsLoaded3 != null ? onFlightsSeatDetailsLoaded3.getFooter() : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded onFlightsSeatDetailsLoaded4 = data.getFlightsAncillary().getSeatSelection().getOnFlightsSeatDetailsLoaded();
        List listM123518e = C41062e.m123518e((onFlightsSeatDetailsLoaded4 == null || (seatSelectionToastMessages2 = onFlightsSeatDetailsLoaded4.getSeatSelectionToastMessages()) == null || (seatSelectionErrorMessage = seatSelectionToastMessages2.getSeatSelectionErrorMessage()) == null) ? null : seatSelectionErrorMessage.getEGDSLocalizedTextFragment());
        FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded onFlightsSeatDetailsLoaded5 = data.getFlightsAncillary().getSeatSelection().getOnFlightsSeatDetailsLoaded();
        List listM123518e2 = C41062e.m123518e((onFlightsSeatDetailsLoaded5 == null || (seatSelectionToastMessages = onFlightsSeatDetailsLoaded5.getSeatSelectionToastMessages()) == null || (seatUnselectionErrorMessage = seatSelectionToastMessages.getSeatUnselectionErrorMessage()) == null) ? null : seatUnselectionErrorMessage.getEGDSLocalizedTextFragment());
        linkedHashMap.put(EnumC7510j.f38775d, listM123518e);
        linkedHashMap.put(EnumC7510j.f38776e, listM123518e2);
        FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded onFlightsSeatDetailsLoaded6 = data.getFlightsAncillary().getSeatSelection().getOnFlightsSeatDetailsLoaded();
        if (onFlightsSeatDetailsLoaded6 == null || (content = onFlightsSeatDetailsLoaded6.getContent()) == null || (listM189728b3 = content.m189728b()) == null) {
            collectionM123527n = C41063f.m123527n();
        } else {
            List<FlightsSeatAncillaryDetailsLoadedQuery.JourneySeatMapCabinSection> list = listM189728b3;
            collectionM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                FlightsJourneySeatMapCabinSectionsSuccessFragment flightsJourneySeatMapCabinSectionsSuccessFragment = ((FlightsSeatAncillaryDetailsLoadedQuery.JourneySeatMapCabinSection) it.next()).getFlightsJourneySeatMapCabinSectionsSuccessFragment();
                String text = (flightsJourneySeatMapCabinSectionsSuccessFragment == null || (journeySeatContent2 = flightsJourneySeatMapCabinSectionsSuccessFragment.getJourneySeatContent()) == null || (cabinToastMessages = journeySeatContent2.getCabinToastMessages()) == null || (cabinToastMessagesFragment = cabinToastMessages.getCabinToastMessagesFragment()) == null || (seatMessage = cabinToastMessagesFragment.getSeatMessage()) == null || (egdsToast = seatMessage.getEgdsToast()) == null) ? null : egdsToast.getText();
                collectionM123527n.add(new EGDSLocalizedTextFragment(null, null, C41063f.m123527n(), "", text == null ? "" : text));
            }
        }
        linkedHashMap.put(EnumC7510j.f38777f, collectionM123527n);
        FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded onFlightsSeatDetailsLoaded7 = data.getFlightsAncillary().getSeatSelection().getOnFlightsSeatDetailsLoaded();
        SeatAutoProgressionAccessibilityMessages seatAutoProgressionAccessibilityMessages = (onFlightsSeatDetailsLoaded7 == null || (seatAccessibilityMessages = onFlightsSeatDetailsLoaded7.getSeatAccessibilityMessages()) == null || (flightsSeatAccessibilityMessagesFragment = seatAccessibilityMessages.getFlightsSeatAccessibilityMessagesFragment()) == null) ? null : new SeatAutoProgressionAccessibilityMessages(flightsSeatAccessibilityMessagesFragment.getAutoProgressionJourneyMessage().getEGDSLocalizedTextFragment().getText(), flightsSeatAccessibilityMessagesFragment.getAutoProgressionTravelerMessage().getEGDSLocalizedTextFragment().getText());
        FlightsTravelerTabsFragment flightsTravelerTabsFragment = (content2 == null || (travelerTabs = content2.getTravelerTabs()) == null) ? null : travelerTabs.getFlightsTravelerTabsFragment();
        if (content2 == null || (listM189727a = content2.m189727a()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            List<FlightsSeatAncillaryDetailsLoadedQuery.FlightsJourneyPill> list2 = listM189727a;
            listM123527n = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                listM123527n.add(((FlightsSeatAncillaryDetailsLoadedQuery.FlightsJourneyPill) it4.next()).getFlightsPillFragment());
            }
        }
        if (content2 == null || (listM189728b2 = content2.m189728b()) == null) {
            listM123527n2 = null;
        } else {
            listM123527n2 = new ArrayList();
            for (FlightsSeatAncillaryDetailsLoadedQuery.JourneySeatMapCabinSection journeySeatMapCabinSection : listM189728b2) {
                FlightsJourneySeatMapCabinSectionsSuccessFragment flightsJourneySeatMapCabinSectionsSuccessFragment2 = journeySeatMapCabinSection.getFlightsJourneySeatMapCabinSectionsSuccessFragment();
                if (flightsJourneySeatMapCabinSectionsSuccessFragment2 != null) {
                    FlightsJourneySeatMapCabinSectionsSuccessFragment.CabinClass cabinClass = flightsJourneySeatMapCabinSectionsSuccessFragment2.getJourneySeatContent().getCabinClass();
                    String text2 = (cabinClass == null || (egdsTextWrapper = cabinClass.getEgdsTextWrapper()) == null || (egdsSpannableText = egdsTextWrapper.getEgdsSpannableText()) == null) ? null : egdsSpannableText.getText();
                    if (text2 == null) {
                        text2 = "";
                    }
                    seatCellDataFailure = new AbstractC7502b.SeatCellData(flightsJourneySeatMapCabinSectionsSuccessFragment2.getJourneySeatContent().getSeatMapGridDetails().getFlightsSeatMapGridDetailsFragment(), text2, flightsJourneySeatMapCabinSectionsSuccessFragment2.getJourneySeatContent().m206619d());
                } else {
                    FlightsJourneySeatCabinFailureFragment flightsJourneySeatCabinFailureFragment = journeySeatMapCabinSection.getFlightsJourneySeatCabinFailureFragment();
                    seatCellDataFailure = flightsJourneySeatCabinFailureFragment != null ? new AbstractC7502b.SeatCellDataFailure(C31354d.m93419b(flightsJourneySeatCabinFailureFragment.getErrorMessage().getFlightInfoSiteErrorFragment())) : null;
                }
                if (seatCellDataFailure != null) {
                    listM123527n2.add(seatCellDataFailure);
                }
            }
        }
        if (listM123527n2 == null) {
            listM123527n2 = C41063f.m123527n();
        }
        List list3 = listM123527n2;
        FlightsSeatSelectionFooterFragment flightsSeatSelectionFooterFragment = (footer == null || (flightsSeatFooterFragment2 = footer.getFlightsSeatFooterFragment()) == null || (seatSelectionFooter = flightsSeatFooterFragment2.getSeatSelectionFooter()) == null) ? null : seatSelectionFooter.getFlightsSeatSelectionFooterFragment();
        if (footer == null || (flightsSeatFooterFragment = footer.getFlightsSeatFooterFragment()) == null || (listM206724a = flightsSeatFooterFragment.m206724a()) == null) {
            listM123527n3 = C41063f.m123527n();
        } else {
            List<FlightsSeatFooterFragment.LegendFooter> list4 = listM206724a;
            listM123527n3 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it5 = list4.iterator();
            while (it5.hasNext()) {
                listM123527n3.add(((FlightsSeatFooterFragment.LegendFooter) it5.next()).getFlightsSeatAncillaryLegendDetailsFooterFragment());
            }
        }
        List list5 = listM123527n3;
        if (content2 == null || (legendButton = content2.getLegendButton()) == null || (flightsUIFloatingActionButtonFragment = legendButton.getFlightsUIFloatingActionButtonFragment()) == null) {
            legendFloatingButton = null;
        } else {
            String primary = flightsUIFloatingActionButtonFragment.getPrimary();
            String accessibility = flightsUIFloatingActionButtonFragment.getAccessibility();
            FlightsUIFloatingActionButtonFragment.Analytics analytics = flightsUIFloatingActionButtonFragment.getAnalytics();
            ClientSideAnalytics clientSideAnalytics = analytics != null ? analytics.getClientSideAnalytics() : null;
            FlightsUIFloatingActionButtonFragment.Icon icon = flightsUIFloatingActionButtonFragment.getIcon();
            legendFloatingButton = new LegendFloatingButton(primary, accessibility, clientSideAnalytics, (icon == null || (iconFragment = icon.getIconFragment()) == null) ? null : C84728h.m266730b(iconFragment, flightsUIFloatingActionButtonFragment.getIcon().getIconFragment().getSize()));
        }
        if (content2 == null || (listM189728b = content2.m189728b()) == null) {
            listM123527n4 = C41063f.m123527n();
        } else {
            List<FlightsSeatAncillaryDetailsLoadedQuery.JourneySeatMapCabinSection> list6 = listM189728b;
            listM123527n4 = new ArrayList(C41064g.m123540y(list6, 10));
            Iterator<T> it6 = list6.iterator();
            while (it6.hasNext()) {
                FlightsJourneySeatMapCabinSectionsSuccessFragment flightsJourneySeatMapCabinSectionsSuccessFragment3 = ((FlightsSeatAncillaryDetailsLoadedQuery.JourneySeatMapCabinSection) it6.next()).getFlightsJourneySeatMapCabinSectionsSuccessFragment();
                if (flightsJourneySeatMapCabinSectionsSuccessFragment3 == null || (journeySeatContent = flightsJourneySeatMapCabinSectionsSuccessFragment3.getJourneySeatContent()) == null || (listM206621f = journeySeatContent.m206621f()) == null) {
                    collectionM123527n2 = C41063f.m123527n();
                } else {
                    List<FlightsJourneySeatMapCabinSectionsSuccessFragment.SeatsConfirmedDetail> list7 = listM206621f;
                    collectionM123527n2 = new ArrayList(C41064g.m123540y(list7, 10));
                    Iterator<T> it7 = list7.iterator();
                    while (it7.hasNext()) {
                        collectionM123527n2.add(((FlightsJourneySeatMapCabinSectionsSuccessFragment.SeatsConfirmedDetail) it7.next()).getFlightsSeatConfirmedDetailsFragment());
                    }
                }
                listM123527n4.add(collectionM123527n2);
            }
        }
        List list8 = listM123527n4;
        FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded onFlightsSeatDetailsLoaded8 = data.getFlightsAncillary().getSeatSelection().getOnFlightsSeatDetailsLoaded();
        String offerIdentifier = onFlightsSeatDetailsLoaded8 != null ? onFlightsSeatDetailsLoaded8.getOfferIdentifier() : null;
        if (content2 == null || (listM123527n5 = content2.m189731e()) == null) {
            listM123527n5 = C41063f.m123527n();
        }
        List<String> list9 = listM123527n5;
        FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded onFlightsSeatDetailsLoaded9 = data.getFlightsAncillary().getSeatSelection().getOnFlightsSeatDetailsLoaded();
        return new AbstractC7505e.SeatDetailsModel(listM123527n, flightsTravelerTabsFragment, list3, flightsSeatSelectionFooterFragment, onFlightsSeatDetailsLoaded9 != null ? onFlightsSeatDetailsLoaded9.m189749b() : null, list5, legendFloatingButton, list8, offerIdentifier, list9, linkedHashMap, seatAutoProgressionAccessibilityMessages);
    }

    @Override // g42.InterfaceC28873a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC7505e mo62401a(FlightsSeatAncillaryDetailsLoadedQuery.Data remote) {
        if (remote != null) {
            return m62406b(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public AbstractC76863d<AbstractC7505e> m62408d(@NotNull AbstractC76863d<FlightsSeatAncillaryDetailsLoadedQuery.Data> abstractC76863d) {
        return InterfaceC28873a.a.m85999a(this, abstractC76863d);
    }
}
