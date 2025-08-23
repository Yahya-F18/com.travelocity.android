package bi1;

import ci1.AddToTrip;
import ci1.DateRange;
import ci1.Dates;
import ci1.LXOfferComponentResult;
import ci1.OfferDate;
import ci1.Offers;
import ci1.PriceDetails;
import ci1.RemoveTrip;
import ci1.Selection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import java.util.ArrayList;
import java.util.List;
import ke.EGDSDateRangeFragment;
import ke.EGDSDateRangeResultFragment;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.zl0;
import org.jetbrains.annotations.NotNull;
import p707wk.OfferTripUpdateButtonsFragment;
import p707wk.Offers;
import p707wk.OffersListComponent;
import r72.InterfaceC63813b;
import sk.AndroidActivityDetailsActivityOffersComponentQuery;
import uz2.AbstractC76863d;

/* compiled from: LXOfferMapper.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\bJ#\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lbi1/b;", "Lr72/b;", "Lsk/j$c;", "Lci1/h;", "<init>", "()V", "remote", PhoneLaunchActivity.TAG, "(Lsk/j$c;)Lci1/h;", "e", "", "Lwk/ic$b;", "Lci1/p;", "b", "(Ljava/util/List;)Ljava/util/List;", "Lwk/ic$a;", "Lci1/e;", "d", "(Lwk/ic$a;)Lci1/e;", "Lke/j0$b;", "Lci1/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lke/j0$b;)Lci1/n;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bi1.b */
/* loaded from: classes18.dex */
public final class C6598b implements InterfaceC63813b<AndroidActivityDetailsActivityOffersComponentQuery.Data, LXOfferComponentResult> {
    /* renamed from: b */
    public final List<Offers> m28672b(List<OffersListComponent.Offer> list) {
        OfferTripUpdateButtonsFragment offerTripUpdateButtonsFragment;
        OfferTripUpdateButtonsFragment offerTripUpdateButtonsFragment2;
        OfferTripUpdateButtonsFragment offerTripUpdateButtonsFragment3;
        if (list == null) {
            return null;
        }
        List<OffersListComponent.Offer> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (OffersListComponent.Offer offer : list2) {
            EgdsButton egdsButton = offer.getOffers().getBookButton().getEgdsButton();
            Offers.CreateTripAction createTripAction = offer.getOffers().getCreateTripAction();
            Offers.Description description = offer.getOffers().getDescription();
            String elementId = offer.getOffers().getElementId();
            Offers.Features features = offer.getOffers().getFeatures();
            String heading = offer.getOffers().getHeading();
            List<Selection> listM28669k = C6597a.m28669k(offer.getOffers().m251045h());
            PriceDetails priceDetailsM28665g = C6597a.m28665g(offer.getOffers().getPriceDetails());
            Offers.TripUpdateButtons tripUpdateButtons = offer.getOffers().getTripUpdateButtons();
            AddToTrip addToTripM28661c = (tripUpdateButtons == null || (offerTripUpdateButtonsFragment3 = tripUpdateButtons.getOfferTripUpdateButtonsFragment()) == null) ? null : C6597a.m28661c(offerTripUpdateButtonsFragment3);
            Offers.TripUpdateButtons tripUpdateButtons2 = offer.getOffers().getTripUpdateButtons();
            RemoveTrip removeTripM28670l = (tripUpdateButtons2 == null || (offerTripUpdateButtonsFragment2 = tripUpdateButtons2.getOfferTripUpdateButtonsFragment()) == null) ? null : C6597a.m28670l(offerTripUpdateButtonsFragment2);
            Offers.TripUpdateButtons tripUpdateButtons3 = offer.getOffers().getTripUpdateButtons();
            arrayList.add(new ci1.Offers(egdsButton, createTripAction, description, elementId, features, heading, listM28669k, priceDetailsM28665g, addToTripM28661c, removeTripM28670l, (tripUpdateButtons3 == null || (offerTripUpdateButtonsFragment = tripUpdateButtons3.getOfferTripUpdateButtonsFragment()) == null) ? null : C6597a.m28663e(offerTripUpdateButtonsFragment)));
        }
        return arrayList;
    }

    /* renamed from: c */
    public final OfferDate m28673c(EGDSDateRangeResultFragment.Date date) {
        return new OfferDate(date.getDate().getDay(), date.getDate().getMonth(), date.getDate().getYear());
    }

    /* renamed from: d */
    public final DateRange m28674d(OffersListComponent.DateRange dateRange) {
        List<EGDSDateRangeFragment.Result> listM120622a = dateRange.getEGDSDateRangeFragment().m120622a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM120622a, 10));
        for (EGDSDateRangeFragment.Result result : listM120622a) {
            String label = result.getEGDSDateRangeResultFragment().getLabel();
            OfferDate offerDateM28673c = m28673c(result.getEGDSDateRangeResultFragment().getDate());
            zl0 theme = result.getEGDSDateRangeResultFragment().getTheme();
            String accessibility = result.getEGDSDateRangeResultFragment().getAccessibility();
            Boolean selected = result.getEGDSDateRangeResultFragment().getSelected();
            EGDSDateRangeResultFragment.Analytics analytics = result.getEGDSDateRangeResultFragment().getAnalytics();
            arrayList.add(new Dates(label, offerDateM28673c, theme, accessibility, selected, analytics != null ? analytics.getClientSideAnalytics() : null));
        }
        return new DateRange(arrayList);
    }

    /* renamed from: e */
    public final LXOfferComponentResult m28675e(AndroidActivityDetailsActivityOffersComponentQuery.Data cVar) {
        OffersListComponent.DateRange dateRange;
        AndroidActivityDetailsActivityOffersComponentQuery.OffersListComponent eVarM215599a;
        AndroidActivityDetailsActivityOffersComponentQuery.OffersComponent dVarM215595a = cVar.getActivityInfo().getOffersComponent();
        OffersListComponent offersListComponentM215600a = (dVarM215595a == null || (eVarM215599a = dVarM215595a.getOffersListComponent()) == null) ? null : eVarM215599a.getOffersListComponent();
        List<ci1.Offers> listM28672b = m28672b(offersListComponentM215600a != null ? offersListComponentM215600a.m251391c() : null);
        DateRange dateRangeM28674d = (offersListComponentM215600a == null || (dateRange = offersListComponentM215600a.getDateRange()) == null) ? null : m28674d(dateRange);
        AndroidActivityDetailsActivityOffersComponentQuery.OffersMessage fVarM215596b = cVar.getActivityInfo().getOffersMessage();
        return new LXOfferComponentResult(listM28672b, dateRangeM28674d, fVarM215596b != null ? fVarM215596b.getPrimary() : null);
    }

    @Override // r72.InterfaceC63813b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public LXOfferComponentResult mo28671a(AndroidActivityDetailsActivityOffersComponentQuery.Data remote) {
        if (remote != null) {
            return m28675e(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public AbstractC76863d<LXOfferComponentResult> m28677g(@NotNull AbstractC76863d<AndroidActivityDetailsActivityOffersComponentQuery.Data> abstractC76863d) {
        return InterfaceC63813b.a.m198562a(this, abstractC76863d);
    }
}
