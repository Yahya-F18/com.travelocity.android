package com.expedia.bookings.itin.common.pricing.rewards.activity;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightItinViewReceiptViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinViewReceiptViewModelImpl;", "Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringProvider", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "tripsTracking", "Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;", "guestAndSharedHelper", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "<init>", "(Lvt3/a;Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;)V", "Lvt3/b;", "", "viewReceiptClickSubject", "Lvt3/b;", "getViewReceiptClickSubject", "()Lvt3/b;", "showReceiptSubject", "getShowReceiptSubject", "viewReceiptLaunchParamsSubject", "Lvt3/a;", "getViewReceiptLaunchParamsSubject", "()Lvt3/a;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightItinViewReceiptViewModelImpl implements ItinViewReceiptViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> showReceiptSubject;

    @NotNull
    private final C78332b<Unit> viewReceiptClickSubject;

    @NotNull
    private final C78331a<Itin> viewReceiptLaunchParamsSubject;

    public FlightItinViewReceiptViewModelImpl(@NotNull final C78331a<Itin> itinSubject, @NotNull final WebViewLauncher webViewLauncher, @NotNull final StringSource stringProvider, @NotNull final ITripsTracking tripsTracking, @NotNull final GuestAndSharedHelper guestAndSharedHelper, @NotNull final ItinIdentifier identifier) {
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(tripsTracking, "tripsTracking");
        Intrinsics.checkNotNullParameter(guestAndSharedHelper, "guestAndSharedHelper");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.viewReceiptClickSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showReceiptSubject = c78332bM246056c2;
        C78331a<Itin> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.viewReceiptLaunchParamsSubject = c78331aM246046c;
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinViewReceiptViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                if (itin.getItineraryReceiptURL() != null) {
                    FlightItinViewReceiptViewModelImpl.this.getShowReceiptSubject().onNext(Unit.f159932a);
                }
            }
        });
        getViewReceiptClickSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinViewReceiptViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                Itin itinM246049e = itinSubject.m246049e();
                if (itinM246049e != null) {
                    StringSource stringSource = stringProvider;
                    WebViewLauncher webViewLauncher2 = webViewLauncher;
                    GuestAndSharedHelper guestAndSharedHelper2 = guestAndSharedHelper;
                    ItinIdentifier itinIdentifier = identifier;
                    ITripsTracking iTripsTracking = tripsTracking;
                    String title = itinM246049e.getTitle();
                    String itineraryReceiptURL = itinM246049e.getItineraryReceiptURL();
                    if (itineraryReceiptURL != null) {
                        WebViewLauncher.DefaultImpls.launchWebViewSharableActivity$default(webViewLauncher2, title != null ? stringSource.fetchWithPhrase(C9867R.string.itin_view_receipt_title_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(UrlParamsAndKeys.tripParam, title))) : stringSource.fetch(C9867R.string.itin_view_receipt_text), itineraryReceiptURL, null, guestAndSharedHelper2.isProductGuestOrShared(itinIdentifier), false, 16, null);
                        iTripsTracking.trackFlightPricingRewardsViewReceipt();
                    }
                }
            }
        });
    }

    @Override // com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel
    @NotNull
    public C78332b<Unit> getShowReceiptSubject() {
        return this.showReceiptSubject;
    }

    @Override // com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel
    @NotNull
    public C78332b<Unit> getViewReceiptClickSubject() {
        return this.viewReceiptClickSubject;
    }

    @Override // com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel
    @NotNull
    public C78331a<Itin> getViewReceiptLaunchParamsSubject() {
        return this.viewReceiptLaunchParamsSubject;
    }
}
