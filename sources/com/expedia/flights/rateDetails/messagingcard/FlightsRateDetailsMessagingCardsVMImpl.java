package com.expedia.flights.rateDetails.messagingcard;

import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import md0.qz0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsPlacard;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FlightsRateDetailsMessagingCardsVMImpl.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0016\b\u0001\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u001cR \u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVMImpl;", "Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;", "Lvt3/b;", "", "Llq/pc;", "messagingCardResponseSubject", "Lcom/expedia/flights/search/FlightsSearchHandler;", "searchHandler", "<init>", "(Lvt3/b;Lcom/expedia/flights/search/FlightsSearchHandler;)V", "getMessagingCards", "()Ljava/util/List;", "Llq/p1;", "flightsAction", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "", "handleMessagingCardClicks", "(Llq/p1;Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "Lvt3/b;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "flightsRateDetailsResponseReceived", "getFlightsRateDetailsResponseReceived", "()Lvt3/b;", "messagingCardResponse", "Ljava/util/List;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsMessagingCardsVMImpl implements FlightsRateDetailsMessagingCardsVM {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Unit> flightsRateDetailsResponseReceived;
    private List<FlightsPlacard> messagingCardResponse;

    @NotNull
    private final C78332b<List<FlightsPlacard>> messagingCardResponseSubject;

    @NotNull
    private final FlightsSearchHandler searchHandler;

    public FlightsRateDetailsMessagingCardsVMImpl(@NotNull C78332b<List<FlightsPlacard>> messagingCardResponseSubject, @NotNull FlightsSearchHandler searchHandler) {
        Intrinsics.checkNotNullParameter(messagingCardResponseSubject, "messagingCardResponseSubject");
        Intrinsics.checkNotNullParameter(searchHandler, "searchHandler");
        this.messagingCardResponseSubject = messagingCardResponseSubject;
        this.searchHandler = searchHandler;
        this.compositeDisposable = new C83961b();
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.flightsRateDetailsResponseReceived = c78332bM246056c;
        InterfaceC83962c interfaceC83962cSubscribe = messagingCardResponseSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCardsVMImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<FlightsPlacard> list) {
                FlightsRateDetailsMessagingCardsVMImpl.this.messagingCardResponse = list;
                FlightsRateDetailsMessagingCardsVMImpl.this.getFlightsRateDetailsResponseReceived().onNext(Unit.f159932a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener
    @NotNull
    public C78332b<Unit> getFlightsRateDetailsResponseReceived() {
        return this.flightsRateDetailsResponseReceived;
    }

    @Override // com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCardsVM
    public List<FlightsPlacard> getMessagingCards() {
        return this.messagingCardResponse;
    }

    @Override // com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCardsVM
    public void handleMessagingCardClicks(FlightsAction flightsAction, @NotNull FlightsNavigationSource navigationSource) throws Throwable {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        if (flightsAction == null || flightsAction.getType() != qz0.f198808y) {
            return;
        }
        FlightsSearchHandler flightsSearchHandler = this.searchHandler;
        FlightsAction.JourneySearchCriteria journeySearchCriteria = flightsAction.getJourneySearchCriteria();
        flightsSearchHandler.retryFlightSearch(0, journeySearchCriteria != null ? journeySearchCriteria.getFlightsJourneySearchCriteria() : null);
        navigationSource.navigateFromRateDetailsToResults(flightsAction);
    }
}
