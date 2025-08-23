package bi1;

import ci1.AddToTrip;
import ci1.ModifyTrip;
import ci1.Offers;
import ci1.PriceDetails;
import ci1.RemoveTrip;
import ci1.Selection;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p707wk.OfferTripUpdateButtonsFragment;
import p707wk.Offers;
import r72.InterfaceC63813b;
import sk.OfferDetailsLazyQuery;
import uz2.AbstractC76863d;

/* compiled from: LXOfferUpdateMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lbi1/c;", "Lr72/b;", "Lsk/k$c;", "Lci1/p;", "<init>", "()V", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsk/k$c;)Lci1/p;", "b", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bi1.c */
/* loaded from: classes18.dex */
public final class C6599c implements InterfaceC63813b<OfferDetailsLazyQuery.Data, Offers> {
    /* renamed from: b */
    public final Offers m28678b(OfferDetailsLazyQuery.Data cVar) {
        OfferTripUpdateButtonsFragment offerTripUpdateButtonsFragment;
        OfferTripUpdateButtonsFragment offerTripUpdateButtonsFragment2;
        OfferTripUpdateButtonsFragment offerTripUpdateButtonsFragment3;
        p707wk.Offers offersM215616a = cVar.getActivityInfo().getOfferComponent().getOffers();
        EgdsButton egdsButton = offersM215616a.getBookButton().getEgdsButton();
        Offers.CreateTripAction createTripAction = offersM215616a.getCreateTripAction();
        Offers.Description description = offersM215616a.getDescription();
        String elementId = offersM215616a.getElementId();
        Offers.Features features = offersM215616a.getFeatures();
        String heading = offersM215616a.getHeading();
        List<Selection> listM28669k = C6597a.m28669k(offersM215616a.m251045h());
        PriceDetails priceDetailsM28665g = C6597a.m28665g(offersM215616a.getPriceDetails());
        Offers.TripUpdateButtons tripUpdateButtons = offersM215616a.getTripUpdateButtons();
        ModifyTrip modifyTripM28663e = null;
        AddToTrip addToTripM28661c = (tripUpdateButtons == null || (offerTripUpdateButtonsFragment3 = tripUpdateButtons.getOfferTripUpdateButtonsFragment()) == null) ? null : C6597a.m28661c(offerTripUpdateButtonsFragment3);
        Offers.TripUpdateButtons tripUpdateButtons2 = offersM215616a.getTripUpdateButtons();
        RemoveTrip removeTripM28670l = (tripUpdateButtons2 == null || (offerTripUpdateButtonsFragment2 = tripUpdateButtons2.getOfferTripUpdateButtonsFragment()) == null) ? null : C6597a.m28670l(offerTripUpdateButtonsFragment2);
        Offers.TripUpdateButtons tripUpdateButtons3 = offersM215616a.getTripUpdateButtons();
        if (tripUpdateButtons3 != null && (offerTripUpdateButtonsFragment = tripUpdateButtons3.getOfferTripUpdateButtonsFragment()) != null) {
            modifyTripM28663e = C6597a.m28663e(offerTripUpdateButtonsFragment);
        }
        return new ci1.Offers(egdsButton, createTripAction, description, elementId, features, heading, listM28669k, priceDetailsM28665g, addToTripM28661c, removeTripM28670l, modifyTripM28663e);
    }

    @Override // r72.InterfaceC63813b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ci1.Offers mo28671a(OfferDetailsLazyQuery.Data remote) {
        if (remote != null) {
            return m28678b(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public AbstractC76863d<ci1.Offers> m28680d(@NotNull AbstractC76863d<OfferDetailsLazyQuery.Data> abstractC76863d) {
        return InterfaceC63813b.a.m198562a(this, abstractC76863d);
    }
}
